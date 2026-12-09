package com.lolaspeak.lolaspeak.modules.settings.networking

interface SettingsNetworkingInput {
    suspend fun deleteAccount()
    suspend fun saveNotifications(enabled: Boolean, time: String)
}
