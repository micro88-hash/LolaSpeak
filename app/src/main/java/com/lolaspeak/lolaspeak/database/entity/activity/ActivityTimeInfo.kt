package com.lolaspeak.lolaspeak.database.entity.activity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Local replacement for POST /api/v1/activity_time {"time_in_seconds": N}.
 *
 * The app measures every session (LolaSpeakApplication: time between the app going to the
 * foreground and to the background, sent when it comes back; ProfileInteractor: the running
 * session when Profile opens) and reports the seconds. They are added up per local day.
 * Profile "Minutes of Speaking English" and the LORD_OF_TIME achievement use the total.
 */
@Entity(tableName = "activity_time_info")
data class ActivityTimeInfo(
    /** local day, yyyy-MM-dd */
    @PrimaryKey
    val date: String,
    val seconds: Int,
    /** epoch millis of the last report */
    val updatedAt: Long,
)
