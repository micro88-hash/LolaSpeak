package com.lolaspeak.lolaspeak.modules.settings.networking

import kotlin.Unit
import kotlin.coroutines.Continuation
interface SettingsNetworkingInput {

    suspend fun deleteAccount(): Any
    suspend fun saveNotifications(z: Boolean, str: String): Any
}
