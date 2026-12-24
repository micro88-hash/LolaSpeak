package com.lolaspeak.lolaspeak

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.speak.SpeakRepository
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * The offline Journey opens step by step: the first unfinished item is CURRENT, the following ones are FUTURE
 * and the next section opens after the current one is passed once.
 *
 * Changes the journey state of the app DB and puts it back (all items FUTURE) before and after each test.
 */
@RunWith(AndroidJUnit4::class)
class JourneyProgressionTest {

    private val db = BackendDatabase.getInstance(InstrumentationRegistry.getInstrumentation().targetContext)
    private val repo = SpeakRepository(db)

    private fun resetJourney() {
        val sql = db.openHelper.writableDatabase
        sql.execSQL("UPDATE journey_unit_item_info SET state = 'FUTURE', started = 0")
        sql.execSQL("UPDATE journey_unit_info_info SET completed = 0")
        sql.execSQL("UPDATE journey_sections_item_info_progress SET completed = 0, isCompleted = 0")
        sql.execSQL("DELETE FROM episode_info_progress_info WHERE episodeId IN (SELECT id FROM journey_unit_item_info WHERE type = 'EPISODES')")
    }

    @Before
    fun setUp() = resetJourney()

    @After
    fun tearDown() = resetJourney()

    private suspend fun currentSectionItems() =
        repo.getJourneysV4().journeySections.currentSection.units.flatMap { it.items }

    @Test
    fun onlyTheFirstItemIsOpenAtStart(): Unit = runBlocking {
        val items = currentSectionItems()
        assertTrue(items.size > 3)
        assertEquals("CURRENT", items.first().state)
        assertTrue(items.drop(1).all { it.state == "FUTURE" })
    }

    @Test
    fun nextItemOpensAfterOnePass(): Unit = runBlocking {
        val first = currentSectionItems().first()
        repo.saveJourneyV3ItemProgress(JourneyItemProgressRequest(includeTips = true, itemId = first.itemId))
        val items = currentSectionItems()
        assertEquals("COMPLETED", items[0].state)
        assertEquals("CURRENT", items[1].state)
        assertTrue(items.drop(2).all { it.state == "FUTURE" })
    }

    @Test
    fun nextSectionOpensAfterTheCurrentOneIsPassed(): Unit = runBlocking {
        val first = repo.getJourneysV4()
        val currentId = first.journeySections.currentSection.id
        val nextId = requireNotNull(first.journeySections.nextSection).id
        assertNotEquals(currentId, nextId)

        // not passed: asking for the next section shows the current one, and the list marks it as not completed
        assertEquals(currentId, repo.getJourneysV4(nextId).journeySections.currentSection.id)
        val before = repo.getJourneysSections().journeySections
        assertFalse(before.first { it.id == currentId }.progress.isCompleted)

        // every item of the section passed once
        currentSectionItems().forEach {
            repo.saveJourneyV3ItemProgress(JourneyItemProgressRequest(includeTips = true, itemId = it.itemId))
        }
        val after = repo.getJourneysSections().journeySections
        assertTrue(after.first { it.id == currentId }.progress.isCompleted)
        assertEquals(nextId, repo.getJourneysV4().journeySections.currentSection.id)
        assertEquals(nextId, repo.getJourneysV4(nextId).journeySections.currentSection.id)
        // the passed section stays open to look at, with all its items done
        val passed = repo.getJourneysV4(currentId).journeySections.currentSection.units.flatMap { it.items }
        assertTrue(passed.all { it.state == "COMPLETED" })
    }

    @Test
    fun episodeIsPassedWhenItWasPlayedToTheEnd(): Unit = runBlocking {
        // the first unfinished item must be an episode: pass the items before the first one
        val items = db.openHelper.writableDatabase.query(
            "SELECT i.itemId, i.id FROM journey_unit_item_info AS i WHERE i.type = 'EPISODES' LIMIT 1"
        ).use { c ->
            assertTrue(c.moveToFirst())
            c.getInt(0) to c.getInt(1)
        }
        val (itemId, episodeId) = items
        assertFalse("not played yet", repo.completeJourneyItemIfFinished(itemId))
        repo.saveEpisodeInfoProgress(EpisodeProgressRequest(episodeID = episodeId, trainingQuality = 0.8f))
        assertTrue("played", repo.completeJourneyItemIfFinished(itemId))
        assertEquals("COMPLETED", db.openHelper.writableDatabase.query(
            "SELECT state FROM journey_unit_item_info WHERE itemId = $itemId"
        ).use { it.moveToFirst(); it.getString(0) })
    }
}
