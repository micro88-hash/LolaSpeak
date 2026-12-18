package com.lolaspeak.lolaspeak.offlinespeech

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.airbnb.lottie.LottieAnimationView
import com.airbnb.lottie.LottieCompositionFactory
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.services.jsonassets.JsonAssets
import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** The app's JSON documents come from the DB table asset_json (v14), not from asset files. */
@RunWith(AndroidJUnit4::class)
class JsonAssetsTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun jsonFilesAreNotAssetsAnyMore() {
        val shipped = context.assets.list("").orEmpty().filter { it.endsWith(".json") }
        assertTrue("JSON files still in the APK assets: $shipped", shipped.isEmpty())
    }

    @Test
    fun everyAnimationLoadsFromTheDb() = runBlocking {
        val rows = BackendDatabase.getInstance(context).assetJsonDao().all()
        Log.i(TAG, "asset_json rows: ${rows.size}")
        assertEquals(42, rows.size)
        var animations = 0
        for (row in rows) {
            val json = JsonAssets.get(context, row.name)
            assertNotNull(row.name, json)
            if (row.name.startsWith("onboarding_")) {
                assertTrue(JSONObject(json!!).length() > 0)
                continue
            }
            val result = LottieCompositionFactory.fromJsonStringSync(json, "test-${row.name}")
            assertTrue("${row.name}: ${result.exception}", result.value != null)
            animations++
        }
        Log.i(TAG, "$animations Lottie animations parsed from the DB")
        assertEquals(40, animations)
    }

    @Test
    fun lottieViewShowsAnimationFromTheDb() {
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        runBlocking { JsonAssets.preload(context) }
        var view: LottieAnimationView? = null
        instrumentation.runOnMainSync {
            view = LottieAnimationView(context).apply {
                setDbAnimation("playbutton.json")
                playAnimation()
            }
        }
        // Lottie parses the JSON on its own background thread (same as for asset files)
        val deadline = System.currentTimeMillis() + 5_000
        while (view!!.composition == null && System.currentTimeMillis() < deadline) {
            Thread.sleep(50)
            instrumentation.waitForIdleSync()
        }
        assertNotNull("composition was not set", view!!.composition)
        Log.i(TAG, "playbutton.json: ${view!!.composition!!.duration} ms, ${view!!.composition!!.bounds}")
    }

    @Test
    fun onboardingDataComesFromTheDb() {
        val intro = JsonAssets.getBlocking(context, "onboarding_intro.json")
        val review = JsonAssets.getBlocking(context, "onboarding_review.json")
        assertTrue(intro != null && review != null && JSONObject(intro).has("courseId"))
    }

    private companion object {
        const val TAG = "LolaJsonAssetsTest"
    }
}
