package com.lolaspeak.lolaspeak.offlinespeech

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.networking.UploadService
import java.io.File
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith

/** Offline mode must never reach Firebase Storage (it answered 403 "Permission denied"). */
@RunWith(AndroidJUnit4::class)
class OfflineUploadTest {

    @Test
    fun recordingIsKeptOnTheDeviceInsteadOfUploaded(): Unit = runBlocking {
        assumeTrue(OfflineMode.enabled)
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val source = File(context.cacheDir, "upload-test.wav").apply { writeBytes(ByteArray(64) { it.toByte() }) }

        val result = UploadService.uploadFile(source.absolutePath, "audio-files/test-uid/pronunciation/1.wav")

        assertTrue("expected a local path, got $result", result != null && !result.startsWith("http"))
        val kept = File(result!!)
        assertTrue(kept.exists())
        assertEquals(64L, kept.length())
        kept.delete()
        source.delete()
    }
}
