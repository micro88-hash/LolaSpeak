package com.lolaspeak.lolaspeak

import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.pronunciation.offline.OfflinePronunciationScorer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** A recording starts the instant the learner taps: both on-device models need silence around it for the first word. */
class LeadInSilenceTest {

    private val speech = FloatArray(16_000) { 0.5f }

    @Test
    fun scorerPutsSilenceBeforeAndAfter() {
        val padded = OfflinePronunciationScorer.withSilence(speech)
        assertEquals(16_000 + 6_400 + 3_200, padded.size)
        assertTrue((0 until 6_400).all { padded[it] == 0f })
        assertEquals(0.5f, padded[6_400], 0f)
        assertEquals(0.5f, padded[6_400 + 15_999], 0f)
        assertTrue((6_400 + 16_000 until padded.size).all { padded[it] == 0f })
    }

    @Test
    fun asrPutsSilenceBeforeAndAfter() {
        val padded = SherpaOnnxSpeech.withSilence(speech, 16_000)
        assertEquals(16_000 + 6_400 + 4_800, padded.size)
        assertEquals(0f, padded[0], 0f)
        assertEquals(0.5f, padded[6_400], 0f)
        assertEquals(0f, padded.last(), 0f)
    }

    @Test
    fun paddingScalesWithTheSampleRate() {
        val padded = SherpaOnnxSpeech.withSilence(FloatArray(8_000), 8_000)
        assertEquals(8_000 + 3_200 + 2_400, padded.size)
    }
}
