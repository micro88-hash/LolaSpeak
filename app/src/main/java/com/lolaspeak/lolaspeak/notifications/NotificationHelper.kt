package com.lolaspeak.lolaspeak.notifications

import android.app.Notification
import android.app.NotificationChannel
import android.app.PendingIntent
import android.content.Context
import android.graphics.BitmapFactory
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.fragment.app.FragmentActivity
import android.app.NotificationManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.permissionx.guolindev.PermissionX
import kotlin.random.Random

object NotificationHelper {
    val INSTANCE: NotificationHelper get() = this

    fun notify(
        context: Context,
        pendingIntent: PendingIntent,
        title: String,
        text: String,
        channelId: String,
    ) {
        val notificationManager = NotificationManagerCompat.from(context)
        if (notificationManager.areNotificationsEnabled()) {
            notificationManager.notify(
                Random.nextInt(1, Int.MAX_VALUE),
                buildNotification(context, pendingIntent, title, text, channelId),
            )
        }
    }

    private fun buildNotification(
        context: Context,
        pendingIntent: PendingIntent,
        title: String,
        text: String,
        channelId: String,
    ): Notification {
        val localStorage = LocalStorage.createInstance(context)
        val iconData = AppIconSelectorHelper.getIconData(localStorage.currentIconId)
        return NotificationCompat.Builder(context, channelId)
            .setContentIntent(pendingIntent)
            .setContentTitle(title)
            .setColor(context.getColor(R.color.notification_bg_color))
            .setLargeIcon(
                BitmapFactory.decodeResource(context.resources, iconData.iconResource),
            )
            .setSmallIcon(R.drawable.ic_stat_name)
            .setContentText(text)
            .setAutoCancel(true)
            .build()
    }

    fun requestPermission(
        context: FragmentActivity,
        showExplanations: Boolean,
        result: (Boolean) -> Unit,
    ) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permissions = PermissionX.init(context)
                .permissions(PermissionX.permission.POST_NOTIFICATIONS)
            if (showExplanations) {
                permissions.onExplainRequestReason { scope, deniedList ->
                    scope.showRequestReasonDialog(
                        deniedList,
                        context.getString(R.string.notifications_request_permissions),
                        context.getString(R.string.common_ok),
                        context.getString(R.string.common_cancel),
                    )
                }
                permissions.onForwardToSettings { scope, deniedList ->
                    scope.showForwardToSettingsDialog(
                        deniedList,
                        context.getString(R.string.notifications_request_permissions_in_settings),
                        context.getString(R.string.common_settings),
                        context.getString(R.string.common_cancel),
                    )
                }
            }
            permissions.request { granted, _, _ ->
                result(granted)
            }
        } else {
            result(NotificationManagerCompat.from(context).areNotificationsEnabled())
        }
    }

    fun createNotificationChannel(context: Context, channelId: String, channelName: String) {
        NotificationManagerCompat.from(context).createNotificationChannel(
            NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_DEFAULT),
        )
    }
}
