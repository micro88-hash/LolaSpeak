package com.lolaspeak.lolaspeak.notifications

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class LolaSpeakMessagingService : FirebaseMessagingService() {
    private val job = SupervisorJob()
    private val coroutineScope = CoroutineScope(Dispatchers.Default + job)

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        LolaSpeakMessagingHelper().processRemoteMessage(applicationContext, remoteMessage)
    }

    override fun onDestroy() {
        coroutineScope.cancel()
        super.onDestroy()
    }

    override fun onNewToken(token: String) {
        coroutineScope.launch {
            try {
                NetworkApi.INSTANCE.service.registerFcmToken(FcmTokenData(token))
            } catch (_: Exception) {
            }
        }
    }
}
