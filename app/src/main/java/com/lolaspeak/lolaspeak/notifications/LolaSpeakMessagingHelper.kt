package com.lolaspeak.lolaspeak.notifications

import android.content.Context
import com.google.firebase.messaging.RemoteMessage
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity

class LolaSpeakMessagingHelper : BaseMessagingHelper() {
    override fun processRemoteMessage(context: Context, remoteMessage: RemoteMessage) {
        sendGenericMessage(context, remoteMessage, MainActivity::class.java)
    }
}
