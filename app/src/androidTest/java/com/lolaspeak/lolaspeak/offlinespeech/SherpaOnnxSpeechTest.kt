package com.lolaspeak.lolaspeak.offlinespeech

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.services.offlinespeech.LocalGrammarCompare
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.offlinespeech.TextNormalizer
import com.lolaspeak.lolaspeak.services.offlinespeech.WavPcm
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * On-device checks of the offline speech engines (sherpa-onnx):
 * model loading from the APK assets, ASR on a reference recording, TTS -> WAV, and a TTS -> ASR round trip.
 */
@RunWith(AndroidJUnit4::class)
class SherpaOnnxSpeechTest {

    private val appContext = InstrumentationRegistry.getInstrumentation().targetContext
    private val testContext = InstrumentationRegistry.getInstrumentation().context

    private fun normalize(s: String) = s.lowercase().replace(Regex("[^a-z ]"), " ").replace(Regex("\\s+"), " ").trim()

    @Test
    fun asrTranscribesReferenceRecording() = runBlocking {
        val bytes = testContext.assets.open("sherpa-test/moonshine_test0.wav").use { it.readBytes() }
        val text = SherpaOnnxSpeech.transcribeWav(appContext, bytes)
        Log.i(TAG, "reference recording -> '$text'")
        assertTrue("empty transcript", text.isNotBlank())
        assertTrue("unexpected transcript: $text", normalize(text).contains("ask not what your country can do for you"))
    }

    @Test
    fun ttsWritesPlayableWavForBothGenders() = runBlocking {
        for (voice in listOf("FEMALE", "MALE", "BOB", "ELLEN")) {
            val out = File(appContext.cacheDir, "tts-test-$voice.wav").apply { delete() }
            val ok = SherpaOnnxSpeech.synthesizeToWav(appContext, "Nice to meet you! I have 2 tickets.", voice, out)
            assertTrue("TTS failed for $voice", ok && out.length() > 44)
            val audio = WavPcm.read(out.readBytes())
            val seconds = audio.samples.size / audio.sampleRate.toFloat()
            Log.i(TAG, "TTS $voice -> ${out.length()} bytes, ${audio.sampleRate} Hz, $seconds s")
            assertEquals(22050, audio.sampleRate)
            assertTrue("too short: $seconds s", seconds > 1f)
        }
    }

    @Test
    fun ttsToAsrRoundTrip() = runBlocking {
        val sentence = "I would like a cup of coffee please"
        val out = File(appContext.cacheDir, "roundtrip.wav").apply { delete() }
        assertTrue(SherpaOnnxSpeech.synthesizeToWav(appContext, sentence, "FEMALE", out))
        val text = SherpaOnnxSpeech.transcribeWav(appContext, out)
        Log.i(TAG, "round trip '$sentence' -> '$text'")
        val similarity = LocalGrammarCompare.compare(normalize(text), normalize(sentence), false, null).similarity
        Log.i(TAG, "round trip word similarity = $similarity")
        assertTrue("round trip similarity too low ($similarity): '$text'", similarity >= 0.7f)
    }

    /**
     * The app's own path in offline mode: the recorder writes AAC (MPEG-4) audio into a ".wav" file,
     * GrammarService converts it with FFmpeg to 16 kHz mono and transcribes it with sherpa-onnx.
     */
    @Test
    fun grammarServiceRecognizesRecordedAnswerOffline() = runBlocking {
        assertTrue("run with offline mode on", com.lolaspeak.lolaspeak.networking.OfflineMode.enabled)
        com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech.install(appContext)
        val source = File(appContext.cacheDir, "answer-source.wav").apply { delete() }
        assertTrue(SherpaOnnxSpeech.synthesizeToWav(appContext, "I would like a cup of coffee please", "FEMALE", source))
        val recorded = File(appContext.filesDir, "recorded_answer_test.wav").apply { delete() }
        val m4a = File(appContext.cacheDir, "answer.m4a").apply { delete() }
        com.arthenica.ffmpegkit.FFmpegKit.execute("-i ${source.absolutePath} -ar 24000 -ac 1 -c:a aac -b:a 128k -y ${m4a.absolutePath}")
        assertTrue("AAC encode failed", m4a.length() > 0 && m4a.renameTo(recorded))

        val service = com.lolaspeak.lolaspeak.services.grammar.GrammarService()
        val text = service.recognizeText(recorded.absolutePath, false)
        Log.i(TAG, "GrammarService offline (AAC recording) -> '$text'")
        val grammar = service.recognizeGrammar(text, "I would like a cup of coffee, please.", false, null)
        Log.i(TAG, "local compare similarity=${grammar.similarity} corrected='${grammar.correctedSentence}'")
        assertTrue("similarity ${grammar.similarity}: '$text'", grammar.similarity >= 0.7f)
    }

    @Test
    fun localGrammarCompareMarksDifferences() {
        val r = LocalGrammarCompare.compare("I want coffee", "I want a coffee", false, null)
        assertEquals("I want a coffee", r.correctedSentence)
        assertTrue(r.inserts.size == 1 && !r.isCorrectGrammar)
        val free = LocalGrammarCompare.compare("I usually order a latte", null, true, "Share your usual cafe order")
        assertTrue(free.isCorrectGrammar && free.nativeness != null && free.goalCompleted == true)
    }

    @Test
    fun textNormalizerSpellsNumbers() {
        assertEquals("I have twenty one apples and fifty percent", TextNormalizer.forTts("I have 21 apples & 50%"))
        assertEquals("one hundred five", TextNormalizer.spell(105))
    }

    private companion object {
        const val TAG = "LolaSherpaTest"
    }
}
