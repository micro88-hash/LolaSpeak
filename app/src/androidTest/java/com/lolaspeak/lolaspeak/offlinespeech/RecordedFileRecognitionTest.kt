package com.lolaspeak.lolaspeak.offlinespeech

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.arthenica.ffmpegkit.FFmpegKit
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import java.io.File
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * What Recognizer does offline when the learner stops reading: the MediaRecorder file (AAC in MP4, named .wav, from
 * a quiet microphone) is converted to 16 kHz and recognised by the on-device ASR.
 */
@RunWith(AndroidJUnit4::class)
class RecordedFileRecognitionTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun quietAacRecordingIsRecognised() = runBlocking<Unit> {
        val tts = File(context.cacheDir, "rec-src.wav").apply { delete() }
        assertTrue(SherpaOnnxSpeech.synthesizeToWav(context, "Art is color", "FEMALE", tts))
        val recorded = File(context.cacheDir, "recognized_phrase_1.wav").apply { delete() }
        // -volume 0.02: a very quiet microphone; AAC in MP4 like MediaRecorder's output
        FFmpegKit.execute("-i ${tts.absolutePath} -af volume=0.02 -ac 1 -ar 24000 -c:a aac -b:a 128k -f mp4 -y ${recorded.absolutePath}")
        assertTrue("recorded file missing", recorded.length() > 0)

        val wav = File(context.cacheDir, "recognized_phrase_1.wav.asr.wav").apply { delete() }
        FFmpegKit.execute("-i ${recorded.absolutePath} -ar 16000 -ac 1 -y ${wav.absolutePath}")
        val text = SherpaOnnxSpeech.transcribeWav(context, wav).lowercase()
        assertTrue("recognised '$text'", text.contains("art") && text.contains("color"))
    }
}
