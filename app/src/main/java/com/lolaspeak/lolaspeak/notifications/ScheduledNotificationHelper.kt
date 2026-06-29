package com.lolaspeak.lolaspeak.notifications;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import com.lolaspeak.lolaspeak.receivers.BootCompletedReceiver;
import com.lolaspeak.lolaspeak.receivers.DailyAlarmReceiver;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScheduledNotificationHelper.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0002J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ.\u0010\u0018\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/notifications/ScheduledNotificationHelper;", "", "<init>", "()V", "ALARM_TYPE_PRACTICE", "", "ALARM_TYPE_STREAK", "ALARM_TYPE_FREEZE", "ALARM_TYPE_EXTRA", "", "NOTIFICATION_TEXT_EXTRA", "scheduleDailyNotifications", "", "context", "Landroid/content/Context;", "createDailyAlarmIntent", "Landroid/app/PendingIntent;", "alarmType", "createAlarmIntentFlags", "cancelDailyNotifications", "getAlarmManager", "Landroid/app/AlarmManager;", "enableBootReceiver", "disableBootReceiver", "sendNotification", "requestCode", "title", "text", "channelId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ScheduledNotificationHelper {
    public static final String ALARM_TYPE_EXTRA = "alarm_type";
    public static final int ALARM_TYPE_FREEZE = 102;
    public static final int ALARM_TYPE_PRACTICE = 100;
    public static final int ALARM_TYPE_STREAK = 101;
    public static final ScheduledNotificationHelper INSTANCE = new ScheduledNotificationHelper();
    public static final String NOTIFICATION_TEXT_EXTRA = "notification_text";

    private ScheduledNotificationHelper() {
    }

    public final void scheduleDailyNotifications(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LocalStorageInput createInstance = LocalStorage.createInstance(context);
        Intrinsics.checkNotNullExpressionValue(createInstance, "createInstance(...)");
        AlarmManager alarmManager = getAlarmManager(context);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, createInstance.getDailyNotificationTime().hours);
        calendar.set(12, createInstance.getDailyNotificationTime().minutes);
        PendingIntent createDailyAlarmIntent = createDailyAlarmIntent(context, 100);
        if (alarmManager != null) {
            alarmManager.setInexactRepeating(0, calendar.getTimeInMillis(), 86400000L, createDailyAlarmIntent);
        }
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        calendar2.setTimeInMillis(System.currentTimeMillis());
        calendar2.set(11, 10);
        calendar2.set(12, 0);
        PendingIntent createDailyAlarmIntent2 = createDailyAlarmIntent(context, 102);
        if (alarmManager != null) {
            alarmManager.setInexactRepeating(0, calendar2.getTimeInMillis(), 86400000L, createDailyAlarmIntent2);
        }
        Calendar calendar3 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar3, "getInstance(...)");
        calendar3.setTimeInMillis(System.currentTimeMillis());
        calendar3.set(11, 23);
        calendar3.set(12, 0);
        PendingIntent createDailyAlarmIntent3 = createDailyAlarmIntent(context, 101);
        if (alarmManager != null) {
            alarmManager.setInexactRepeating(0, calendar3.getTimeInMillis(), 86400000L, createDailyAlarmIntent3);
        }
    }

    private final PendingIntent createDailyAlarmIntent(Context context, int alarmType) {
        Intent intent = new Intent(context, (Class<?>) DailyAlarmReceiver.class);
        int createAlarmIntentFlags = createAlarmIntentFlags();
        intent.putExtra(ALARM_TYPE_EXTRA, alarmType);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, alarmType, intent, createAlarmIntentFlags);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final int createAlarmIntentFlags() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 33554432;
        }
        return C.BUFFER_FLAG_FIRST_SAMPLE;
    }

    public final void cancelDailyNotifications(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PendingIntent createDailyAlarmIntent = createDailyAlarmIntent(context, 100);
        AlarmManager alarmManager = getAlarmManager(context);
        if (alarmManager != null) {
            alarmManager.cancel(createDailyAlarmIntent);
        }
        PendingIntent createDailyAlarmIntent2 = createDailyAlarmIntent(context, 102);
        AlarmManager alarmManager2 = getAlarmManager(context);
        if (alarmManager2 != null) {
            alarmManager2.cancel(createDailyAlarmIntent2);
        }
        PendingIntent createDailyAlarmIntent3 = createDailyAlarmIntent(context, 101);
        AlarmManager alarmManager3 = getAlarmManager(context);
        if (alarmManager3 != null) {
            alarmManager3.cancel(createDailyAlarmIntent3);
        }
    }

    private final AlarmManager getAlarmManager(Context context) {
        return (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    public final void enableBootReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ComponentName componentName = new ComponentName(context, (Class<?>) BootCompletedReceiver.class);
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        packageManager.setComponentEnabledSetting(componentName, 1, 1);
    }

    public final void disableBootReceiver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) BootCompletedReceiver.class), 2, 1);
    }

    public final void sendNotification(Context context, int requestCode, String title, String text, String channelId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        int i = Build.VERSION.SDK_INT >= 31 ? 201326592 : C.BUFFER_FLAG_FIRST_SAMPLE;
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(67108864);
        intent.putExtra(NOTIFICATION_TEXT_EXTRA, text);
        PendingIntent activity = PendingIntent.getActivity(context, requestCode, intent, i);
        NotificationHelper notificationHelper = NotificationHelper.INSTANCE;
        Intrinsics.checkNotNull(activity);
        notificationHelper.notify(context, activity, title, text, channelId);
    }
}
