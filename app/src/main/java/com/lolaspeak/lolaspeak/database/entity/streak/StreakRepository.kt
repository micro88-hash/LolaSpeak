package com.lolaspeak.lolaspeak.database.entity.streak

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.entity.appstate.AppStateInfo
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Local streak (offline replacement of the server streak data).
 *
 * A day is a streak day when the user saved learning progress on it (journey item, words practice,
 * pronunciation, episode, tips, chat or AI speaking). The days are kept in app_state_info
 * (key [KEY_STREAK_DAYS], JSON array of local "yyyy-MM-dd" dates), so no schema change is needed.
 *
 *  - current streak: consecutive streak days that end today, or yesterday while today is still open
 *  - last week: Monday..Sunday of the current week, ACTIVE / MISSED / FUTURE like the API
 *  - challenge: [CHALLENGE_DAYS] markers, progress = current streak
 *  - freezes: [KEY_STREAK_FREEZES] (no way to buy them offline, so 0 by default)
 */
class StreakRepository(private val db: BackendDatabase) {

    private val dao by lazy { db.appStateDao() }
    private val gson = Gson()

    /** Records today as a streak day. Returns true when today was not a streak day yet. */
    suspend fun markToday(): Boolean = mutex.withLock {
        val days = days()
        val today = format(Date())
        if (today in days) return@withLock false
        dao.put(AppStateInfo(KEY_STREAK_DAYS, gson.toJson((days + today).sorted())))
        true
    }

    suspend fun isTodayActivated(): Boolean = format(Date()) in days()

    suspend fun currentStreak(): Int {
        val days = days()
        val cal = Calendar.getInstance()
        if (format(cal.time) !in days) cal.add(Calendar.DAY_OF_YEAR, -1) // today is still open
        var count = 0
        while (format(cal.time) in days) {
            count++
            cal.add(Calendar.DAY_OF_YEAR, -1)
        }
        return count
    }

    suspend fun maxStreak(): Int {
        var best = 0
        var run = 0
        var previous: Date? = null
        for (day in days().sorted().mapNotNull { parse(it) }) {
            run = if (previous != null && daysBetween(previous, day) == 1) run + 1 else 1
            best = maxOf(best, run)
            previous = day
        }
        return best
    }

    /** Monday..Sunday of the current week. */
    suspend fun lastWeek(): List<StreakData> {
        val days = days()
        val today = format(Date())
        val cal = Calendar.getInstance().apply {
            firstDayOfWeek = Calendar.MONDAY
            set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        }
        return (0 until 7).map {
            val date = format(cal.time)
            cal.add(Calendar.DAY_OF_YEAR, 1)
            val state = when {
                date in days -> STATE_ACTIVE
                date < today -> STATE_MISSED
                else -> STATE_FUTURE
            }
            StreakData(date = date, state = state, isFreeze = false)
        }
    }

    suspend fun freezes(): Int = dao.get(KEY_STREAK_FREEZES)?.toIntOrNull() ?: 0

    suspend fun challengeProgress(): Int = minOf(currentStreak(), CHALLENGE_DAYS.last())

    private suspend fun days(): Set<String> {
        val json = dao.get(KEY_STREAK_DAYS) ?: return emptySet()
        return runCatching { gson.fromJson<List<String>>(json, LIST_TYPE).toSet() }.getOrDefault(emptySet())
    }

    private fun format(date: Date) = SimpleDateFormat(DATE_PATTERN, Locale.US).format(date)
    private fun parse(value: String) = runCatching { SimpleDateFormat(DATE_PATTERN, Locale.US).parse(value) }.getOrNull()
    private fun daysBetween(a: Date, b: Date) = Math.round((b.time - a.time) / 86_400_000.0).toInt()

    companion object {
        const val KEY_STREAK_DAYS = "streak_days"
        const val KEY_STREAK_FREEZES = "streak_freezes"
        val CHALLENGE_DAYS = listOf(0, 3, 7, 14, 30)
        private const val DATE_PATTERN = "yyyy-MM-dd"
        private const val STATE_ACTIVE = "ACTIVE"
        private const val STATE_MISSED = "MISSED"
        private const val STATE_FUTURE = "FUTURE"
        private val LIST_TYPE = object : TypeToken<List<String>>() {}.type
        private val mutex = Mutex()
    }
}
