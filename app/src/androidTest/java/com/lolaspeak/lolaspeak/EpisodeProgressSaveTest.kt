package com.lolaspeak.lolaspeak

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakRepository
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Exercises SpeakRepository.saveEpisodeInfoProgress (BackendService.saveEpisodesProgress with USE_DB=true).
 * Logs results under tag "EpisodeSave" instead of asserting, so both cases always run.
 */
@RunWith(AndroidJUnit4::class)
class EpisodeProgressSaveTest {
    private val tag = "EpisodeSave"

    @Test
    fun saveEpisodeProgress(): Unit = runBlocking {
        val ctx = InstrumentationRegistry.getInstrumentation().targetContext
        val db = BackendDatabase.getInstance(ctx)
        val repo = SpeakRepository(db)
        val sql = db.openHelper.writableDatabase

        fun row(id: Int): String = sql.query(
            "SELECT pronunciationQuality, trainingQuality, oscarQuality, tipsPassed FROM episode_info_progress_info WHERE episodeId = $id"
        ).use { c ->
            if (!c.moveToFirst()) "<no row>"
            else "pron=${c.getString(0)} training=${c.getString(1)} oscar=${c.getString(2)} tips=${c.getString(3)}"
        }

        // Case A: episode WITH a progress row
        val withRow = 5
        Log.i(tag, "A before ep$withRow: ${row(withRow)}")
        try {
            repo.saveEpisodeInfoProgress(EpisodeProgressRequest(episodeID = withRow, trainingQuality = 0.77f))
            Log.i(tag, "A save OK, after ep$withRow: ${row(withRow)}")
        } catch (t: Throwable) {
            Log.e(tag, "A save FAILED: ${t.javaClass.name}: ${t.message}", t)
        }

        // Case B: episode WITHOUT a progress row
        val noRow = 56
        Log.i(tag, "B before ep$noRow: ${row(noRow)}")
        try {
            repo.saveEpisodeInfoProgress(EpisodeProgressRequest(episodeID = noRow, trainingQuality = 0.5f))
            Log.i(tag, "B save OK, after ep$noRow: ${row(noRow)}")
        } catch (t: Throwable) {
            Log.e(tag, "B save FAILED: ${t.javaClass.name}: ${t.message}", t)
        }
    }
}
