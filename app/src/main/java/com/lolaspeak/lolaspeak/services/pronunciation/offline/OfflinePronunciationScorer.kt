package com.lolaspeak.lolaspeak.services.pronunciation.offline

import android.content.Context
import android.util.Log
import com.lolaspeak.engine.onnx.OnnxSession
import com.lolaspeak.engine.onnx.Tensor
import com.lolaspeak.engine.onnx.openOnnxSession
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProb
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import com.lolaspeak.lolaspeak.services.offlinespeech.WavPcm
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import java.io.File
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Offline pronunciation scoring: the replacement of the pronunciation server in offline mode.
 *
 * The recording goes through the acoustic model of the Pronunciada project (github.com/moglearn/pronunciada: ZIPA small
 * phone recognizer, 52 MB 4-bit ONNX, CC BY 4.0, assets/pronunciada) on ONNX Runtime. The model hears IPA sounds
 * without knowing the text. The phrase's own IPA transcription is aligned to what it heard (forced CTC alignment) and
 * every character of it gets the probability that the model heard that sound where it should be: the same
 * `char_levels_probs` the server returns, so [com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.processRecognitionResult]
 * and all screens work unchanged.
 *
 * Not ported from Pronunciada: its per-language adapters, lattice scoring, calibrators and prosody models. Intonation
 * is therefore not estimated (0).
 */
object OfflinePronunciationScorer {

    private const val TAG = "OfflinePronunciation"
    private const val ASSET_DIR = "pronunciada"
    private const val MODEL_FILE = "model.q4.onnx"
    private const val TOKENS_FILE = "zipa_tokens.txt"
    private const val MIN_FRAMES = 9           // the model needs at least 9 feature frames
    private const val LEAD_IN_SECONDS = 0.4f    // silence put before the recording (see withSilence)
    private const val TRAIL_SECONDS = 0.2f
    private const val FRAME_SECONDS = 0.02f     // one output frame = 20 ms
    private const val PAUSE_SECONDS = 0.35f     // a gap this long between two sounds is a pause
    private const val ABSENT_BELOW = 0.05f      // a sound the model did not hear at all

    private val mutex = Mutex()

    @Volatile private var session: OnnxSession? = null
    @Volatile private var tokens: ZipaTokens? = null
    @Volatile private var target: IpaTarget? = null

    /** Scores [wavPath] (16 kHz mono WAV) against the IPA [transcription]. Call from a background dispatcher. */
    suspend fun score(context: Context, wavPath: String, transcription: String): PronunciationResponse =
        mutex.withLock { scoreLocked(context.applicationContext, File(wavPath), transcription) }

    /** Scores already decoded 16 kHz samples (tests). */
    suspend fun score(context: Context, samples: FloatArray, transcription: String): PronunciationResponse =
        mutex.withLock { scoreSamples(context.applicationContext, samples, transcription) }

    /** Loads the model now so the first answer is not slower than the next ones. */
    suspend fun warmUp(context: Context) = mutex.withLock {
        runCatching { load(context.applicationContext) }.onFailure { Log.e(TAG, "warm-up failed", it) }
        Unit
    }

    private fun scoreLocked(context: Context, file: File, transcription: String): PronunciationResponse {
        val audio = WavPcm.read(file)
        require(audio.sampleRate == KaldiFbank.SAMPLE_RATE) { "expected 16 kHz audio, got ${audio.sampleRate}" }
        return scoreSamples(context, audio.samples, transcription)
    }

    private fun scoreSamples(context: Context, samples: FloatArray, transcription: String): PronunciationResponse {
        val started = System.nanoTime()
        val (model, vocabulary, ipaTarget) = load(context)
        val chars = ipaTarget.build(transcription)

        val features = frames(withSilence(com.lolaspeak.lolaspeak.services.offlinespeech.AudioLevel.normalize(samples)))
        val frameCount = features.size / KaldiFbank.NUM_BINS
        val out = model.run(
            mapOf(
                "x" to Tensor.ofFloats(features, 1, frameCount.toLong(), KaldiFbank.NUM_BINS.toLong()),
                "x_lens" to Tensor.ofLongs(longArrayOf(frameCount.toLong()), 1),
            ),
        )
        val outFrames = out.shape[1].toInt()
        val vocab = out.shape[2].toInt()
        val logProbs = out.floats!!

        // what the model heard, without the text (greedy CTC)
        val heard = greedy(logProbs, outFrames, vocab, vocabulary)

        val scorable = chars.indices.filter { chars[it].tokens.isNotEmpty() }
        val alignment = CtcAligner.align(logProbs, outFrames, vocab, scorable.map { chars[it].tokens })
        val scores = FloatArray(chars.size)
        var firstFrame = -1
        var lastFrame = -1
        val pauses = ArrayList<Float>()
        if (alignment != null) {
            for ((k, ci) in scorable.withIndex()) {
                val from = max(0, alignment.first[k] - 1)
                val to = min(outFrames - 1, alignment.last[k] + 1)
                var peak = 0f
                for (t in from..to) {
                    var p = 0f
                    for (id in chars[ci].tokens) p += exp(logProbs[t * vocab + id])
                    if (p > peak) peak = p
                }
                scores[ci] = calibrate(min(peak, 1f))
                if (k == 0) firstFrame = alignment.first[0]
                if (k == scorable.size - 1) lastFrame = alignment.last[k]
                if (k > 0) {
                    val gap = (alignment.first[k] - alignment.last[k - 1]) * FRAME_SECONDS
                    if (gap >= PAUSE_SECONDS) pauses.add(gap)
                }
            }
        }
        for ((i, c) in chars.withIndex()) {
            when {
                c.isSpace || (c.tokens.isEmpty() && c.attachTo < 0) -> scores[i] = if (alignment == null && !c.isSpace) 0f else 1f
                c.attachTo >= 0 -> scores[i] = scores[c.attachTo]
            }
        }

        val speechSeconds = if (firstFrame >= 0) max((lastFrame - firstFrame + 1) * FRAME_SECONDS, FRAME_SECONDS) else 0f
        val fluency = if (speechSeconds > 0f) (1f - pauses.sum() / speechSeconds).coerceIn(0f, 1f) else 0f
        val charsPerSecond = if (speechSeconds > 0f) scorable.size / speechSeconds else 0f

        Log.i(
            TAG,
            "target='$transcription' heard='$heard' frames=$outFrames aligned=${alignment != null} " +
                "ms=${(System.nanoTime() - started) / 1_000_000} " +
                "probs=" + chars.indices.joinToString(" ") { "${chars[it].char}:${"%.2f".format(scores[it])}" },
        )
        return PronunciationResponse(
            charLevelsProbs = scores.toList(),
            charsPerSecond = charsPerSecond,
            fluency = fluency,
            intonation = 0f,
            pred = heard,
            result = wordResults(chars, scores),
        )
    }

