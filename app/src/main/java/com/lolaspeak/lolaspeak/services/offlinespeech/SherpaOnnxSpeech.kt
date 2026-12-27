package com.lolaspeak.lolaspeak.services.offlinespeech

import android.content.Context
import android.util.Log
import com.k2fsa.sherpa.onnx.FeatureConfig
import com.k2fsa.sherpa.onnx.OfflineModelConfig
import com.k2fsa.sherpa.onnx.OfflineMoonshineModelConfig
import com.k2fsa.sherpa.onnx.OfflineRecognizer
import com.k2fsa.sherpa.onnx.OfflineRecognizerConfig
import com.k2fsa.sherpa.onnx.OfflineTts
import com.k2fsa.sherpa.onnx.OfflineTtsConfig
import com.k2fsa.sherpa.onnx.OfflineTtsModelConfig
import com.k2fsa.sherpa.onnx.OfflineTtsVitsModelConfig
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.io.File

/**
 * Offline speech engines (k2-fsa/sherpa-onnx, official Android AAR) used in offline mode.
 *
 *  ASR  Moonshine tiny (English, quantized .ort)  obb sherpa/asr/moonshine-tiny-en
 *       Non-streaming: transcribes a recorded answer (16 kHz mono WAV) -> text.
 *  TTS  Piper VITS en_US-arctic-medium (int8)      obb sherpa/tts/arctic
 *       Text -> 22.05 kHz WAV file. English text is phonemized with lexicon-en-us.txt
 *       (sherpa-onnx v2 does not use espeak-ng any more).
 *
 * Models come from the OBB (ObbAssets extracts them once to filesDir, sherpa reads files) and are loaded lazily on first use,
 * one instance per engine, on CPU with a small thread count (ARM64 big.LITTLE friendly).
 * Calls are serialized per engine with a mutex; call them from a background dispatcher.
 */
object SherpaOnnxSpeech {

    private const val TAG = "LolaSherpa"

    private const val ASR_DIR = "sherpa/asr/moonshine-tiny-en"
    private const val TTS_DIR = "sherpa/tts/arctic"
    private const val ASR_SAMPLE_RATE = 16_000
    private const val LEAD_IN_SECONDS = 0.4f
    private const val TRAIL_SECONDS = 0.3f

    private val asrMutex = Mutex()
    private val ttsMutex = Mutex()

    @Volatile private var recognizer: OfflineRecognizer? = null
    @Volatile private var tts: OfflineTts? = null
    @Volatile private var appContext: Context? = null

    /** Called from Application.onCreate; services without a Context (GrammarService) use it. */
    fun install(context: Context) {
        appContext = context.applicationContext
    }

    fun context(): Context = appContext ?: error("SherpaOnnxSpeech.install() was not called")

    /** 2 threads on 4-7 core phones, 4 on 8+ cores; inference is short, more threads mostly add overhead. */
    private val numThreads: Int
        get() = if (Runtime.getRuntime().availableProcessors() >= 8) 4 else 2

    // ---------------------------------------------------------------- ASR

    private fun recognizer(context: Context): OfflineRecognizer {
        recognizer?.let { return it }
        val start = System.currentTimeMillis()
        val dir = File(ObbAssets.ensureExtracted(context, "sherpa/"), ASR_DIR).absolutePath
        val config = OfflineRecognizerConfig(
            featConfig = FeatureConfig(sampleRate = ASR_SAMPLE_RATE, featureDim = 80),
            modelConfig = OfflineModelConfig(
                moonshine = OfflineMoonshineModelConfig(
                    encoder = "$dir/encoder_model.ort",
                    mergedDecoder = "$dir/decoder_model_merged.ort",
                ),
                tokens = "$dir/tokens.txt",
                numThreads = numThreads,
                debug = false,
                provider = "cpu",
            ),
            decodingMethod = "greedy_search",
        )
        return OfflineRecognizer(config = config).also {
            recognizer = it
            Log.d(TAG, "ASR (moonshine-tiny-en) loaded in ${System.currentTimeMillis() - start} ms, threads=$numThreads")
        }
    }

    /** Transcribes PCM samples (mono, -1..1). The recognizer resamples to 16 kHz if needed. */
    suspend fun transcribe(context: Context, samples: FloatArray, sampleRate: Int): String = asrMutex.withLock {
        if (samples.isEmpty()) return@withLock ""
        val start = System.currentTimeMillis()
        val asr = recognizer(context)
        val stream = asr.createStream()
        try {
            stream.acceptWaveform(withSilence(AudioLevel.normalize(samples), sampleRate), sampleRate)
            asr.decode(stream)
            val text = asr.getResult(stream).text.trim()
            Log.d(TAG, "ASR ${"%.1f".format(samples.size / sampleRate.toFloat())} s audio -> '$text' " +
                "in ${System.currentTimeMillis() - start} ms")
            text
        } finally {
            stream.release()
        }
    }

