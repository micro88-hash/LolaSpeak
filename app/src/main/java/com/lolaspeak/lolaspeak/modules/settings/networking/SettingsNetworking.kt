package com.lolaspeak.lolaspeak.modules.settings.networking

import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest

class SettingsNetworking(
    private val apiService: BackendService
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