    /**
     * Maps the model's peak posterior of the expected sound to the 0..1 value the app's sensitivity thresholds use.
     * The app counts exactly 0 as "wrong" and anything between 0 and the threshold as half right, like the server's
     * rounded output, so a sound the model did not hear at all (below 5 %) is exactly 0 and the rest has two decimals.
     */
    internal fun calibrate(peak: Float): Float {
        val rounded = Math.round(peak * 100f) / 100f
        return if (rounded < ABSENT_BELOW) 0f else rounded
    }

    private fun wordResults(chars: List<TargetChar>, scores: FloatArray): List<PronunciationResult> {
        val words = ArrayList<PronunciationResult>()
        var current = ArrayList<PronunciationProb>()
        val flush = {
            if (current.isNotEmpty()) {
                words.add(PronunciationResult(current.joinToString("") { it.symb }, current))
                current = ArrayList()
            }
        }
        for ((i, c) in chars.withIndex()) {
            if (c.isSpace) flush() else current.add(PronunciationProb(scores[i].toDouble(), c.char.toString()))
        }
        flush()
        return words
    }

    /** Greedy CTC decoding: best token per frame, repeats and blanks dropped. */
    private fun greedy(logProbs: FloatArray, frames: Int, vocab: Int, tokens: ZipaTokens): String {
        val sb = StringBuilder()
        var previous = -1
        for (t in 0 until frames) {
            var best = 0
            var bestValue = Float.NEGATIVE_INFINITY
            for (v in 0 until vocab) {
                val value = logProbs[t * vocab + v]
                if (value > bestValue) { bestValue = value; best = v }
            }
            if (best != previous && best != ZipaTokens.BLANK) {
                val symbol = tokens.symbol(best)
                if (best > 2) sb.append(if (symbol == "▁") " " else symbol)
            }
            previous = best
        }
        return sb.toString().trim()
    }

    /**
     * The recording starts the moment the learner taps the button, often in the middle of the first sound, and the
     * feature extractor mirrors the signal at the edges. Without some silence before it the model does not hear the
     * first sound ("aɪm" of "I'm dying" came back as "ɪɛm"), so the recording gets [LEAD_IN_SECONDS] of silence in
     * front and [TRAIL_SECONDS] behind. The alignment only uses frame differences, so the shift does not matter.
     */
    internal fun withSilence(samples: FloatArray): FloatArray {
        val lead = (KaldiFbank.SAMPLE_RATE * LEAD_IN_SECONDS).toInt()
        val trail = (KaldiFbank.SAMPLE_RATE * TRAIL_SECONDS).toInt()
        val out = FloatArray(lead + samples.size + trail)
        samples.copyInto(out, lead)
        return out
    }

    /** Features, padded with silence up to the model's minimum length. */
    private fun frames(samples: FloatArray): FloatArray {
        val features = KaldiFbank.compute(samples)
        val have = features.size / KaldiFbank.NUM_BINS
        if (have >= MIN_FRAMES) return features
        val padded = FloatArray(MIN_FRAMES * KaldiFbank.NUM_BINS) { KaldiFbank.SILENCE_VALUE }
        features.copyInto(padded)
        return padded
    }

    private data class Loaded(val session: OnnxSession, val tokens: ZipaTokens, val target: IpaTarget)

    private fun load(context: Context): Loaded {
        val s = session
        val t = tokens
        val g = target
        if (s != null && t != null && g != null) return Loaded(s, t, g)
        // ONNX Runtime opens models by path: the pronunciada/ folder of the OBB is extracted once to filesDir
        val dir = File(ObbAssets.ensureExtracted(context, "$ASSET_DIR/"), ASSET_DIR)
        val vocabulary = ZipaTokens(File(dir, TOKENS_FILE).readLines())
        val model = openOnnxSession(File(dir, MODEL_FILE).absolutePath, threads())
        tokens = vocabulary
        target = IpaTarget(vocabulary)
        session = model
        Log.i(TAG, "model loaded (${vocabulary.size} tokens)")
        return Loaded(model, vocabulary, target!!)
    }

    private fun threads() = if (Runtime.getRuntime().availableProcessors() >= 8) 4 else 2
}
