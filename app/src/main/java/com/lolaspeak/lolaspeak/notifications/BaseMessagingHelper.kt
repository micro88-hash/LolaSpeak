package com.lolaspeak.lolaspeak.notifications

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.google.firebase.messaging.RemoteMessage
import com.lolaspeak.lolaspeak.BuildConfig

abstract class BaseMessagingHelper {
    abstract fun processRemoteMessage(context: Context, remoteMessage: RemoteMessage)

    protected fun sendGenericMessage(
        context: Context,
        remoteMessage: RemoteMessage,
        activityToOpen: Class<*>,
    ) {
        val messageData = GenericMessageData(remoteMessage)
        val intent = Intent(context, activityToOpen).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        NotificationHelper.notify(
            context,
            pendingIntent,
            messageData.title,
            messageData.message,
            BuildConfig.NOTIFICATION_CHANNEL_ID,
        )
    }

    protected open class GenericMessageData(remoteMessage: RemoteMessage) {
        val title: String = remoteMessage.data["title"].orEmpty()
        val message: String = remoteMessage.data["message"].orEmpty()
    }

    companion object {
        const val MESSAGE_PARAM = "message"
        const val TITLE_PARAM = "title"
        const val TYPE_PARAM = "type"
    }
}