    /**
     * A recording starts the moment the learner taps the button, often in the middle of the first word. Moonshine
     * misreads or drops a first word that begins at sample 0 ("I think" came back as "As seen"), so the audio gets
     * [LEAD_IN_SECONDS] of silence in front and [TRAIL_SECONDS] behind.
     */
    internal fun withSilence(samples: FloatArray, sampleRate: Int): FloatArray {
        val lead = (sampleRate * LEAD_IN_SECONDS).toInt()
        val trail = (sampleRate * TRAIL_SECONDS).toInt()
        val out = FloatArray(lead + samples.size + trail)
        samples.copyInto(out, lead)
        return out
    }

    /** Transcribes a WAV file (PCM 16-bit). */
    suspend fun transcribeWav(context: Context, wav: File): String {
        val audio = WavPcm.read(wav)
        return transcribe(context, audio.samples, audio.sampleRate)
    }

    /** Transcribes WAV bytes (PCM 16-bit). */
    suspend fun transcribeWav(context: Context, wavBytes: ByteArray): String {
        val audio = WavPcm.read(wavBytes)
        return transcribe(context, audio.samples, audio.sampleRate)
    }

    // ---------------------------------------------------------------- TTS

    private fun tts(context: Context): OfflineTts {
        tts?.let { return it }
        val start = System.currentTimeMillis()
        val dir = File(ObbAssets.ensureExtracted(context, "sherpa/"), TTS_DIR).absolutePath
        val config = OfflineTtsConfig(
            model = OfflineTtsModelConfig(
                vits = OfflineTtsVitsModelConfig(
                    model = "$dir/en_US-arctic-medium.onnx",
                    lexicon = "$dir/lexicon-en-us.txt",
                    tokens = "$dir/tokens.txt",
                ),
                numThreads = numThreads,
                debug = false,
                provider = "cpu",
            ),
            maxNumSentences = 1,
        )
        return OfflineTts(config = config).also {
            tts = it
            Log.d(TAG, "TTS (piper arctic, ${it.numSpeakers()} speakers, ${it.sampleRate()} Hz) loaded in " +
                "${System.currentTimeMillis() - start} ms, threads=$numThreads")
        }
    }

    /**
     * Synthesizes [text] with the voice of the app's voice type (FEMALE, MALE, BOB, ELLEN, ...)
     * and writes a WAV file. Returns false when nothing could be generated.
     */
    suspend fun synthesizeToWav(context: Context, text: String, voice: String, output: File, speed: Float = 1.0f): Boolean =
        ttsMutex.withLock {
            val prepared = TextNormalizer.forTts(text)
            if (prepared.isBlank()) return@withLock false
            val start = System.currentTimeMillis()
            val engine = tts(context)
            val sid = VoiceMap.speakerId(voice)
            val audio = engine.generate(text = prepared, sid = sid, speed = speed)
            if (audio.samples.isEmpty()) {
                Log.w(TAG, "TTS produced no audio for '$prepared'")
                return@withLock false
            }
            output.parentFile?.mkdirs()
            val tmp = File(output.parentFile, output.name + ".tmp")
            val ok = audio.save(tmp.absolutePath) && tmp.renameTo(output)
            Log.d(TAG, "TTS voice=$voice sid=$sid '${prepared.take(60)}' -> " +
                "${"%.1f".format(audio.samples.size / audio.sampleRate.toFloat())} s in ${System.currentTimeMillis() - start} ms, saved=$ok")
            ok
        }

    /** Loads both engines in the background so the first answer / phrase is not delayed. */
    suspend fun warmUp(context: Context) {
        runCatching { ttsMutex.withLock { tts(context) } }.onFailure { Log.e(TAG, "TTS warm-up failed", it) }
        runCatching { asrMutex.withLock { recognizer(context) } }.onFailure { Log.e(TAG, "ASR warm-up failed", it) }
    }

    /** Frees the native models (e.g. on low memory). They are loaded again on the next call. */
    suspend fun release() {
        ttsMutex.withLock { tts?.release(); tts = null }
        asrMutex.withLock { recognizer?.release(); recognizer = null }
        Log.d(TAG, "engines released")
    }

    /** App voice types -> speakers of the arctic model (US English: slt/clb female, rms/bdl male). */
    internal object VoiceMap {
        private const val SLT = 2   // female
        private const val CLB = 4   // female
        private const val RMS = 1   // male
        private const val BDL = 7   // male

        fun speakerId(voice: String): Int = when (voice.trim().uppercase()) {
            "MALE", "BOB", "SAM" -> RMS
            "ADAM", "ELVIS", "GABE" -> BDL
            "CORTNEY", "MAE", "SASHA_BUBBLY", "SASHA_SILKY" -> CLB
            else -> SLT // FEMALE, ELLEN, LOLA_*, unknown
        }
    }
}
