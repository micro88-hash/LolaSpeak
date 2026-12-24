package com.lolaspeak.lolaspeak.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface ActivityTimeDao {

    // minSdk 28 ships SQLite 3.22, which has no "ON CONFLICT DO UPDATE": insert-or-ignore + update instead.
    @Query("INSERT OR IGNORE INTO activity_time_info (date, seconds, updatedAt) VALUES (:date, 0, :now)")
    suspend fun ensureDay(date: String, now: Long)

    @Query("UPDATE activity_time_info SET seconds = seconds + :seconds, updatedAt = :now WHERE date = :date")
    suspend fun addToDay(date: String, seconds: Int, now: Long)

    /** Adds [seconds] to the row of [date] (creates it on the first report of the day). */
    @Transaction
    suspend fun add(date: String, seconds: Int, now: Long) {
        ensureDay(date, now)
        addToDay(date, seconds, now)
    }

    @Query("SELECT COALESCE(SUM(seconds), 0) FROM activity_time_info")
    suspend fun totalSeconds(): Int

    @Query("SELECT COALESCE(SUM(seconds), 0) FROM activity_time_info WHERE date = :date")
    suspend fun secondsOn(date: String): Int
}
