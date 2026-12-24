package com.lolaspeak.lolaspeak.database

import android.content.Context
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput

/**
 * "Save progress" in offline mode: writes all progress into the local DB (backend.db).
 *
 *  1. App time that is only kept in memory / preferences (finished sessions not sent yet + the
 *     current session) is added to activity_time_info (Profile minutes, LORD_OF_TIME).
 *  2. Everything Room still holds in the WAL file (backend.db-wal) is written into backend.db
 *     (wal_checkpoint TRUNCATE), so backend.db alone contains all progress and can be copied.
 *
 * Learning progress itself (journey, words, pronunciation, episodes, chats, streak, ...) is stored
 * in the DB as soon as it happens.
 */
object LocalProgressBackup {

    data class Result(val addedSeconds: Int, val databaseFile: String)

    /** Call from a background thread. */
    suspend fun saveAll(context: Context, localStorage: LocalStorageInput): Result {
        // 1. pending app time
        val nowSeconds = System.currentTimeMillis() / 1000
        val startedAt = localStorage.userSessionStartTime
        val currentSession = if (startedAt in 1..nowSeconds) (nowSeconds - startedAt).toInt() else 0
        val pending = localStorage.userSessionDuration + currentSession
        if (pending > 0) {
            NetworkApi.INSTANCE.service.increaseActivityTime(ActivityTimeResponseData(pending))
            localStorage.userSessionDuration = 0
            localStorage.userSessionStartTime = nowSeconds
        }

        // 2. WAL -> backend.db
        val db = BackendDatabase.getInstance(context)
        db.openHelper.writableDatabase.query("PRAGMA wal_checkpoint(TRUNCATE)").use { it.moveToFirst() }
        return Result(pending, BackendDatabase.getDatabaseFile(context).absolutePath)
    }
}
