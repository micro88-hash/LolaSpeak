package com.lolaspeak.lolaspeak.offlinespeech

import android.content.Intent
import android.widget.TextView
import androidx.lifecycle.Lifecycle
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.networking.OfflineMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

/** Award screen in offline mode: "Share" is "Save Progress" and writes all progress into backend.db. */
@RunWith(AndroidJUnit4::class)
class AchievementSaveProgressTest {

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun saveProgressButtonWritesTheDb() {
        assertTrue("run with offline mode on", OfflineMode.enabled)
        val item = AchievementItem(
            kind = AchievementKind.LORD_OF_TIME, state = AchievementState.COMPLETED,
            image = "file:///android_asset/achievements/lord_of_time/2_lvl_Lord_Of_Time_Big.webp",
            currentAmount = 60, totalAmount = 60, level = 2,
        )
        val intent = Intent(context, AchievementActivity::class.java)
            .putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
            .putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)

        // some unsaved work in the WAL file
        val db = BackendDatabase.getInstance(context)
        db.openHelper.writableDatabase.execSQL("INSERT OR REPLACE INTO app_state_info(`key`, value) VALUES('test_save_progress', '1')")
        val wal = File(BackendDatabase.getDatabaseFile(context).path + "-wal")

        ActivityScenario.launch<AchievementActivity>(intent).use { scenario ->
            var label = ""
            scenario.onActivity { activity -> label = activity.findViewById<TextView>(R.id.shareButtonText).text.toString() }
            assertEquals("Save Progress", label)
            scenario.onActivity { activity -> activity.findViewById<android.view.View>(R.id.shareButton).performClick() }
            // saving runs in the background, then the screen closes
            val deadline = System.currentTimeMillis() + 10_000
            while (scenario.state != Lifecycle.State.DESTROYED && System.currentTimeMillis() < deadline) Thread.sleep(200)
            assertEquals("award screen closes after saving", Lifecycle.State.DESTROYED, scenario.state)
        }
        assertTrue("WAL was merged into backend.db (size ${wal.length()})", !wal.exists() || wal.length() == 0L)
        db.openHelper.writableDatabase.execSQL("DELETE FROM app_state_info WHERE `key` = 'test_save_progress'")
    }
}
