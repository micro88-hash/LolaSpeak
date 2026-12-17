package com.lolaspeak.lolaspeak.database.entity.achievements

import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.AchievementDataDao
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressData
import com.lolaspeak.lolaspeak.networking.model.achievements.AchievementsProgressDataItem
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.progress.WordStatisticData
import com.lolaspeak.lolaspeak.networking.model.progress.WordsStatisticItem
import com.lolaspeak.lolaspeak.networking.model.progress.ProgressData
import com.lolaspeak.lolaspeak.networking.model.progress.LoscarAwardItem
import com.lolaspeak.lolaspeak.networking.model.progress.AchievementsData
import com.lolaspeak.lolaspeak.networking.model.progress.Achievement
import com.lolaspeak.lolaspeak.database.entity.streak.StreakRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Local replacement for GET /api/v2/achievements.
 *
 * Levels come from achievement_level_info. Progress is computed from the local DB:
 *  - UNSPEAKABLE        learned words (word_progress_info.completed)
 *  - PRONUNCIATION_GURU distinct phrases practiced in pronunciation_progress
 *  - SPEAKING_MASTER    completed free speaking items + reading chats
 *  - LORD_OF_TIME       minutes of activity (activity_time_info, recorded by [addActivityTime])
 *  - STREAKS_POWER      current streak (StreakRepository)
 *
 * Like the API, `completed` only contains levels reached since the previous call,
 * so every level is announced once (tracked in achievement_progress_info.notifiedLevel).
 */
class AchievementsRepository(private val db: BackendDatabase) {

    private val dao: AchievementDataDao by lazy { db.achievementDataDao() }
    private val activityDao by lazy { db.activityTimeDao() }
    private val streaks by lazy { StreakRepository(db) }

    suspend fun getAchievementsProgress(): AchievementsProgressData = mutex.withLock {
        val levelsByType = dao.getLevels().groupBy { it.type }
        val inProgress = mutableListOf<AchievementsProgressDataItem>()
        val completed = mutableListOf<AchievementsProgressDataItem>()

        for (type in TYPES) {
            val levels = levelsByType[type].orEmpty().sortedBy { it.level }
            if (levels.isEmpty()) continue
            val state = dao.getProgress(type) ?: AchievementProgressInfo(type, 0, 0)
            val progress = currentProgress(type, state)

            val reached = levels.filter { progress >= it.amount }
            reached.filter { it.level > state.notifiedLevel }
                .forEach { completed += it.toItem(progress) }
            levels.firstOrNull { progress < it.amount }
                ?.let { inProgress += it.toItem(progress) }

            val highestReached = reached.maxOfOrNull { it.level } ?: 0
            if (highestReached > state.notifiedLevel) {
                dao.saveProgress(state.copy(notifiedLevel = highestReached))
            }
        }
        AchievementsProgressData(inProgress = inProgress, completed = completed, currentStreak = null)
    }

    /**
     * POST /api/v1/activity_time: adds the reported session seconds to today's row of
     * activity_time_info (local day). Feeds LORD_OF_TIME and the Profile minutes.
     */
    suspend fun addActivityTime(seconds: Int) {
        if (seconds <= 0) return
        val now = System.currentTimeMillis()
        val today = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(java.util.Date(now))
        activityDao.add(today, seconds, now)
    }

    /** Total recorded activity in minutes. */
    suspend fun activityMinutes(): Int = activityDao.totalSeconds() / SECONDS_IN_MINUTE

    /**
     * Local replacement for GET /api/v1/shared_progresses (Profile + Hall of Fame).
     * Streak values come from StreakRepository (days with saved learning progress).
     */
    suspend fun getProgressData(courses: List<Course>): ProgressData {
        val levelsByType = dao.getLevels().groupBy { it.type }
        val progressByType = TYPES.associateWith { type ->
            currentProgress(type, dao.getProgress(type) ?: AchievementProgressInfo(type, 0, 0))
        }
        fun listFor(type: String): List<Achievement> {
            val progress = progressByType[type] ?: 0
            val levels = levelsByType[type].orEmpty().sortedBy { it.level }
            val firstOpen = levels.indexOfFirst { progress < it.amount }
            return levels.mapIndexed { index, level ->
                val image = level.image.toImageUri()
                Achievement(
                    id = level.level,
                    amount = minOf(progress, level.amount),
                    image = image,
                    shareImage = level.shareImage.toImageUri(),
                    bigImage = image,
                    state = when {
                        progress >= level.amount -> "COMPLETED"
                        index == firstOpen -> "STARTED"
                        else -> "LOCKED"
                    },
                    totalAmount = level.amount,
                )
            }
        }
        val noWords = WordsStatisticItem(0, 0)
        return ProgressData(
            streaks = streaks.lastWeek(),
            maxStreaksCount = streaks.maxStreak(),
            currentStreaksCount = streaks.currentStreak(),
            activityTime = progressByType[LORD_OF_TIME] ?: 0,   // minutes
            totalWords = progressByType[UNSPEAKABLE] ?: 0,
            achievements = AchievementsData(
                pronunciationGuru = listFor(PRONUNCIATION_GURU),
                lordOfTime = listFor(LORD_OF_TIME),
                speakingMaster = listFor(SPEAKING_MASTER),
                streakPower = listFor(STREAKS_POWER),
                journeyProgress = emptyList(),
                loscarAward = courses.filter { it.hasLoscar }.map {
                    LoscarAwardItem(it.titleImage, it.episodesCount, it.completedEpisodesCount, it.id)
                },
            ),
            uniqueWordsStatistics = WordStatisticData(noWords, noWords, noWords, noWords),
            numberOfFreezes = streaks.freezes(),
            lastAvailableIconNumber = null,
            challengeStreaksProgress = streaks.challengeProgress(),
            challengeStreaksDays = StreakRepository.CHALLENGE_DAYS,
            wordFavCount = dao.countFavoriteWords(),
        )
    }

    private suspend fun currentProgress(type: String, state: AchievementProgressInfo): Int = when (type) {
        UNSPEAKABLE -> dao.countLearnedWords()
        PRONUNCIATION_GURU -> dao.countPronouncedPhrases()
        SPEAKING_MASTER -> dao.countCompletedSpeakings()
        LORD_OF_TIME -> activityMinutes()
        STREAKS_POWER -> streaks.currentStreak()
        else -> 0
    }

    private fun AchievementLevelInfo.toItem(progress: Int) = AchievementsProgressDataItem(
        id = level,
        amount = amount,
        image = image.toImageUri(),
        shareImage = shareImage.toImageUri(),
        level = level,
        progress = progress,
        type = type,
    )

    /** DB stores asset-relative paths (achievements/...); full URLs are passed through unchanged. */
    private fun String?.toImageUri(): String? = when {
        isNullOrBlank() -> null
        contains("://") -> this
        else -> ASSET_URI_PREFIX + removePrefix("/")
    }

    companion object {
        const val ASSET_URI_PREFIX = "file:///android_asset/"
        const val PRONUNCIATION_GURU = "PRONUNCIATION_GURU"
        const val LORD_OF_TIME = "LORD_OF_TIME"
        const val SPEAKING_MASTER = "SPEAKING_MASTER"
        const val STREAKS_POWER = "STREAKS_POWER"
        const val UNSPEAKABLE = "UNSPEAKABLE"
        private val TYPES = listOf(PRONUNCIATION_GURU, LORD_OF_TIME, SPEAKING_MASTER, STREAKS_POWER, UNSPEAKABLE)
        private const val SECONDS_IN_MINUTE = 60

        /** Shared across instances: several screens request achievements at the same time. */
        private val mutex = Mutex()
    }
}
