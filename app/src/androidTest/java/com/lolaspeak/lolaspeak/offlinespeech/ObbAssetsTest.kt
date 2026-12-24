package com.lolaspeak.lolaspeak.offlinespeech

import android.graphics.BitmapFactory
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.helpers.VoskModelHelper
import com.lolaspeak.lolaspeak.services.obb.ObbAssets
import java.io.File
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith

/** The models and images come from the OBB (push it first: tools/obb/push_obb.bat). */
@RunWith(AndroidJUnit4::class)
class ObbAssetsTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun obbIsInstalled() {
        assertTrue("OBB not found in ${context.obbDir}", ObbAssets.isAvailable(context))
    }

    @Test
    fun imagesAreReadFromTheObb() {
        for (path in listOf(
            "achievements/streak_power/10_lvl_StreakP_Big.webp",
            "first_launch/adventure_icon.webp",
            "language_test/lex_apple.webp",
        )) {
            val bitmap = ObbAssets.open(context, path).use { BitmapFactory.decodeStream(it) }
            assertNotNull("$path did not decode", bitmap)
            assertTrue(bitmap.width > 0 && bitmap.height > 0)
        }
    }

    @Test
    fun modelFoldersAreExtractedOnce() {
        for ((prefix, file) in listOf(
            "sherpa/" to "sherpa/asr/moonshine-tiny-en/encoder_model.ort",
            "pronunciada/" to "pronunciada/model.q4.onnx",
            "tutor/" to "tutor/models/gec_t5_small_decoder_int8.onnx",
            "model-en-us/" to "model-en-us/am/final.mdl",
        )) {
            val root = ObbAssets.ensureExtracted(context, prefix)
            val extracted = File(root, file)
            assertTrue("$file is missing", extracted.isFile && extracted.length() > 1000)
            val before = extracted.lastModified()
            ObbAssets.ensureExtracted(context, prefix) // second call: nothing is copied again
            assertTrue("$file was copied again", extracted.lastModified() == before)
        }
    }

    @Test
    fun voskModelLoads() {
        var error: String? = null
        VoskModelHelper.initModel(context) { error = it.message }
        val deadline = System.currentTimeMillis() + 120_000
        while (VoskModelHelper.recognitionModel == null && error == null && System.currentTimeMillis() < deadline) {
            Thread.sleep(250)
        }
        error?.let { fail("Vosk model: $it") }
        assertNotNull("Vosk model did not load in time", VoskModelHelper.recognitionModel)
    }
}
