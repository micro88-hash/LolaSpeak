package com.lolaspeak.lolaspeak.offlinespeech

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import kotlin.math.ceil
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** Offline there is no Remote Config: the settings must not be zeros (a 0 phonemesPerSecond made recordings last 1 s). */
@RunWith(AndroidJUnit4::class)
class OfflineSettingsTest {

    @Test
    fun pronunciationSettingsFallBackToUsableDefaults() {
        val s = RemoteConfigService().getPronunciationSettings()
        assertEquals(7, s.phonemesPerSecond)
        assertEquals(2000L, s.endOfSpeechTimeout)
        assertEquals(80, s.sensitivity)
        assertEquals(50, s.beginnerSensitivity)
        val text = "We enjoy art class."
        val timeout = ceil(text.length.toFloat() / s.phonemesPerSecond.toFloat()).toLong() * 1000L + 2000L
        assertTrue("phrase timeout $timeout", timeout >= 4000L)
    }
}
