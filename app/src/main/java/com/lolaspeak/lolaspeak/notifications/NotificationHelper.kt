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
import com.google.android.gms.common.internal.BaseGmsClient
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.ForwardToSettingsCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.permissionx.guolindev.request.ExplainScope
import com.permissionx.guolindev.request.ForwardScope
import com.permissionx.guolindev.request.PermissionBuilder
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.random.Random
object NotificationHelper {
    private var xi: ,
    private var from: NotificationManagerCompat
    fun buildNotification(context: Context, pendingIntent: PendingIntent, title: String, text: String, channelId: String): Notification {
        val createInstance: LocalStorageInput = LocalStorage.createInstance(context)
        Intrinsics.checkNotNullExpressionValue(createInstance, "createInstance(...)")
        val build: Notification = NotificationCompat.Builder(context, channelId).setContentIntent(pendingIntent).setContentTitle(title).setColor(context.getColor(R.color.notification_bg_color)).setLargeIcon(BitmapFactory.decodeResource(context.getResources(), AppIconSelectorHelper.INSTANCE.getIconData(createInstance.getCurrentIconId()).getIconResource())).setSmallIcon(R.drawable.ic_stat_name).setContentText(text).setAutoCancel(true).build()
        Intrinsics.checkNotNullExpressionValue(build, "build(...)")
        return build
    }
    fun requestPermission(context: FragmentActivity, showExplanations: Boolean, result: Function1<Boolean, Unit>): Unit {
        if (Build.VERSION.SDK_INT >= 33) {
        val permissions: PermissionBuilder = PermissionX.init(context).permissions(PermissionX.permission.POST_NOTIFICATIONS)
        if (showExplanations) {
        permissions.onExplainRequestReason(ExplainReasonCallback() {                     override // com.permissionx.guolindev.callback.ExplainReasonCallback
        void onExplainReason(ExplainScope explainScope, List list) {
        NotificationHelper.requestPermission$lambda$0$0(FragmentActivity.this, explainScope, list)
        })
        permissions.onForwardToSettings(ForwardToSettingsCallback() {                     override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
        void onForwardToSettings(ForwardScope forwardScope, List list) {
        NotificationHelper.requestPermission$lambda$0$1(FragmentActivity.this, forwardScope, list)
        })
        permissions.request(RequestCallback() {                 override // com.permissionx.guolindev.callback.RequestCallback
        void onResult(boolean z, List list, List list2) {
        NotificationHelper.requestPermission$lambda$1(Function1.this, z, list, list2)
        })
        return
        result.invoke(Boolean.valueOf(NotificationManagerCompat.from(context).areNotificationsEnabled()))
    }
    private var string: String
    private var string2: String
    private var string: String
    private var string2: String
    fun createNotificationChannel(context: Context, channelId: String, channelName: String): Unit {
        NotificationManagerCompat.from(context).createNotificationChannel(NotificationChannel(channelId, channelName, 3))
    }
}
