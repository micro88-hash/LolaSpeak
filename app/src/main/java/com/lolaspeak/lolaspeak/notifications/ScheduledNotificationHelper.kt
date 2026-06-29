package com.lolaspeak.lolaspeak.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.media3.common.C
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.receivers.BootCompletedReceiver
import com.lolaspeak.lolaspeak.receivers.DailyAlarmReceiver
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.util.Calendar
object ScheduledNotificationHelper {
    private var xi: ,
    private val ALARM_TYPE_FREEZE: Int
    private val ALARM_TYPE_PRACTICE: Int
    private val ALARM_TYPE_STREAK: Int
    private val NOTIFICATION_TEXT_EXTRA: String
    fun ScheduledNotificationHelper(): private {

    }
    fun scheduleDailyNotifications(context: Context): Unit {
        val createInstance: LocalStorageInput = LocalStorage.createInstance(context)
        Intrinsics.checkNotNullExpressionValue(createInstance, "createInstance(...)")
        val alarmManager: AlarmManager = getAlarmManager(context)
        val calendar: Calendar = Calendar.getInstance()
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)")
        calendar.setTimeInMillis(System.currentTimeMillis())
        calendar.set(11, createInstance.getDailyNotificationTime().hours)
        calendar.set(12, createInstance.getDailyNotificationTime().minutes)
        val createDailyAlarmIntent: PendingIntent = createDailyAlarmIntent(context, 100)
        if (alarmManager != null) {
        alarmManager.setInexactRepeating(0, calendar.getTimeInMillis(), 86400000L, createDailyAlarmIntent)
        val calendar2: Calendar = Calendar.getInstance()
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)")
        calendar2.setTimeInMillis(System.currentTimeMillis())
        calendar2.set(11, 10)
        calendar2.set(12, 0)
        val createDailyAlarmIntent2: PendingIntent = createDailyAlarmIntent(context, 102)
        if (alarmManager != null) {
        alarmManager.setInexactRepeating(0, calendar2.getTimeInMillis(), 86400000L, createDailyAlarmIntent2)
        val calendar3: Calendar = Calendar.getInstance()
        Intrinsics.checkNotNullExpressionValue(calendar3, "getInstance(...)")
        calendar3.setTimeInMillis(System.currentTimeMillis())
        calendar3.set(11, 23)
        calendar3.set(12, 0)
        val createDailyAlarmIntent3: PendingIntent = createDailyAlarmIntent(context, 101)
        if (alarmManager != null) {
        alarmManager.setInexactRepeating(0, calendar3.getTimeInMillis(), 86400000L, createDailyAlarmIntent3)
    }
    fun createDailyAlarmIntent(context: Context, alarmType: Int): PendingIntent {
        val intent: Intent = Intent(context, (Class<?>) DailyAlarmReceiver.class)
        val createAlarmIntentFlags: Int = createAlarmIntentFlags()
        intent.putExtra(ALARM_TYPE_EXTRA, alarmType)
        val broadcast: PendingIntent = PendingIntent.getBroadcast(context, alarmType, intent, createAlarmIntentFlags)
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)")
        return broadcast
    }
    fun createAlarmIntentFlags(): Int {
        if (Build.VERSION.SDK_INT >= 31) {
        return 33554432
        return C.BUFFER_FLAG_FIRST_SAMPLE
    }
    fun cancelDailyNotifications(context: Context): Unit {
        val createDailyAlarmIntent: PendingIntent = createDailyAlarmIntent(context, 100)
        val alarmManager: AlarmManager = getAlarmManager(context)
        if (alarmManager != null) {
        alarmManager.cancel(createDailyAlarmIntent)
        val createDailyAlarmIntent2: PendingIntent = createDailyAlarmIntent(context, 102)
        val alarmManager2: AlarmManager = getAlarmManager(context)
        if (alarmManager2 != null) {
        alarmManager2.cancel(createDailyAlarmIntent2)
        val createDailyAlarmIntent3: PendingIntent = createDailyAlarmIntent(context, 101)
        val alarmManager3: AlarmManager = getAlarmManager(context)
        if (alarmManager3 != null) {
        alarmManager3.cancel(createDailyAlarmIntent3)
    }
    fun getAlarmManager(context: Context): AlarmManager {
        return (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)
    }
    fun enableBootReceiver(context: Context): Unit {
        val componentName: ComponentName = ComponentName(context, (Class<?>) BootCompletedReceiver.class)
        val packageManager: PackageManager = context.getPackageManager()
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)")
        packageManager.setComponentEnabledSetting(componentName, 1, 1)
    }
    fun disableBootReceiver(context: Context): Unit {
        context.getPackageManager().setComponentEnabledSetting(ComponentName(context, (Class<?>) BootCompletedReceiver.class), 2, 1)
    }
    fun sendNotification(context: Context, requestCode: Int, title: String, text: String, channelId: String): Unit {
        val i: Int = Build.VERSION.SDK_INT >= 31 ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE
        val intent: Intent = Intent(context, (Class<?>) MainActivity.class)
        intent.setFlags(67108864)
        intent.putExtra(NOTIFICATION_TEXT_EXTRA, text)
        val activity: PendingIntent = PendingIntent.getActivity(context, requestCode, intent, i)
        val notificationHelper: NotificationHelper = NotificationHelper.INSTANCE
        Intrinsics.checkNotNull(activity)
        notificationHelper.notify(context, activity, title, text, channelId)
    }
}
