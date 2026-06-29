package com.lolaspeak.lolaspeak.notifications

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.google.firebase.messaging.RemoteMessage
import com.lolaspeak.lolaspeak.BuildConfig
class BaseMessagingHelper {
    private var xi: ,
    private val TITLE_PARAM: String
    private val TYPE_PARAM: String
    fun sendGenericMessage(context: Context, remoteMessage: RemoteMessage, activityToOpen: Class<?>): Unit {
        val genericMessageData: GenericMessageData = GenericMessageData(remoteMessage)
        val intent: Intent = Intent(context, activityToOpen)
        intent.setFlags(67108864)
        val activity: PendingIntent = PendingIntent.getActivity(context, 0, intent, 201326592)
        val notificationHelper: NotificationHelper = NotificationHelper.INSTANCE
        Intrinsics.checkNotNull(activity)
        notificationHelper.notify(context, activity, genericMessageData.getTitle(), genericMessageData.getMessage(), BuildConfig.NOTIFICATION_CHANNEL_ID)
    }
    private var d2: ,
    private var k: ,
    private val title: String
    fun GenericMessageData(remoteMessage: RemoteMessage): public {
        val str: String = remoteMessage.getData().get("title")
        title = str == null ? "" : str
        val str2: String = remoteMessage.getData().get("message")
        message = str2 != null ? str2 : ""
    }
    fun getTitle(): String {
        return title
    }
    fun getMessage(): String {
        return message
    }
}
