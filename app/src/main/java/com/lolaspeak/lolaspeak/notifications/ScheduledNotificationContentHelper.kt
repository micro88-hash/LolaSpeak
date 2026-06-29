package com.lolaspeak.lolaspeak.notifications;

import android.content.Context;
import android.content.res.Configuration;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.extensions.DateExtKt;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: ScheduledNotificationContentHelper.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\"\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0002¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/notifications/ScheduledNotificationContentHelper;", "", "<init>", "()V", "updateLastActivity", "", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "getFreezeNotificationContent", "Lcom/lolaspeak/lolaspeak/notifications/ScheduledNotificationContentHelper$NotificationContent;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStreakNotificationContent", "getPracticeNotificationContent", "getLocalizedContext", "currentLanguage", "", "getEpisodeContent", "localizedContext", "contentText", "dayNumber", "", "getPronunciationContent", "getTipsContent", "getFallbackNotificationContent", "getFallbackNotificationContent8DaysPlus", "daysAfterLastLaunch", "getDaysCountAfterLastActivity", "lastLaunchTime", "", "NotificationContent", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ScheduledNotificationContentHelper {
    public static final ScheduledNotificationContentHelper INSTANCE = new ScheduledNotificationContentHelper();

    private ScheduledNotificationContentHelper() {
    }

    public final void updateLastActivity(LocalStorageInput localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "localStorage");
        localStorage.setLastActivityDayMillis(DateExtKt.getStartOfDay(new Date()).getTime());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:32|33))(3:34|35|(1:37))|12|(4:14|(2:15|(2:17|(1:19)(1:27))(2:28|29))|20|(2:24|25))|30))|39|6|7|(0)(0)|12|(0)|30) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        r8 = null;
        r6 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getFreezeNotificationContent(android.content.Context r7, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.NotificationContent> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$getFreezeNotificationContent$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$getFreezeNotificationContent$1 r0 = (com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$getFreezeNotificationContent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$getFreezeNotificationContent$1 r0 = new com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$getFreezeNotificationContent$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r6 = r0.L$2
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Object r7 = r0.L$1
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r7 = (com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput) r7
            java.lang.Object r7 = r0.L$0
            android.content.Context r7 = (android.content.Context) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L78
            goto L75
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput r8 = com.lolaspeak.lolaspeak.services.localstorage.LocalStorage.createInstance(r7)
            java.lang.String r2 = "createInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            java.lang.String r2 = r8.getCurrentLanguage()
            java.lang.String r5 = "getCurrentLanguage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r5)
            android.content.Context r6 = r6.getLocalizedContext(r7, r2)
            com.lolaspeak.lolaspeak.networking.NetworkApi r2 = com.lolaspeak.lolaspeak.networking.NetworkApi.INSTANCE     // Catch: java.lang.Exception -> L78
            com.lolaspeak.lolaspeak.networking.NetworkApiService r2 = r2.getService()     // Catch: java.lang.Exception -> L78
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L78
            r0.L$0 = r7     // Catch: java.lang.Exception -> L78
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> L78
            r0.L$1 = r7     // Catch: java.lang.Exception -> L78
            r0.L$2 = r6     // Catch: java.lang.Exception -> L78
            r0.label = r3     // Catch: java.lang.Exception -> L78
            java.lang.Object r8 = r2.getNotificationInfo(r0)     // Catch: java.lang.Exception -> L78
            if (r8 != r1) goto L75
            return r1
        L75:
            com.lolaspeak.lolaspeak.networking.model.notifications.NotificationInfo r8 = (com.lolaspeak.lolaspeak.networking.model.notifications.NotificationInfo) r8     // Catch: java.lang.Exception -> L78
            goto L79
        L78:
            r8 = r4
        L79:
            if (r8 == 0) goto Ldd
            java.util.Date r7 = new java.util.Date
            r7.<init>()
            java.util.Date r7 = com.lolaspeak.lolaspeak.extensions.DateExtKt.getDayBefore(r7)
            java.lang.String r7 = com.lolaspeak.lolaspeak.extensions.DateExtKt.toShortDateString(r7)
            java.util.List r8 = r8.getStreaks()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L92:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r8.next()
            r1 = r0
            com.lolaspeak.lolaspeak.networking.model.streak.StreakData r1 = (com.lolaspeak.lolaspeak.networking.model.streak.StreakData) r1
            java.lang.String r1 = r1.getDate()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r1 == 0) goto L92
            goto Lab
        Laa:
            r0 = r4
        Lab:
            com.lolaspeak.lolaspeak.networking.model.streak.StreakData r0 = (com.lolaspeak.lolaspeak.networking.model.streak.StreakData) r0
            if (r0 == 0) goto Ldd
            boolean r7 = r0.isFreeze()
            if (r7 == 0) goto Ldd
            android.content.res.Resources r7 = r6.getResources()
            int r8 = com.lolaspeak.lolaspeak.R.array.notifications_used_freeze_title
            java.lang.String[] r7 = r7.getStringArray(r8)
            java.lang.String r7 = com.lolaspeak.lolaspeak.helpers.StringRandomizer.getRandom(r7)
            android.content.res.Resources r6 = r6.getResources()
            int r8 = com.lolaspeak.lolaspeak.R.array.notifications_used_freeze_subtitle
            java.lang.String[] r6 = r6.getStringArray(r8)
            java.lang.String r6 = com.lolaspeak.lolaspeak.helpers.StringRandomizer.getRandom(r6)
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent r8 = new com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            r8.<init>(r7, r6)
            return r8
        Ldd:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.getFreezeNotificationContent(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:46|47))(3:48|49|(1:51))|12|(6:14|(2:15|(2:17|(1:19)(1:41))(2:42|43))|20|(2:21|(2:23|(1:25)(1:38))(2:39|40))|26|(2:29|(2:35|36)))|44))|53|6|7|(0)(0)|12|(0)|44) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0078, code lost:
    
        r8 = null;
        r6 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v8, types: [android.content.Context] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getStreakNotificationContent(android.content.Context r7, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.NotificationContent> r8) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.getStreakNotificationContent(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        if (r0.equals("TIPS") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d2, code lost:
    
        r8 = getTipsContent(r1, r9.getTitle(), r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00cf, code lost:
    
        if (r0.equals("WATCH_VIDEOS") == false) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPracticeNotificationContent(android.content.Context r8, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.NotificationContent> r9) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.getPracticeNotificationContent(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Context getLocalizedContext(Context context, String currentLanguage) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(currentLanguage));
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
    }

    private final NotificationContent getEpisodeContent(Context localizedContext, String contentText, int dayNumber) {
        int i = (dayNumber == 1 || dayNumber == 3) ? 1 : 0;
        String[] stringArray = localizedContext.getResources().getStringArray(R.array.notifications_daily_episode_title);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = localizedContext.getResources().getStringArray(R.array.notifications_daily_episode_text);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        String str = (String) ArraysKt.getOrNull(stringArray, i);
        String str2 = (String) ArraysKt.getOrNull(stringArray2, i);
        if (str == null || str2 == null) {
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(str2, Arrays.copyOf(new Object[]{contentText}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return new NotificationContent(str, format);
    }

    private final NotificationContent getPronunciationContent(Context localizedContext, String contentText, int dayNumber) {
        int i = dayNumber != 1 ? dayNumber != 2 ? 1 : 0 : 2;
        int i2 = (dayNumber == 1 || dayNumber == 3) ? 2 : 0;
        String[] stringArray = localizedContext.getResources().getStringArray(R.array.notifications_daily_pronunciation_title);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = localizedContext.getResources().getStringArray(R.array.notifications_daily_pronunciation_text);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        String str = (String) ArraysKt.getOrNull(stringArray, i);
        String str2 = (String) ArraysKt.getOrNull(stringArray2, i2);
        if (str == null || str2 == null) {
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(str2, Arrays.copyOf(new Object[]{contentText}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return new NotificationContent(str, format);
    }

    private final NotificationContent getTipsContent(Context localizedContext, String contentText, int dayNumber) {
        int i = dayNumber - 1;
        int i2 = dayNumber == 1 ? 0 : 2;
        String[] stringArray = localizedContext.getResources().getStringArray(R.array.notifications_daily_watch_title);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = localizedContext.getResources().getStringArray(R.array.notifications_daily_watch_text);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        String str = (String) ArraysKt.getOrNull(stringArray, i);
        String str2 = (String) ArraysKt.getOrNull(stringArray2, i2);
        if (str == null || str2 == null) {
            return null;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(str2, Arrays.copyOf(new Object[]{contentText}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return new NotificationContent(str, format);
    }

    private final NotificationContent getFallbackNotificationContent(Context localizedContext) {
        int random = RangesKt.random(new IntRange(0, 5), Random.INSTANCE);
        String[] stringArray = localizedContext.getResources().getStringArray(R.array.notifications_daily_fallback_title);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String[] stringArray2 = localizedContext.getResources().getStringArray(R.array.notifications_daily_fallback_text);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getStringArray(...)");
        String str = (String) ArraysKt.getOrNull(stringArray, random);
        String str2 = (String) ArraysKt.getOrNull(stringArray2, random);
        if (str == null || str2 == null) {
            return null;
        }
        return new NotificationContent(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.NotificationContent getFallbackNotificationContent8DaysPlus(android.content.Context r21, int r22) {
        /*
            r20 = this;
            r0 = r22
            android.content.res.Resources r1 = r21.getResources()
            int r2 = com.lolaspeak.lolaspeak.R.array.notifications_daily_fallback_title
            java.lang.String[] r1 = r1.getStringArray(r2)
            java.lang.String r2 = "getStringArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r4 = 1
            r5 = 0
            r6 = 400(0x190, float:5.6E-43)
            r7 = 300(0x12c, float:4.2E-43)
            r8 = 200(0xc8, float:2.8E-43)
            r9 = 120(0x78, float:1.68E-43)
            r10 = 80
            r11 = 60
            r12 = 40
            r13 = 20
            r14 = 5
            r15 = 4
            r16 = 3
            r17 = 0
            r20 = 2
            r3 = 8
            if (r0 == r3) goto L5c
            if (r0 == r13) goto L59
            if (r0 == r12) goto L56
            if (r0 == r11) goto L53
            if (r0 == r10) goto L50
            if (r0 == r9) goto L4d
            if (r0 == r8) goto L4a
            if (r0 == r7) goto L47
            if (r0 == r6) goto L44
            r18 = r4
            r1 = r17
            goto L60
        L44:
            r1 = r1[r14]
            goto L5e
        L47:
            r1 = r1[r15]
            goto L5e
        L4a:
            r1 = r1[r16]
            goto L5e
        L4d:
            r1 = r1[r14]
            goto L5e
        L50:
            r1 = r1[r15]
            goto L5e
        L53:
            r1 = r1[r16]
            goto L5e
        L56:
            r1 = r1[r20]
            goto L5e
        L59:
            r1 = r1[r4]
            goto L5e
        L5c:
            r1 = r1[r5]
        L5e:
            r18 = r4
        L60:
            android.content.res.Resources r4 = r21.getResources()
            r19 = r5
            int r5 = com.lolaspeak.lolaspeak.R.array.notifications_daily_fallback_text
            java.lang.String[] r4 = r4.getStringArray(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            if (r0 == r3) goto L9c
            if (r0 == r13) goto L99
            if (r0 == r12) goto L96
            if (r0 == r11) goto L93
            if (r0 == r10) goto L90
            if (r0 == r9) goto L8d
            if (r0 == r8) goto L8a
            if (r0 == r7) goto L87
            if (r0 == r6) goto L84
            r0 = r17
            goto L9e
        L84:
            r0 = r4[r14]
            goto L9e
        L87:
            r0 = r4[r15]
            goto L9e
        L8a:
            r0 = r4[r16]
            goto L9e
        L8d:
            r0 = r4[r14]
            goto L9e
        L90:
            r0 = r4[r15]
            goto L9e
        L93:
            r0 = r4[r16]
            goto L9e
        L96:
            r0 = r4[r20]
            goto L9e
        L99:
            r0 = r4[r18]
            goto L9e
        L9c:
            r0 = r4[r19]
        L9e:
            if (r1 == 0) goto La8
            if (r0 == 0) goto La8
            com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent r2 = new com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent
            r2.<init>(r1, r0)
            return r2
        La8:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper.getFallbackNotificationContent8DaysPlus(android.content.Context, int):com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper$NotificationContent");
    }

    private final int getDaysCountAfterLastActivity(long lastLaunchTime) {
        return (int) ((new Date().getTime() - lastLaunchTime) / 86400000);
    }

    /* compiled from: ScheduledNotificationContentHelper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/notifications/ScheduledNotificationContentHelper$NotificationContent;", "", "title", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotificationContent {
        private final String text;
        private final String title;

        public static /* synthetic */ NotificationContent copy$default(NotificationContent notificationContent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = notificationContent.title;
            }
            if ((i & 2) != 0) {
                str2 = notificationContent.text;
            }
            return notificationContent.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final NotificationContent copy(String title, String text) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            return new NotificationContent(title, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotificationContent)) {
                return false;
            }
            NotificationContent notificationContent = (NotificationContent) other;
            return Intrinsics.areEqual(this.title, notificationContent.title) && Intrinsics.areEqual(this.text, notificationContent.text);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "NotificationContent(title=" + this.title + ", text=" + this.text + ")";
        }

        public NotificationContent(String title, String text) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.title = title;
            this.text = text;
        }


    }
}
