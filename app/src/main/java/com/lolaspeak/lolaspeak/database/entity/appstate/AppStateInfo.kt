package com.lolaspeak.lolaspeak.database.entity.appstate

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Local key/value store for user / app state that used to live on the server
 * (onboarding finished, selected languages, preferences, ...). Values are JSON.
 * Keys are listed in AppStateRepository.
 */
@Entity(tableName = "app_state_info")
data class AppStateInfo(
    @PrimaryKey
    val key: String,
    val value: String,
)
