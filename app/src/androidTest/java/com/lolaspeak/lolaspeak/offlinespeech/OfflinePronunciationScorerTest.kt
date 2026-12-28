package com.lolaspeak.lolaspeak.offlinespeech

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.offlinespeech.WavPcm
import com.lolaspeak.lolaspeak.services.pronunciation.offline.OfflinePronunciationScorer
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/**
 * On-device check of the offline pronunciation scoring (Pronunciada acoustic model + forced alignment): speech made
 * by the offline TTS must score high against its own IPA transcription and clearly lower against another phrase.
 * Phrases and IPA are taken from the app's own pronunciation content.
 */
@RunWith(AndroidJUnit4::class)
class OfflinePronunciationScorerTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    private class Phrase(val text: String, val ipa: String)

    private val letsGo = Phrase("Let's go!", "lets ɡoʊ")
    private val niceToMeet = Phrase(
        "Nice to meet you, Jerry! Where are you from?",
        "naɪs tuː miːt juː ˈdʒeri wer ər juː frəm",
    )
    private val coffee = Phrase("I would like a cup of coffee please", "aɪ wʊd laɪk ə kʌp əv ˈkɔfi pliz")

    /** TTS speech, resampled to the 16 kHz the model expects. */
    private fun speech(phrase: Phrase, voice: String = "FEMALE"): FloatArray {
        val file = File(context.cacheDir, "prn-${phrase.text.hashCode()}-$voice.wav").apply { delete() }
        assertTrue("TTS failed", runBlocking { SherpaOnnxSpeech.synthesizeToWav(context, phrase.text, voice, file) })
        val audio = WavPcm.read(file.readBytes())
        return resample(audio.samples, audio.sampleRate, 16_000)
    }

    private fun resample(input: FloatArray, from: Int, to: Int): FloatArray {
        if (from == to) return input
        val out = FloatArray((input.size.toLong() * to / from).toInt())
        val ratio = from.toDouble() / to
        for (i in out.indices) {
            val pos = i * ratio
            val a = pos.toInt().coerceAtMost(input.size - 1)
            val b = (a + 1).coerceAtMost(input.size - 1)
            val f = (pos - a).toFloat()
            out[i] = input[a] * (1 - f) + input[b] * f
        }
        return out
    }

    private fun average(phrase: Phrase, samples: FloatArray, ipa: String): Float {
        val response = runBlocking { OfflinePronunciationScorer.score(context, samples, ipa) }
        val chars = ipa.filter { it != ' ' && it !in "ˈˌ.·" }
        val scored = response.charLevelsProbs.filterIndexed { i, _ -> ipa.filter { it !in "ˈˌ.·" }[i] != ' ' }
        Log.i(
            TAG,
            "'${phrase.text}' against '$ipa': avg=${"%.2f".format(scored.average())} heard='${response.pred}' " +
                "cps=${"%.1f".format(response.charsPerSecond)} fluency=${"%.2f".format(response.fluency)} chars=${chars.length}",
        )
        assertEquals("one probability per non-skipped character", ipa.count { it !in "ˈˌ.·" }, response.charLevelsProbs.size)
        return scored.average().toFloat()
    }

    @Test
    fun speechScoresHighAgainstItsOwnTranscription() {
        for (phrase in listOf(letsGo, niceToMeet, coffee)) {
            for (voice in listOf("FEMALE", "MALE")) {
                val samples = speech(phrase, voice)
                val score = average(phrase, samples, phrase.ipa)
                Log.i(TAG, "RESULT own transcription [$voice] '${phrase.text}' = $score")
                assertTrue("$voice '${phrase.text}' scored only $score", score > 0.4f)
            }
        }
    }

    @Test
    fun speechScoresLowerAgainstAnotherPhrase() {
        val samples = speech(niceToMeet)
        val own = average(niceToMeet, samples, niceToMeet.ipa)
        val other = average(niceToMeet, samples, coffee.ipa)
        Log.i(TAG, "RESULT own=$own other=$other")
        assertTrue("own $own should beat other $other by a margin", own > other + 0.2f)
    }

    @Test
    fun oneWrongVowelIsLowerThanTheRest() {
        val samples = speech(niceToMeet)
        val response = runBlocking { OfflinePronunciationScorer.score(context, samples, niceToMeet.ipa) }
        // "naɪs" with the vowel changed to ʌ: the second character's score must drop
        val wrongIpa = niceToMeet.ipa.replaceFirst("aɪ", "ʌɪ")
        val wrong = runBlocking { OfflinePronunciationScorer.score(context, samples, wrongIpa) }
        Log.i(TAG, "RESULT vowel own=${response.charLevelsProbs[1]} wrong=${wrong.charLevelsProbs[1]}")
        assertTrue(wrong.charLevelsProbs[1] < response.charLevelsProbs[1])
    }

    /** The whole app path: PronunciationService (ffmpeg -> 16 kHz WAV -> on-device scoring) and the app's own scoring. */
    @Test
    fun pronunciationServiceScoresOfflineLikeTheScreens() {
        fun run(phrase: Phrase, ipa: String, sensitivity: Int): Float {
            val wav = File(context.cacheDir, "service-${phrase.text.hashCode()}.wav").apply { delete() }
            assertTrue(runBlocking { SherpaOnnxSpeech.synthesizeToWav(context, phrase.text, "FEMALE", wav) })
            val latch = java.util.concurrent.CountDownLatch(1)
            var response: com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse? = null
            var failure: Exception? = null
            InstrumentationRegistry.getInstrumentation().runOnMainSync {
                val service = com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService(false)
                service.setListener(object : com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.PronunciationListener {
                    override fun pronunciationOnRecognized(
                        response0: com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse,
                        filePath: String,
                    ) {
                        response = response0
                        latch.countDown()
                    }

                    override fun pronunciationOnError(exception: Exception) {
                        failure = exception
                        latch.countDown()
                    }
                })
                service.recognize(wav.absolutePath, ipa)
            }
            assertTrue("no result in 60 s", latch.await(60, java.util.concurrent.TimeUnit.SECONDS))
            assertEquals(null, failure)
            val processed = com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType.processRecognitionResult(
                ipa, sensitivity, response!!.charLevelsProbs,
            )
            Log.i(TAG, "RESULT service '${phrase.text}' vs '$ipa' sensitivity=$sensitivity score=${processed.score} " +
                "wrong=${processed.incorrectIndices.size} words=${response!!.result.size} heard='${response!!.pred}'")
            return processed.score
        }
        val good = run(niceToMeet, niceToMeet.ipa, 80)
        val bad = run(niceToMeet, coffee.ipa, 50)
        assertTrue("correct speech scored $good", good >= 85f)
        assertTrue("wrong phrase scored $bad", bad <= 40f)
    }

    @Test
    fun silenceScoresNearZero() {
        val samples = FloatArray(32_000)
        val response = runBlocking { OfflinePronunciationScorer.score(context, samples, letsGo.ipa) }
        Log.i(TAG, "RESULT silence probs=${response.charLevelsProbs}")
        assertTrue(response.charLevelsProbs.filterIndexed { i, _ -> letsGo.ipa[i] != ' ' }.average() < 0.2)
    }

    private companion object {
        const val TAG = "OfflinePronTest"
    }
    /** A quiet microphone (peak ~1.5% of full scale) must score like normal-level speech, and be recognized. */
    @Test
    fun quietMicrophoneSpeechStillScoresAndIsRecognized() {
        val loud = speech(coffee, "FEMALE")
        val peak = loud.maxOf { kotlin.math.abs(it) }
        val quiet = FloatArray(loud.size) { loud[it] * (0.015f / peak) }

        val loudScore = average(coffee, loud, coffee.ipa)
        val quietScore = average(coffee, quiet, coffee.ipa)
        assertTrue("quiet $quietScore vs normal $loudScore", quietScore > loudScore - 0.1f)

        val text = runBlocking { SherpaOnnxSpeech.transcribe(context, quiet, 16_000) }
        assertTrue("quiet speech was recognized as '$text'", text.lowercase().contains("coffee"))
    }

}
