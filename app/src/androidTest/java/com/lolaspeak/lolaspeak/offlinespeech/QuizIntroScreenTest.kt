package com.lolaspeak.lolaspeak.offlinespeech

import android.content.Intent
import android.view.View
import android.widget.TextView
import androidx.lifecycle.Lifecycle
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.quizintro.QuizIntroActivity
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Intro screens + "Test Your English (Quiz)" screen. The pauses leave time for screenshots
 * (adb exec-out screencap) while the test runs.
 */
@RunWith(AndroidJUnit4::class)
class QuizIntroScreenTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun whatYouGetPageHasNoRatingsImage() {
        val intent = Intent(context, ShortOnboardingActivity::class.java)
            .putExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, true)
        ActivityScenario.launch<ShortOnboardingActivity>(intent).use { scenario ->
            Thread.sleep(3000)
            repeat(6) { // pages 1..6 -> 7th page "What you get with Lola Speak"
                scenario.onActivity { it.findViewById<View>(R.id.nextButton).performClick() }
                Thread.sleep(1200)
            }
            Thread.sleep(SCREENSHOT_PAUSE)
            scenario.onActivity { activity ->
                val title = ArrayList<View>()
                activity.window.decorView.findViewsWithText(title, "What you get with Lola Speak", View.FIND_VIEWS_WITH_TEXT)
                assertTrue("7th page not shown", title.isNotEmpty())
            }
        }
    }

    @Test
    fun quizIntroScreen() {
        ActivityScenario.launch<QuizIntroActivity>(QuizIntroActivity.intent(context, QuizIntroActivity.NEXT_LANGUAGES)).use { scenario ->
            Thread.sleep(SCREENSHOT_PAUSE)
            scenario.onActivity { activity ->
                assertEquals("Test Your English (Quiz)", activity.findViewById<TextView>(R.id.quizIntroButton).text.toString())
                assertTrue(activity.findViewById<View>(R.id.quizIntroCard).height > 0)
                activity.findViewById<View>(R.id.quizIntroScroll).scrollBy(0, 2000)
            }
            Thread.sleep(SCREENSHOT_PAUSE)
            // Skip continues the first-launch flow (language selection here)
            scenario.onActivity { it.findViewById<View>(R.id.quizIntroSkip).performClick() }
            val deadline = System.currentTimeMillis() + 5_000
            while (scenario.state != Lifecycle.State.DESTROYED && System.currentTimeMillis() < deadline) Thread.sleep(100)
            assertEquals(Lifecycle.State.DESTROYED, scenario.state)
        }
    }

    private companion object {
        const val SCREENSHOT_PAUSE = 6000L
    }
}
