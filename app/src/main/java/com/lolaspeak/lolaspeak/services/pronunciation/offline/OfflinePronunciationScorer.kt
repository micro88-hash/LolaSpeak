package com.lolaspeak.lolaspeak.services.pronunciation.offline

import android.content.Context
import android.util.Log
import com.lolaspeak.engine.onnx.OrtOnnxFactory
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProb
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import com.lolaspeak.lolaspeak.services.offlinespeech.SilencePadding
import com.lolaspeak.lolaspeak.services.offlinespeech.WavPcm
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import java.io.File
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
 * The scoring itself is [PronunciationCore] in the `shared` module (also used by the web and PC versions).
 *
 * Not ported from Pronunciada: its per-language adapters, lattice scoring, calibrators and prosody models. Intonation
 * is therefore not estimated (0).
 */
object OfflinePronunciationScorer {

    private const val TAG = "OfflinePronunciation"
    private const val ASSET_DIR = "pronunciada"

    private val mutex = Mutex()

    @Volatile private var core: PronunciationCore? = null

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

    private suspend fun scoreLocked(context: Context, file: File, transcription: String): PronunciationResponse {
        val audio = WavPcm.read(file.readBytes())
        require(audio.sampleRate == KaldiFbank.SAMPLE_RATE) { "expected 16 kHz audio, got ${audio.sampleRate}" }
        return scoreSamples(context, audio.samples, transcription)
    }

    private suspend fun scoreSamples(context: Context, samples: FloatArray, transcription: String): PronunciationResponse {
        val started = System.nanoTime()
        val score = load(context).score(samples, transcription)
        Log.i(
            TAG,
            "target='$transcription' heard='${score.pred}' ms=${(System.nanoTime() - started) / 1_000_000} " +
                "probs=" + score.charLevelsProbs.joinToString(" ") { "%.2f".format(it) },
        )
        return PronunciationResponse(
            charLevelsProbs = score.charLevelsProbs,
            charsPerSecond = score.charsPerSecond,
            fluency = score.fluency,
            intonation = score.intonation,
            pred = score.pred,
            result = score.result.map { word ->
                PronunciationResult(word.word, word.probs.map { PronunciationProb(it.prob, it.symb) })
            },
        )
    }

    /** The recording with silence in front and behind, as the model gets it (see [SilencePadding]). */
    internal fun withSilence(samples: FloatArray): FloatArray =
        SilencePadding.pad(samples, KaldiFbank.SAMPLE_RATE, SilencePadding.SCORER_TRAIL_SECONDS)

    private suspend fun load(context: Context): PronunciationCore {
        core?.let { return it }
        // ONNX Runtime opens models by path: the pronunciada/ folder of the OBB is extracted once to filesDir
        val dir = File(ObbAssets.ensureExtracted(context, "$ASSET_DIR/"), ASSET_DIR)
        val vocabulary = ZipaTokens(File(dir, PronunciationCore.TOKENS_FILE).readLines())
        val model = OrtOnnxFactory.open(File(dir, PronunciationCore.MODEL_FILE).absolutePath, threads())
        Log.i(TAG, "model loaded (${vocabulary.size} tokens)")
        return PronunciationCore(model, vocabulary).also { core = it }
    }

    private fun threads() = if (Runtime.getRuntime().availableProcessors() >= 8) 4 else 2
}
