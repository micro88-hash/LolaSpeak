package com.lolaspeak.lolaspeak.modules.settings.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest

class SettingsNetworking(
    private val apiService: NetworkApiService
) : SettingsNetworkingInput {

    override suspend fun deleteAccount() {
        try {
            apiService.deleteAccount()
        } catch (_: Exception) {
        }
    }

    override suspend fun saveNotifications(enabled: Boolean, time: String) {
        try {
            apiService.saveNotifications(NotificationRequest(enabled, time))
        } catch (_: Exception) {
        }
    }
}
