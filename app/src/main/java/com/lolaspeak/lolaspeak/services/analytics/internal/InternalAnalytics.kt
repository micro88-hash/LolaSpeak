package com.lolaspeak.lolaspeak.services.analytics.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.FirebaseUserMetadata;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.TokenAuthenticator;
import com.lolaspeak.lolaspeak.networking.TokenInterceptor;
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import io.sentry.ProfilingTraceData;
import io.sentry.protocol.Device;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* compiled from: InternalAnalytics.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\"\u0018\u0000 S2\u00020\u0001:\u0017=>?@ABCDEFGHIJKLMNOPQRSB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\tJ\u0016\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u001c\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\tJ\u0016\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\tJ\u0016\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\u0016\u0010#\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\u0010\u0010$\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\tJ\u0016\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012JR\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\r2\f\u00101\u001a\b\u0012\u0004\u0012\u00020-022\f\u00103\u001a\b\u0012\u0004\u0012\u00020-02H\u0096@¢\u0006\u0002\u00104J&\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020+2\u0006\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020\rH\u0096@¢\u0006\u0002\u00109J\u0016\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020-H\u0096@¢\u0006\u0002\u0010<R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics;", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalyticsInput;", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "eventFirstLaunch", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$FirstLaunchEventResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInstanceId", "", "instanceId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventNotificationEnabled", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventLanguage", "language", "eventUsersLevel", "level", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventOnboardingFinished", "eventJourneysItemFinished", "kind", "eventTipFinished", "eventEpisodeFinished", "quality", "", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventWatchVideoFinished", "eventPhraseFinished", "eventChatFinished", "getTokenForUserIdChanging", "changeUserId", "token", "experimentAndroidPaywallMar16", "isNew", "eventOnboardingFlowFinished", "onboardingFlowTime", "", "topicsCount", "", "strugglesCount", "strugglesVideosCount", "name", "how", "", "why", "(JIIILjava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventSubscriptionSuccessful", "paywallTime", "paywallActivitiesCount", "paywallSource", "(JILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventCancelSubscriptionView", "step", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Service", "EventKind", "RequestBody", "FirstLaunchV2Properties", "FirstLaunchV3Properties", "FirstLaunchEventResult", "NotificationEnabledProperties", "UsersLevelProperties", "JourneysItemFinishedProperties", "EpisodeFinishedProperties", "PhraseFinishedProperties", "ChatFinishedProperties", "TipFinishedProperties", "WatchVideoFinishedProperties", "IdChangingResponse", "IdChangingRequest", "LanguageRequest", "InstanceIdRequest", "ExperimentRequest", "OnboardingFlowFinishedProperties", "SubscriptionSuccessfulProperties", "CancelSubscriptionViewProperties", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InternalAnalytics implements InternalAnalyticsInput {
    private static final long MAX_TIME_FROM_CREATION_DATE_MILLIS = 86400000;
    private static final Lazy<OkHttpClient> httpClient$delegate;
    private static final boolean isDebugMode = false;
    private static final String locale;
    private static final Lazy<Retrofit> retrofit$delegate;
    private static final Lazy<Service> service$delegate;
    private final WeakReference<Context> context;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String osVersion = Build.VERSION.RELEASE;
    private static final String deviceModel = Build.MANUFACTURER + " " + Build.MODEL;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bb\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000b2\b\b\u0001\u0010\u0004\u001a\u00020\u0012H§@¢\u0006\u0002\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$Service;", "", "sendEvent", "", "body", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$RequestBody;", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestTokenForUserIdChanging", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$IdChangingResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changeUserId", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$IdChangingRequest;", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$IdChangingRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "instanceId", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$InstanceIdRequest;", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$InstanceIdRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushExperiment", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$ExperimentRequest;", "(Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$ExperimentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    interface Service {
        @POST("/api/v1/change_id")
        Object changeUserId(@Body IdChangingRequest idChangingRequest, Continuation<? super OkResponse> continuation);

        @POST("/api/v1/instance_id")
        Object instanceId(@Body InstanceIdRequest instanceIdRequest, Continuation<? super OkResponse> continuation);

        @POST("/api/v1/experiments")
        Object pushExperiment(@Body ExperimentRequest experimentRequest, Continuation<? super OkResponse> continuation);

        @GET("/api/v1/change_id")
        Object requestTokenForUserIdChanging(Continuation<? super IdChangingResponse> continuation);

        @POST("/api/v1/analytics")
        Object sendEvent(@Body RequestBody requestBody, Continuation<? super Unit> continuation);
    }

    public InternalAnalytics(WeakReference<Context> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventFirstLaunch(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.FirstLaunchEventResult> r22) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventFirstLaunch(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(2:28|(1:30))))|12|13|14))|33|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        r3.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setInstanceId(java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$setInstanceId$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$setInstanceId$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$setInstanceId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r3 = r0.label
            int r3 = r3 - r2
            r0.label = r3
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$setInstanceId$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$setInstanceId$1
            r0.<init>(r3, r5)
        L19:
            java.lang.Object r3 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L66
            goto L6a
        L2e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L36:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r3 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r3 == 0) goto L40
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L40:
            r3 = r4
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L66
            if (r3 == 0) goto L6a
            int r3 = r3.length()     // Catch: java.lang.Exception -> L66
            if (r3 != 0) goto L4c
            goto L6a
        L4c:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r3 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L66
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r3 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r3)     // Catch: java.lang.Exception -> L66
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$InstanceIdRequest r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$InstanceIdRequest     // Catch: java.lang.Exception -> L66
            r1.<init>(r4)     // Catch: java.lang.Exception -> L66
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)     // Catch: java.lang.Exception -> L66
            r0.L$0 = r4     // Catch: java.lang.Exception -> L66
            r0.label = r2     // Catch: java.lang.Exception -> L66
            java.lang.Object r3 = r3.instanceId(r1, r0)     // Catch: java.lang.Exception -> L66
            if (r3 != r5) goto L6a
            return r5
        L66:
            r3 = move-exception
            r3.printStackTrace()
        L6a:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.setInstanceId(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventNotificationEnabled(boolean r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventNotificationEnabled$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventNotificationEnabled$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventNotificationEnabled$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventNotificationEnabled$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventNotificationEnabled$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            boolean r6 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L5b
            goto L5b
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r5 == 0) goto L3e
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L3e:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L5b
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r5)     // Catch: java.lang.Exception -> L5b
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L5b
            java.lang.String r3 = "NOTIFICATION_ENABLED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$NotificationEnabledProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$NotificationEnabledProperties     // Catch: java.lang.Exception -> L5b
            r4.<init>(r6)     // Catch: java.lang.Exception -> L5b
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L5b
            r0.Z$0 = r6     // Catch: java.lang.Exception -> L5b
            r0.label = r2     // Catch: java.lang.Exception -> L5b
            java.lang.Object r5 = r5.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L5b
            if (r5 != r7) goto L5b
            return r7
        L5b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventNotificationEnabled(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventLanguage(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventLanguage$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventLanguage$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventLanguage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventLanguage$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventLanguage$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L61
            goto L61
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r5 == 0) goto L40
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L40:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L61
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r5)     // Catch: java.lang.Exception -> L61
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L61
            java.lang.String r3 = "LANGUAGE"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$LanguageRequest r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$LanguageRequest     // Catch: java.lang.Exception -> L61
            r4.<init>(r6)     // Catch: java.lang.Exception -> L61
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L61
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L61
            r0.L$0 = r6     // Catch: java.lang.Exception -> L61
            r0.label = r2     // Catch: java.lang.Exception -> L61
            java.lang.Object r5 = r5.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L61
            if (r5 != r7) goto L61
            return r7
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventLanguage(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventUsersLevel(com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventUsersLevel$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventUsersLevel$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventUsersLevel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventUsersLevel$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventUsersLevel$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r7 = r0.L$0
            com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel r7 = (com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel) r7
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L65
            goto L65
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r6 == 0) goto L40
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L40:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L65
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r6)     // Catch: java.lang.Exception -> L65
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L65
            java.lang.String r3 = "USER_LEVEL"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$UsersLevelProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$UsersLevelProperties     // Catch: java.lang.Exception -> L65
            java.lang.String r5 = r7.name()     // Catch: java.lang.Exception -> L65
            r4.<init>(r5)     // Catch: java.lang.Exception -> L65
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L65
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L65
            r0.L$0 = r7     // Catch: java.lang.Exception -> L65
            r0.label = r2     // Catch: java.lang.Exception -> L65
            java.lang.Object r6 = r6.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L65
            if (r6 != r8) goto L65
            return r8
        L65:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventUsersLevel(com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(2:18|(2:20|21)(2:22|(1:24)))|11|12|13))|26|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventOnboardingFinished(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFinished$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFinished$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFinished$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFinished$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L56
            goto L56
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r5 == 0) goto L3c
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L3c:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L56
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r5)     // Catch: java.lang.Exception -> L56
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L56
            java.lang.String r3 = "ONBOARDING_FINISHED"
            java.util.Map r4 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Exception -> L56
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L56
            r0.label = r2     // Catch: java.lang.Exception -> L56
            java.lang.Object r5 = r5.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L56
            if (r5 != r6) goto L56
            return r6
        L56:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventOnboardingFinished(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventJourneysItemFinished(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventJourneysItemFinished$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventJourneysItemFinished$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventJourneysItemFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventJourneysItemFinished$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventJourneysItemFinished$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L61
            goto L61
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r5 == 0) goto L40
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L40:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L61
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r5)     // Catch: java.lang.Exception -> L61
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L61
            java.lang.String r3 = "JOURNEYS_ITEM_FINISHED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$JourneysItemFinishedProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$JourneysItemFinishedProperties     // Catch: java.lang.Exception -> L61
            r4.<init>(r6)     // Catch: java.lang.Exception -> L61
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L61
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L61
            r0.L$0 = r6     // Catch: java.lang.Exception -> L61
            r0.label = r2     // Catch: java.lang.Exception -> L61
            java.lang.Object r5 = r5.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L61
            if (r5 != r7) goto L61
            return r7
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventJourneysItemFinished(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(2:18|(2:20|21)(2:22|(1:24)))|11|12|13))|26|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventTipFinished(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventTipFinished$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventTipFinished$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventTipFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventTipFinished$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventTipFinished$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L59
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r7 == 0) goto L3c
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L3c:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r7 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L59
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r7 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r7)     // Catch: java.lang.Exception -> L59
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L59
            java.lang.String r3 = "PRACTICE_FINISHED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$TipFinishedProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$TipFinishedProperties     // Catch: java.lang.Exception -> L59
            r5 = 3
            r6 = 0
            r4.<init>(r6, r6, r5, r6)     // Catch: java.lang.Exception -> L59
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L59
            r0.label = r2     // Catch: java.lang.Exception -> L59
            java.lang.Object r7 = r7.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L59
            if (r7 != r8) goto L59
            return r8
        L59:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventTipFinished(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventEpisodeFinished(float r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventEpisodeFinished$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventEpisodeFinished$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventEpisodeFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventEpisodeFinished$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventEpisodeFinished$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            float r7 = r0.F$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L5c
            goto L5c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r6 == 0) goto L3e
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L3e:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L5c
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r6)     // Catch: java.lang.Exception -> L5c
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L5c
            java.lang.String r3 = "PRACTICE_FINISHED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$EpisodeFinishedProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$EpisodeFinishedProperties     // Catch: java.lang.Exception -> L5c
            r5 = 0
            r4.<init>(r5, r7, r2, r5)     // Catch: java.lang.Exception -> L5c
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L5c
            r0.F$0 = r7     // Catch: java.lang.Exception -> L5c
            r0.label = r2     // Catch: java.lang.Exception -> L5c
            java.lang.Object r6 = r6.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L5c
            if (r6 != r8) goto L5c
            return r8
        L5c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventEpisodeFinished(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(2:18|(2:20|21)(2:22|(1:24)))|11|12|13))|26|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventWatchVideoFinished(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventWatchVideoFinished$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventWatchVideoFinished$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventWatchVideoFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventWatchVideoFinished$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventWatchVideoFinished$1
            r0.<init>(r7, r8)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L59
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r7 == 0) goto L3c
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L3c:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r7 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L59
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r7 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r7)     // Catch: java.lang.Exception -> L59
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L59
            java.lang.String r3 = "PRACTICE_FINISHED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$WatchVideoFinishedProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$WatchVideoFinishedProperties     // Catch: java.lang.Exception -> L59
            r5 = 3
            r6 = 0
            r4.<init>(r6, r6, r5, r6)     // Catch: java.lang.Exception -> L59
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L59
            r0.label = r2     // Catch: java.lang.Exception -> L59
            java.lang.Object r7 = r7.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L59
            if (r7 != r8) goto L59
            return r8
        L59:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventWatchVideoFinished(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventPhraseFinished(float r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventPhraseFinished$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventPhraseFinished$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventPhraseFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventPhraseFinished$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventPhraseFinished$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            float r7 = r0.F$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L5c
            goto L5c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r6 == 0) goto L3e
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L3e:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L5c
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r6)     // Catch: java.lang.Exception -> L5c
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L5c
            java.lang.String r3 = "PRACTICE_FINISHED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$PhraseFinishedProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$PhraseFinishedProperties     // Catch: java.lang.Exception -> L5c
            r5 = 0
            r4.<init>(r5, r7, r2, r5)     // Catch: java.lang.Exception -> L5c
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L5c
            r0.F$0 = r7     // Catch: java.lang.Exception -> L5c
            r0.label = r2     // Catch: java.lang.Exception -> L5c
            java.lang.Object r6 = r6.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L5c
            if (r6 != r8) goto L5c
            return r8
        L5c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventPhraseFinished(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventChatFinished(float r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventChatFinished$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventChatFinished$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventChatFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventChatFinished$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventChatFinished$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            float r7 = r0.F$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L5c
            goto L5c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r6 == 0) goto L3e
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L3e:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L5c
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r6)     // Catch: java.lang.Exception -> L5c
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L5c
            java.lang.String r3 = "PRACTICE_FINISHED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$ChatFinishedProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$ChatFinishedProperties     // Catch: java.lang.Exception -> L5c
            r5 = 0
            r4.<init>(r5, r7, r2, r5)     // Catch: java.lang.Exception -> L5c
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L5c
            r0.F$0 = r7     // Catch: java.lang.Exception -> L5c
            r0.label = r2     // Catch: java.lang.Exception -> L5c
            java.lang.Object r6 = r6.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L5c
            if (r6 != r8) goto L5c
            return r8
        L5c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventChatFinished(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getTokenForUserIdChanging(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$getTokenForUserIdChanging$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$getTokenForUserIdChanging$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$getTokenForUserIdChanging$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$getTokenForUserIdChanging$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$getTokenForUserIdChanging$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L51
            goto L4a
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r4)
            boolean r4 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r4 == 0) goto L3b
            return r2
        L3b:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r4 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L51
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r4 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r4)     // Catch: java.lang.Exception -> L51
            r0.label = r3     // Catch: java.lang.Exception -> L51
            java.lang.Object r4 = r4.requestTokenForUserIdChanging(r0)     // Catch: java.lang.Exception -> L51
            if (r4 != r5) goto L4a
            return r5
        L4a:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$IdChangingResponse r4 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.IdChangingResponse) r4     // Catch: java.lang.Exception -> L51
            java.lang.String r4 = r4.getToken()     // Catch: java.lang.Exception -> L51
            return r4
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.getTokenForUserIdChanging(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|28|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        r3.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object changeUserId(java.lang.String r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$changeUserId$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$changeUserId$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$changeUserId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r3 = r0.label
            int r3 = r3 - r2
            r0.label = r3
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$changeUserId$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$changeUserId$1
            r0.<init>(r3, r5)
        L19:
            java.lang.Object r3 = r0.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L5a
            goto L5e
        L2e:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L36:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r3 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r3 == 0) goto L40
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L40:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r3 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L5a
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r3 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r3)     // Catch: java.lang.Exception -> L5a
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$IdChangingRequest r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$IdChangingRequest     // Catch: java.lang.Exception -> L5a
            r1.<init>(r4)     // Catch: java.lang.Exception -> L5a
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)     // Catch: java.lang.Exception -> L5a
            r0.L$0 = r4     // Catch: java.lang.Exception -> L5a
            r0.label = r2     // Catch: java.lang.Exception -> L5a
            java.lang.Object r3 = r3.changeUserId(r1, r0)     // Catch: java.lang.Exception -> L5a
            if (r3 != r5) goto L5e
            return r5
        L5a:
            r3 = move-exception
            r3.printStackTrace()
        L5e:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.changeUserId(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(3:(1:24)(1:28)|25|(1:27)))|12|13|14))|31|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008f, code lost:
    
        r6.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object experimentAndroidPaywallMar16(boolean r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$experimentAndroidPaywallMar16$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$experimentAndroidPaywallMar16$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$experimentAndroidPaywallMar16$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$experimentAndroidPaywallMar16$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$experimentAndroidPaywallMar16$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L40
            if (r1 != r2) goto L38
            boolean r7 = r0.Z$0
            java.lang.Object r7 = r0.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L8e
            goto L92
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r6 == 0) goto L4a
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L4a:
            if (r7 == 0) goto L4f
            java.lang.String r6 = "new_flow"
            goto L51
        L4f:
            java.lang.String r6 = "old_flow"
        L51:
            java.lang.String r1 = "android_paywall_mar_16"
            java.lang.String r3 = "ab_test_android_19"
            com.revenuecat.purchases.Purchases$Companion r4 = com.revenuecat.purchases.Purchases.INSTANCE     // Catch: java.lang.Exception -> L8e
            com.revenuecat.purchases.Purchases r4 = r4.getSharedInstance()     // Catch: java.lang.Exception -> L8e
            kotlin.Pair r5 = kotlin.TuplesKt.to(r3, r6)     // Catch: java.lang.Exception -> L8e
            java.util.Map r5 = kotlin.collections.MapsKt.mapOf(r5)     // Catch: java.lang.Exception -> L8e
            r4.setAttributes(r5)     // Catch: java.lang.Exception -> L8e
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r4 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L8e
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r4 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r4)     // Catch: java.lang.Exception -> L8e
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$ExperimentRequest r5 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$ExperimentRequest     // Catch: java.lang.Exception -> L8e
            r5.<init>(r1, r6)     // Catch: java.lang.Exception -> L8e
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L8e
            r0.L$0 = r6     // Catch: java.lang.Exception -> L8e
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> L8e
            r0.L$1 = r6     // Catch: java.lang.Exception -> L8e
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r3)     // Catch: java.lang.Exception -> L8e
            r0.L$2 = r6     // Catch: java.lang.Exception -> L8e
            r0.Z$0 = r7     // Catch: java.lang.Exception -> L8e
            r0.label = r2     // Catch: java.lang.Exception -> L8e
            java.lang.Object r6 = r4.pushExperiment(r5, r0)     // Catch: java.lang.Exception -> L8e
            if (r6 != r8) goto L92
            return r8
        L8e:
            r6 = move-exception
            r6.printStackTrace()
        L92:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.experimentAndroidPaywallMar16(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventOnboardingFlowFinished(long r15, int r17, int r18, int r19, java.lang.String r20, java.util.List<java.lang.Integer> r21, java.util.List<java.lang.Integer> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            r14 = this;
            r0 = r23
            boolean r1 = r0 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFlowFinished$1
            if (r1 == 0) goto L16
            r1 = r0
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFlowFinished$1 r1 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFlowFinished$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L16
            int r14 = r1.label
            int r14 = r14 - r3
            r1.label = r14
            goto L1b
        L16:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFlowFinished$1 r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventOnboardingFlowFinished$1
            r1.<init>(r14, r0)
        L1b:
            java.lang.Object r14 = r1.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            int r0 = r1.I$2
            int r0 = r1.I$1
            int r0 = r1.I$0
            long r2 = r1.J$0
            java.lang.Object r0 = r1.L$2
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r1.L$1
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r1.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L9b
            goto L9b
        L40:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L48:
            kotlin.ResultKt.throwOnFailure(r14)
            boolean r14 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r14 == 0) goto L52
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L52:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r14 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L9b
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r14 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r14)     // Catch: java.lang.Exception -> L9b
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r2 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L9b
            java.lang.String r4 = "ONBOARDING_FLOW_FINISHED"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$OnboardingFlowFinishedProperties r5 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$OnboardingFlowFinishedProperties     // Catch: java.lang.Exception -> L9b
            r6 = r15
            r8 = r17
            r9 = r18
            r10 = r19
            r11 = r20
            r12 = r21
            r13 = r22
            r5.<init>(r6, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L9b
            r2.<init>(r4, r5)     // Catch: java.lang.Exception -> L9b
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r20)     // Catch: java.lang.Exception -> L9b
            r1.L$0 = r4     // Catch: java.lang.Exception -> L9b
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r21)     // Catch: java.lang.Exception -> L9b
            r1.L$1 = r4     // Catch: java.lang.Exception -> L9b
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r22)     // Catch: java.lang.Exception -> L9b
            r1.L$2 = r4     // Catch: java.lang.Exception -> L9b
            r6 = r15
            r1.J$0 = r6     // Catch: java.lang.Exception -> L9b
            r8 = r17
            r1.I$0 = r8     // Catch: java.lang.Exception -> L9b
            r9 = r18
            r1.I$1 = r9     // Catch: java.lang.Exception -> L9b
            r10 = r19
            r1.I$2 = r10     // Catch: java.lang.Exception -> L9b
            r1.label = r3     // Catch: java.lang.Exception -> L9b
            java.lang.Object r14 = r14.sendEvent(r2, r1)     // Catch: java.lang.Exception -> L9b
            if (r14 != r0) goto L9b
            return r0
        L9b:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventOnboardingFlowFinished(long, int, int, int, java.lang.String, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventSubscriptionSuccessful(long r6, int r8, java.lang.String r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventSubscriptionSuccessful$1
            if (r0 == 0) goto L14
            r0 = r10
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventSubscriptionSuccessful$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventSubscriptionSuccessful$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventSubscriptionSuccessful$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventSubscriptionSuccessful$1
            r0.<init>(r5, r10)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            int r6 = r0.I$0
            long r6 = r0.J$0
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L69
            goto L69
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r5 == 0) goto L44
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L44:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L69
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r5)     // Catch: java.lang.Exception -> L69
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L69
            java.lang.String r3 = "SUBSCRIPTION_SUCCESSFUL"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$SubscriptionSuccessfulProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$SubscriptionSuccessfulProperties     // Catch: java.lang.Exception -> L69
            r4.<init>(r6, r8, r9)     // Catch: java.lang.Exception -> L69
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L69
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Exception -> L69
            r0.L$0 = r9     // Catch: java.lang.Exception -> L69
            r0.J$0 = r6     // Catch: java.lang.Exception -> L69
            r0.I$0 = r8     // Catch: java.lang.Exception -> L69
            r0.label = r2     // Catch: java.lang.Exception -> L69
            java.lang.Object r5 = r5.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L69
            if (r5 != r10) goto L69
            return r10
        L69:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventSubscriptionSuccessful(long, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(2:19|(2:21|22)(2:23|(1:25)))|12|13|14))|27|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object eventCancelSubscriptionView(int r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventCancelSubscriptionView$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventCancelSubscriptionView$1 r0 = (com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventCancelSubscriptionView$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventCancelSubscriptionView$1 r0 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$eventCancelSubscriptionView$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L5b
            goto L5b
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.isDebugMode
            if (r5 == 0) goto L3e
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L3e:
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Companion r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.INSTANCE     // Catch: java.lang.Exception -> L5b
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$Service r5 = com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.Companion.access$getService(r5)     // Catch: java.lang.Exception -> L5b
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody r1 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$RequestBody     // Catch: java.lang.Exception -> L5b
            java.lang.String r3 = "CANCEL_SUBSCRIPTION_VIEW"
            com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$CancelSubscriptionViewProperties r4 = new com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$CancelSubscriptionViewProperties     // Catch: java.lang.Exception -> L5b
            r4.<init>(r6)     // Catch: java.lang.Exception -> L5b
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L5b
            r0.I$0 = r6     // Catch: java.lang.Exception -> L5b
            r0.label = r2     // Catch: java.lang.Exception -> L5b
            java.lang.Object r5 = r5.sendEvent(r1, r0)     // Catch: java.lang.Exception -> L5b
            if (r5 != r7) goto L5b
            return r7
        L5b:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics.eventCancelSubscriptionView(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$EventKind;", "", "<init>", "(Ljava/lang/String;I)V", "APPLICATION_FIRST_LAUNCH_V2", "APPLICATION_FIRST_LAUNCH_V3", "LANGUAGE", "NOTIFICATION_ENABLED", "USER_LEVEL", "ONBOARDING_FINISHED", "JOURNEYS_ITEM_FINISHED", "PRACTICE_FINISHED", "ONBOARDING_FLOW_FINISHED", "SUBSCRIPTION_SUCCESSFUL", "CANCEL_SUBSCRIPTION_VIEW", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class EventKind {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EventKind[] $VALUES;
        public static final EventKind APPLICATION_FIRST_LAUNCH_V2 = new EventKind("APPLICATION_FIRST_LAUNCH_V2", 0);
        public static final EventKind APPLICATION_FIRST_LAUNCH_V3 = new EventKind("APPLICATION_FIRST_LAUNCH_V3", 1);
        public static final EventKind LANGUAGE = new EventKind("LANGUAGE", 2);
        public static final EventKind NOTIFICATION_ENABLED = new EventKind("NOTIFICATION_ENABLED", 3);
        public static final EventKind USER_LEVEL = new EventKind("USER_LEVEL", 4);
        public static final EventKind ONBOARDING_FINISHED = new EventKind("ONBOARDING_FINISHED", 5);
        public static final EventKind JOURNEYS_ITEM_FINISHED = new EventKind("JOURNEYS_ITEM_FINISHED", 6);
        public static final EventKind PRACTICE_FINISHED = new EventKind("PRACTICE_FINISHED", 7);
        public static final EventKind ONBOARDING_FLOW_FINISHED = new EventKind("ONBOARDING_FLOW_FINISHED", 8);
        public static final EventKind SUBSCRIPTION_SUCCESSFUL = new EventKind("SUBSCRIPTION_SUCCESSFUL", 9);
        public static final EventKind CANCEL_SUBSCRIPTION_VIEW = new EventKind("CANCEL_SUBSCRIPTION_VIEW", 10);

        private static final /* synthetic */ EventKind[] $values() {
            return new EventKind[]{APPLICATION_FIRST_LAUNCH_V2, APPLICATION_FIRST_LAUNCH_V3, LANGUAGE, NOTIFICATION_ENABLED, USER_LEVEL, ONBOARDING_FINISHED, JOURNEYS_ITEM_FINISHED, PRACTICE_FINISHED, ONBOARDING_FLOW_FINISHED, SUBSCRIPTION_SUCCESSFUL, CANCEL_SUBSCRIPTION_VIEW};
        }

        public static EnumEntries<EventKind> getEntries() {
            return $ENTRIES;
        }

        public static EventKind valueOf(String str) {
            return (EventKind) Enum.valueOf(EventKind.class, str);
        }

        public static EventKind[] values() {
            return (EventKind[]) $VALUES.clone();
        }

        private EventKind(String str, int i) {
        }

        static {
            EventKind[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0001HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$RequestBody;", "", "event", "", "properties", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getEvent", "()Ljava/lang/String;", "getProperties", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class RequestBody {
        private final String event;
        private final Object properties;

        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = requestBody.event;
            }
            if ((i & 2) != 0) {
                obj = requestBody.properties;
            }
            return requestBody.copy(str, obj);
        }

        /* renamed from: component1, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        /* renamed from: component2, reason: from getter */
        public final Object getProperties() {
            return this.properties;
        }

        public final RequestBody copy(String event, Object properties) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(properties, "properties");
            return new RequestBody(event, properties);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return Intrinsics.areEqual(this.event, requestBody.event) && Intrinsics.areEqual(this.properties, requestBody.properties);
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + this.properties.hashCode();
        }

        public String toString() {
            return "RequestBody(event=" + this.event + ", properties=" + this.properties + ")";
        }

        public RequestBody(String event, Object properties) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(properties, "properties");
            this.event = event;
            this.properties = properties;
        }


    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$FirstLaunchV2Properties;", "", "locale", "", "osVersion", "deviceModel", "timezoneOffsetMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getLocale", "()Ljava/lang/String;", "getOsVersion", "getDeviceModel", "getTimezoneOffsetMillis", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class FirstLaunchV2Properties {

        @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
        private final String deviceModel;
        private final String locale;

        @SerializedName("os_version")
        private final String osVersion;

        @SerializedName("timezone_offset_millis")
        private final int timezoneOffsetMillis;

        public static /* synthetic */ FirstLaunchV2Properties copy$default(FirstLaunchV2Properties firstLaunchV2Properties, String str, String str2, String str3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = firstLaunchV2Properties.locale;
            }
            if ((i2 & 2) != 0) {
                str2 = firstLaunchV2Properties.osVersion;
            }
            if ((i2 & 4) != 0) {
                str3 = firstLaunchV2Properties.deviceModel;
            }
            if ((i2 & 8) != 0) {
                i = firstLaunchV2Properties.timezoneOffsetMillis;
            }
            return firstLaunchV2Properties.copy(str, str2, str3, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        /* renamed from: component2, reason: from getter */
        public final String getOsVersion() {
            return this.osVersion;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDeviceModel() {
            return this.deviceModel;
        }

        /* renamed from: component4, reason: from getter */
        public final int getTimezoneOffsetMillis() {
            return this.timezoneOffsetMillis;
        }

        public final FirstLaunchV2Properties copy(String locale, String osVersion, String deviceModel, int timezoneOffsetMillis) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(osVersion, "osVersion");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            return new FirstLaunchV2Properties(locale, osVersion, deviceModel, timezoneOffsetMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirstLaunchV2Properties)) {
                return false;
            }
            FirstLaunchV2Properties firstLaunchV2Properties = (FirstLaunchV2Properties) other;
            return Intrinsics.areEqual(this.locale, firstLaunchV2Properties.locale) && Intrinsics.areEqual(this.osVersion, firstLaunchV2Properties.osVersion) && Intrinsics.areEqual(this.deviceModel, firstLaunchV2Properties.deviceModel) && this.timezoneOffsetMillis == firstLaunchV2Properties.timezoneOffsetMillis;
        }

        public int hashCode() {
            return (((((this.locale.hashCode() * 31) + this.osVersion.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + Integer.hashCode(this.timezoneOffsetMillis);
        }

        public String toString() {
            return "FirstLaunchV2Properties(locale=" + this.locale + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", timezoneOffsetMillis=" + this.timezoneOffsetMillis + ")";
        }

        public FirstLaunchV2Properties(String locale, String osVersion, String deviceModel, int i) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(osVersion, "osVersion");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            this.locale = locale;
            this.osVersion = osVersion;
            this.deviceModel = deviceModel;
            this.timezoneOffsetMillis = i;
        }




    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$FirstLaunchV3Properties;", "", "locale", "", "osVersion", "deviceModel", "timezoneOffsetMillis", "", "totalCores", "screenDiagInch", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIF)V", "getLocale", "()Ljava/lang/String;", "getOsVersion", "getDeviceModel", "getTimezoneOffsetMillis", "()I", "getTotalCores", "getScreenDiagInch", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class FirstLaunchV3Properties {

        @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
        private final String deviceModel;
        private final String locale;

        @SerializedName("os_version")
        private final String osVersion;

        @SerializedName("screen_diag_inch")
        private final float screenDiagInch;

        @SerializedName("timezone_offset_millis")
        private final int timezoneOffsetMillis;

        @SerializedName("total_cores")
        private final int totalCores;

        public static /* synthetic */ FirstLaunchV3Properties copy$default(FirstLaunchV3Properties firstLaunchV3Properties, String str, String str2, String str3, int i, int i2, float f, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = firstLaunchV3Properties.locale;
            }
            if ((i3 & 2) != 0) {
                str2 = firstLaunchV3Properties.osVersion;
            }
            if ((i3 & 4) != 0) {
                str3 = firstLaunchV3Properties.deviceModel;
            }
            if ((i3 & 8) != 0) {
                i = firstLaunchV3Properties.timezoneOffsetMillis;
            }
            if ((i3 & 16) != 0) {
                i2 = firstLaunchV3Properties.totalCores;
            }
            if ((i3 & 32) != 0) {
                f = firstLaunchV3Properties.screenDiagInch;
            }
            int i4 = i2;
            float f2 = f;
            return firstLaunchV3Properties.copy(str, str2, str3, i, i4, f2);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        /* renamed from: component3, reason: from getter */

        /* renamed from: component4, reason: from getter */

        /* renamed from: component5, reason: from getter */
        public final int getTotalCores() {
            return this.totalCores;
        }

        /* renamed from: component6, reason: from getter */
        public final float getScreenDiagInch() {
            return this.screenDiagInch;
        }

        public final FirstLaunchV3Properties copy(String locale, String osVersion, String deviceModel, int timezoneOffsetMillis, int totalCores, float screenDiagInch) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(osVersion, "osVersion");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            return new FirstLaunchV3Properties(locale, osVersion, deviceModel, timezoneOffsetMillis, totalCores, screenDiagInch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirstLaunchV3Properties)) {
                return false;
            }
            FirstLaunchV3Properties firstLaunchV3Properties = (FirstLaunchV3Properties) other;
            return Intrinsics.areEqual(this.locale, firstLaunchV3Properties.locale) && Intrinsics.areEqual(this.osVersion, firstLaunchV3Properties.osVersion) && Intrinsics.areEqual(this.deviceModel, firstLaunchV3Properties.deviceModel) && this.timezoneOffsetMillis == firstLaunchV3Properties.timezoneOffsetMillis && this.totalCores == firstLaunchV3Properties.totalCores && Float.compare(this.screenDiagInch, firstLaunchV3Properties.screenDiagInch) == 0;
        }

        public int hashCode() {
            return (((((((((this.locale.hashCode() * 31) + this.osVersion.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + Integer.hashCode(this.timezoneOffsetMillis)) * 31) + Integer.hashCode(this.totalCores)) * 31) + Float.hashCode(this.screenDiagInch);
        }

        public String toString() {
            return "FirstLaunchV3Properties(locale=" + this.locale + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", timezoneOffsetMillis=" + this.timezoneOffsetMillis + ", totalCores=" + this.totalCores + ", screenDiagInch=" + this.screenDiagInch + ")";
        }

        public FirstLaunchV3Properties(String locale, String osVersion, String deviceModel, int i, int i2, float f) {
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(osVersion, "osVersion");
            Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
            this.locale = locale;
            this.osVersion = osVersion;
            this.deviceModel = deviceModel;
            this.timezoneOffsetMillis = i;
            this.totalCores = i2;
            this.screenDiagInch = f;
        }






    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JH\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$FirstLaunchEventResult;", "", "error", "", "errorMessage", "", "eventVersion", "", "totalCores", "screenDiagInch", "", "<init>", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)V", "getError", "()Z", "getErrorMessage", "()Ljava/lang/String;", "getEventVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalCores", "getScreenDiagInch", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$FirstLaunchEventResult;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FirstLaunchEventResult {
        private final boolean error;
        private final String errorMessage;
        private final Integer eventVersion;
        private final Float screenDiagInch;
        private final Integer totalCores;

        public static /* synthetic */ FirstLaunchEventResult copy$default(FirstLaunchEventResult firstLaunchEventResult, boolean z, String str, Integer num, Integer num2, Float f, int i, Object obj) {
            if ((i & 1) != 0) {
                z = firstLaunchEventResult.error;
            }
            if ((i & 2) != 0) {
                str = firstLaunchEventResult.errorMessage;
            }
            if ((i & 4) != 0) {
                num = firstLaunchEventResult.eventVersion;
            }
            if ((i & 8) != 0) {
                num2 = firstLaunchEventResult.totalCores;
            }
            if ((i & 16) != 0) {
                f = firstLaunchEventResult.screenDiagInch;
            }
            Float f2 = f;
            Integer num3 = num;
            return firstLaunchEventResult.copy(z, str, num3, num2, f2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getError() {
            return this.error;
        }

        /* renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* renamed from: component3, reason: from getter */
        public final Integer getEventVersion() {
            return this.eventVersion;
        }

        /* renamed from: component4, reason: from getter */

        /* renamed from: component5, reason: from getter */

        public final FirstLaunchEventResult copy(boolean error, String errorMessage, Integer eventVersion, Integer totalCores, Float screenDiagInch) {
            return new FirstLaunchEventResult(error, errorMessage, eventVersion, totalCores, screenDiagInch);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirstLaunchEventResult)) {
                return false;
            }
            FirstLaunchEventResult firstLaunchEventResult = (FirstLaunchEventResult) other;
            return this.error == firstLaunchEventResult.error && Intrinsics.areEqual(this.errorMessage, firstLaunchEventResult.errorMessage) && Intrinsics.areEqual(this.eventVersion, firstLaunchEventResult.eventVersion) && Intrinsics.areEqual(this.totalCores, firstLaunchEventResult.totalCores) && Intrinsics.areEqual((Object) this.screenDiagInch, (Object) firstLaunchEventResult.screenDiagInch);
        }

        public int hashCode() {
            int hashCode = Boolean.hashCode(this.error) * 31;
            String str = this.errorMessage;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.eventVersion;
            int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.totalCores;
            int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Float f = this.screenDiagInch;
            return hashCode4 + (f != null ? f.hashCode() : 0);
        }

        public String toString() {
            return "FirstLaunchEventResult(error=" + this.error + ", errorMessage=" + this.errorMessage + ", eventVersion=" + this.eventVersion + ", totalCores=" + this.totalCores + ", screenDiagInch=" + this.screenDiagInch + ")";
        }

        public FirstLaunchEventResult(boolean z, String str, Integer num, Integer num2, Float f) {
            this.error = z;
            this.errorMessage = str;
            this.eventVersion = num;
            this.totalCores = num2;
            this.screenDiagInch = f;
        }

        public /* synthetic */ FirstLaunchEventResult(boolean z, String str, Integer num, Integer num2, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : f);
        }





    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$NotificationEnabledProperties;", "", "notificationEnabled", "", "<init>", "(Z)V", "getNotificationEnabled", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class NotificationEnabledProperties {

        @SerializedName("notification_enabled")
        private final boolean notificationEnabled;

        public static /* synthetic */ NotificationEnabledProperties copy$default(NotificationEnabledProperties notificationEnabledProperties, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = notificationEnabledProperties.notificationEnabled;
            }
            return notificationEnabledProperties.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getNotificationEnabled() {
            return this.notificationEnabled;
        }

        public final NotificationEnabledProperties copy(boolean notificationEnabled) {
            return new NotificationEnabledProperties(notificationEnabled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NotificationEnabledProperties) && this.notificationEnabled == ((NotificationEnabledProperties) other).notificationEnabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.notificationEnabled);
        }

        public String toString() {
            return "NotificationEnabledProperties(notificationEnabled=" + this.notificationEnabled + ")";
        }

        public NotificationEnabledProperties(boolean z) {
            this.notificationEnabled = z;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$UsersLevelProperties;", "", "usersLevel", "", "<init>", "(Ljava/lang/String;)V", "getUsersLevel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class UsersLevelProperties {

        @SerializedName("users_level")
        private final String usersLevel;

        public static /* synthetic */ UsersLevelProperties copy$default(UsersLevelProperties usersLevelProperties, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = usersLevelProperties.usersLevel;
            }
            return usersLevelProperties.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUsersLevel() {
            return this.usersLevel;
        }

        public final UsersLevelProperties copy(String usersLevel) {
            Intrinsics.checkNotNullParameter(usersLevel, "usersLevel");
            return new UsersLevelProperties(usersLevel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UsersLevelProperties) && Intrinsics.areEqual(this.usersLevel, ((UsersLevelProperties) other).usersLevel);
        }

        public int hashCode() {
            return this.usersLevel.hashCode();
        }

        public String toString() {
            return "UsersLevelProperties(usersLevel=" + this.usersLevel + ")";
        }

        public UsersLevelProperties(String usersLevel) {
            Intrinsics.checkNotNullParameter(usersLevel, "usersLevel");
            this.usersLevel = usersLevel;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$JourneysItemFinishedProperties;", "", "itemsType", "", "<init>", "(Ljava/lang/String;)V", "getItemsType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class JourneysItemFinishedProperties {

        @SerializedName("items_type")
        private final String itemsType;

        public static /* synthetic */ JourneysItemFinishedProperties copy$default(JourneysItemFinishedProperties journeysItemFinishedProperties, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = journeysItemFinishedProperties.itemsType;
            }
            return journeysItemFinishedProperties.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getItemsType() {
            return this.itemsType;
        }

        public final JourneysItemFinishedProperties copy(String itemsType) {
            Intrinsics.checkNotNullParameter(itemsType, "itemsType");
            return new JourneysItemFinishedProperties(itemsType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JourneysItemFinishedProperties) && Intrinsics.areEqual(this.itemsType, ((JourneysItemFinishedProperties) other).itemsType);
        }

        public int hashCode() {
            return this.itemsType.hashCode();
        }

        public String toString() {
            return "JourneysItemFinishedProperties(itemsType=" + this.itemsType + ")";
        }

        public JourneysItemFinishedProperties(String itemsType) {
            Intrinsics.checkNotNullParameter(itemsType, "itemsType");
            this.itemsType = itemsType;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$EpisodeFinishedProperties;", "", "kind", "", "quality", "", "<init>", "(Ljava/lang/String;F)V", "getKind", "()Ljava/lang/String;", "getQuality", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class EpisodeFinishedProperties {
        private final String kind;
        private final float quality;

        public static /* synthetic */ EpisodeFinishedProperties copy$default(EpisodeFinishedProperties episodeFinishedProperties, String str, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = episodeFinishedProperties.kind;
            }
            if ((i & 2) != 0) {
                f = episodeFinishedProperties.quality;
            }
            return episodeFinishedProperties.copy(str, f);
        }

        /* renamed from: component1, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* renamed from: component2, reason: from getter */
        public final float getQuality() {
            return this.quality;
        }

        public final EpisodeFinishedProperties copy(String kind, float quality) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new EpisodeFinishedProperties(kind, quality);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EpisodeFinishedProperties)) {
                return false;
            }
            EpisodeFinishedProperties episodeFinishedProperties = (EpisodeFinishedProperties) other;
            return Intrinsics.areEqual(this.kind, episodeFinishedProperties.kind) && Float.compare(this.quality, episodeFinishedProperties.quality) == 0;
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + Float.hashCode(this.quality);
        }

        public String toString() {
            return "EpisodeFinishedProperties(kind=" + this.kind + ", quality=" + this.quality + ")";
        }

        public EpisodeFinishedProperties(String kind, float f) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.quality = f;
        }

        public /* synthetic */ EpisodeFinishedProperties(String str, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "EPISODE" : str, f);
        }


    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$PhraseFinishedProperties;", "", "kind", "", "quality", "", "<init>", "(Ljava/lang/String;F)V", "getKind", "()Ljava/lang/String;", "getQuality", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class PhraseFinishedProperties {
        private final String kind;
        private final float quality;

        public static /* synthetic */ PhraseFinishedProperties copy$default(PhraseFinishedProperties phraseFinishedProperties, String str, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = phraseFinishedProperties.kind;
            }
            if ((i & 2) != 0) {
                f = phraseFinishedProperties.quality;
            }
            return phraseFinishedProperties.copy(str, f);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        public final PhraseFinishedProperties copy(String kind, float quality) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new PhraseFinishedProperties(kind, quality);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhraseFinishedProperties)) {
                return false;
            }
            PhraseFinishedProperties phraseFinishedProperties = (PhraseFinishedProperties) other;
            return Intrinsics.areEqual(this.kind, phraseFinishedProperties.kind) && Float.compare(this.quality, phraseFinishedProperties.quality) == 0;
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + Float.hashCode(this.quality);
        }

        public String toString() {
            return "PhraseFinishedProperties(kind=" + this.kind + ", quality=" + this.quality + ")";
        }

        public PhraseFinishedProperties(String kind, float f) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.quality = f;
        }

        public /* synthetic */ PhraseFinishedProperties(String str, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "PHRASE" : str, f);
        }


    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$ChatFinishedProperties;", "", "kind", "", "quality", "", "<init>", "(Ljava/lang/String;F)V", "getKind", "()Ljava/lang/String;", "getQuality", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class ChatFinishedProperties {
        private final String kind;
        private final float quality;

        public static /* synthetic */ ChatFinishedProperties copy$default(ChatFinishedProperties chatFinishedProperties, String str, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatFinishedProperties.kind;
            }
            if ((i & 2) != 0) {
                f = chatFinishedProperties.quality;
            }
            return chatFinishedProperties.copy(str, f);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        public final ChatFinishedProperties copy(String kind, float quality) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new ChatFinishedProperties(kind, quality);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatFinishedProperties)) {
                return false;
            }
            ChatFinishedProperties chatFinishedProperties = (ChatFinishedProperties) other;
            return Intrinsics.areEqual(this.kind, chatFinishedProperties.kind) && Float.compare(this.quality, chatFinishedProperties.quality) == 0;
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + Float.hashCode(this.quality);
        }

        public String toString() {
            return "ChatFinishedProperties(kind=" + this.kind + ", quality=" + this.quality + ")";
        }

        public ChatFinishedProperties(String kind, float f) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.quality = f;
        }

        public /* synthetic */ ChatFinishedProperties(String str, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "CHAT" : str, f);
        }


    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$TipFinishedProperties;", "", "kind", "", "quality", "", "<init>", "(Ljava/lang/String;Ljava/lang/Float;)V", "getKind", "()Ljava/lang/String;", "getQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Float;)Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$TipFinishedProperties;", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class TipFinishedProperties {
        private final String kind;
        private final Float quality;

        /* JADX WARN: Multi-variable type inference failed */
        public TipFinishedProperties() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ TipFinishedProperties copy$default(TipFinishedProperties tipFinishedProperties, String str, Float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tipFinishedProperties.kind;
            }
            if ((i & 2) != 0) {
                f = tipFinishedProperties.quality;
            }
            return tipFinishedProperties.copy(str, f);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        public final TipFinishedProperties copy(String kind, Float quality) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new TipFinishedProperties(kind, quality);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TipFinishedProperties)) {
                return false;
            }
            TipFinishedProperties tipFinishedProperties = (TipFinishedProperties) other;
            return Intrinsics.areEqual(this.kind, tipFinishedProperties.kind) && Intrinsics.areEqual((Object) this.quality, (Object) tipFinishedProperties.quality);
        }

        public int hashCode() {
            int hashCode = this.kind.hashCode() * 31;
            Float f = this.quality;
            return hashCode + (f == null ? 0 : f.hashCode());
        }

        public String toString() {
            return "TipFinishedProperties(kind=" + this.kind + ", quality=" + this.quality + ")";
        }

        public TipFinishedProperties(String kind, Float f) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.quality = f;
        }

        public /* synthetic */ TipFinishedProperties(String str, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "TIP" : str, (i & 2) != 0 ? null : f);
        }


    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$WatchVideoFinishedProperties;", "", "kind", "", "quality", "", "<init>", "(Ljava/lang/String;Ljava/lang/Float;)V", "getKind", "()Ljava/lang/String;", "getQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Float;)Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$WatchVideoFinishedProperties;", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class WatchVideoFinishedProperties {
        private final String kind;
        private final Float quality;

        /* JADX WARN: Multi-variable type inference failed */
        public WatchVideoFinishedProperties() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ WatchVideoFinishedProperties copy$default(WatchVideoFinishedProperties watchVideoFinishedProperties, String str, Float f, int i, Object obj) {
            if ((i & 1) != 0) {
                str = watchVideoFinishedProperties.kind;
            }
            if ((i & 2) != 0) {
                f = watchVideoFinishedProperties.quality;
            }
            return watchVideoFinishedProperties.copy(str, f);
        }

        /* renamed from: component1, reason: from getter */

        /* renamed from: component2, reason: from getter */

        public final WatchVideoFinishedProperties copy(String kind, Float quality) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new WatchVideoFinishedProperties(kind, quality);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WatchVideoFinishedProperties)) {
                return false;
            }
            WatchVideoFinishedProperties watchVideoFinishedProperties = (WatchVideoFinishedProperties) other;
            return Intrinsics.areEqual(this.kind, watchVideoFinishedProperties.kind) && Intrinsics.areEqual((Object) this.quality, (Object) watchVideoFinishedProperties.quality);
        }

        public int hashCode() {
            int hashCode = this.kind.hashCode() * 31;
            Float f = this.quality;
            return hashCode + (f == null ? 0 : f.hashCode());
        }

        public String toString() {
            return "WatchVideoFinishedProperties(kind=" + this.kind + ", quality=" + this.quality + ")";
        }

        public WatchVideoFinishedProperties(String kind, Float f) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.quality = f;
        }

        public /* synthetic */ WatchVideoFinishedProperties(String str, Float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "WATCH_VIDEO" : str, (i & 2) != 0 ? null : f);
        }


    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$IdChangingResponse;", "", "token", "", "<init>", "(Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class IdChangingResponse {
        private final String token;

        public static /* synthetic */ IdChangingResponse copy$default(IdChangingResponse idChangingResponse, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = idChangingResponse.token;
            }
            return idChangingResponse.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public final IdChangingResponse copy(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new IdChangingResponse(token);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IdChangingResponse) && Intrinsics.areEqual(this.token, ((IdChangingResponse) other).token);
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return "IdChangingResponse(token=" + this.token + ")";
        }

        public IdChangingResponse(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$IdChangingRequest;", "", "token", "", "<init>", "(Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class IdChangingRequest {
        private final String token;

        public static /* synthetic */ IdChangingRequest copy$default(IdChangingRequest idChangingRequest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = idChangingRequest.token;
            }
            return idChangingRequest.copy(str);
        }

        /* renamed from: component1, reason: from getter */

        public final IdChangingRequest copy(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new IdChangingRequest(token);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IdChangingRequest) && Intrinsics.areEqual(this.token, ((IdChangingRequest) other).token);
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return "IdChangingRequest(token=" + this.token + ")";
        }

        public IdChangingRequest(String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$LanguageRequest;", "", "language", "", "<init>", "(Ljava/lang/String;)V", "getLanguage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class LanguageRequest {
        private final String language;

        public static /* synthetic */ LanguageRequest copy$default(LanguageRequest languageRequest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = languageRequest.language;
            }
            return languageRequest.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        public final LanguageRequest copy(String language) {
            Intrinsics.checkNotNullParameter(language, "language");
            return new LanguageRequest(language);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LanguageRequest) && Intrinsics.areEqual(this.language, ((LanguageRequest) other).language);
        }

        public int hashCode() {
            return this.language.hashCode();
        }

        public String toString() {
            return "LanguageRequest(language=" + this.language + ")";
        }

        public LanguageRequest(String language) {
            Intrinsics.checkNotNullParameter(language, "language");
            this.language = language;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$InstanceIdRequest;", "", "instanceId", "", "<init>", "(Ljava/lang/String;)V", "getInstanceId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class InstanceIdRequest {

        @SerializedName("instance_id")
        private final String instanceId;

        public static /* synthetic */ InstanceIdRequest copy$default(InstanceIdRequest instanceIdRequest, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = instanceIdRequest.instanceId;
            }
            return instanceIdRequest.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstanceId() {
            return this.instanceId;
        }

        public final InstanceIdRequest copy(String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            return new InstanceIdRequest(instanceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InstanceIdRequest) && Intrinsics.areEqual(this.instanceId, ((InstanceIdRequest) other).instanceId);
        }

        public int hashCode() {
            return this.instanceId.hashCode();
        }

        public String toString() {
            return "InstanceIdRequest(instanceId=" + this.instanceId + ")";
        }

        public InstanceIdRequest(String instanceId) {
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            this.instanceId = instanceId;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$ExperimentRequest;", "", "eventName", "", "caseKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "getCaseKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class ExperimentRequest {

        @SerializedName("case_key")
        private final String caseKey;

        @SerializedName("event_name")
        private final String eventName;

        public static /* synthetic */ ExperimentRequest copy$default(ExperimentRequest experimentRequest, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = experimentRequest.eventName;
            }
            if ((i & 2) != 0) {
                str2 = experimentRequest.caseKey;
            }
            return experimentRequest.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCaseKey() {
            return this.caseKey;
        }

        public final ExperimentRequest copy(String eventName, String caseKey) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(caseKey, "caseKey");
            return new ExperimentRequest(eventName, caseKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperimentRequest)) {
                return false;
            }
            ExperimentRequest experimentRequest = (ExperimentRequest) other;
            return Intrinsics.areEqual(this.eventName, experimentRequest.eventName) && Intrinsics.areEqual(this.caseKey, experimentRequest.caseKey);
        }

        public int hashCode() {
            return (this.eventName.hashCode() * 31) + this.caseKey.hashCode();
        }

        public String toString() {
            return "ExperimentRequest(eventName=" + this.eventName + ", caseKey=" + this.caseKey + ")";
        }

        public ExperimentRequest(String eventName, String caseKey) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(caseKey, "caseKey");
            this.eventName = eventName;
            this.caseKey = caseKey;
        }


    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$OnboardingFlowFinishedProperties;", "", "onboardingFlowTime", "", "topicsCount", "", "strugglesCount", "strugglesVideosCount", "name", "", "how", "", "why", "<init>", "(JIIILjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getOnboardingFlowTime", "()J", "getTopicsCount", "()I", "getStrugglesCount", "getStrugglesVideosCount", "getName", "()Ljava/lang/String;", "getHow", "()Ljava/util/List;", "getWhy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class OnboardingFlowFinishedProperties {
        private final List<Integer> how;
        private final String name;

        @SerializedName("onboarding_flow_time")
        private final long onboardingFlowTime;

        @SerializedName("struggles_count")
        private final int strugglesCount;

        @SerializedName("struggles_videos_count")
        private final int strugglesVideosCount;

        @SerializedName("topics_count")
        private final int topicsCount;
        private final List<Integer> why;

        public static /* synthetic */ OnboardingFlowFinishedProperties copy$default(OnboardingFlowFinishedProperties onboardingFlowFinishedProperties, long j, int i, int i2, int i3, String str, List list, List list2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                j = onboardingFlowFinishedProperties.onboardingFlowTime;
            }
            long j2 = j;
            if ((i4 & 2) != 0) {
                i = onboardingFlowFinishedProperties.topicsCount;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = onboardingFlowFinishedProperties.strugglesCount;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                i3 = onboardingFlowFinishedProperties.strugglesVideosCount;
            }
            int i7 = i3;
            if ((i4 & 16) != 0) {
                str = onboardingFlowFinishedProperties.name;
            }
            return onboardingFlowFinishedProperties.copy(j2, i5, i6, i7, str, (i4 & 32) != 0 ? onboardingFlowFinishedProperties.how : list, (i4 & 64) != 0 ? onboardingFlowFinishedProperties.why : list2);
        }

        /* renamed from: component1, reason: from getter */
        public final long getOnboardingFlowTime() {
            return this.onboardingFlowTime;
        }

        /* renamed from: component2, reason: from getter */
        public final int getTopicsCount() {
            return this.topicsCount;
        }

        /* renamed from: component3, reason: from getter */
        public final int getStrugglesCount() {
            return this.strugglesCount;
        }

        /* renamed from: component4, reason: from getter */
        public final int getStrugglesVideosCount() {
            return this.strugglesVideosCount;
        }

        /* renamed from: component5, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final List<Integer> component6() {
            return this.how;
        }

        public final List<Integer> component7() {
            return this.why;
        }

        public final OnboardingFlowFinishedProperties copy(long onboardingFlowTime, int topicsCount, int strugglesCount, int strugglesVideosCount, String name, List<Integer> how, List<Integer> why) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(how, "how");
            Intrinsics.checkNotNullParameter(why, "why");
            return new OnboardingFlowFinishedProperties(onboardingFlowTime, topicsCount, strugglesCount, strugglesVideosCount, name, how, why);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnboardingFlowFinishedProperties)) {
                return false;
            }
            OnboardingFlowFinishedProperties onboardingFlowFinishedProperties = (OnboardingFlowFinishedProperties) other;
            return this.onboardingFlowTime == onboardingFlowFinishedProperties.onboardingFlowTime && this.topicsCount == onboardingFlowFinishedProperties.topicsCount && this.strugglesCount == onboardingFlowFinishedProperties.strugglesCount && this.strugglesVideosCount == onboardingFlowFinishedProperties.strugglesVideosCount && Intrinsics.areEqual(this.name, onboardingFlowFinishedProperties.name) && Intrinsics.areEqual(this.how, onboardingFlowFinishedProperties.how) && Intrinsics.areEqual(this.why, onboardingFlowFinishedProperties.why);
        }

        public int hashCode() {
            return (((((((((((Long.hashCode(this.onboardingFlowTime) * 31) + Integer.hashCode(this.topicsCount)) * 31) + Integer.hashCode(this.strugglesCount)) * 31) + Integer.hashCode(this.strugglesVideosCount)) * 31) + this.name.hashCode()) * 31) + this.how.hashCode()) * 31) + this.why.hashCode();
        }

        public String toString() {
            return "OnboardingFlowFinishedProperties(onboardingFlowTime=" + this.onboardingFlowTime + ", topicsCount=" + this.topicsCount + ", strugglesCount=" + this.strugglesCount + ", strugglesVideosCount=" + this.strugglesVideosCount + ", name=" + this.name + ", how=" + this.how + ", why=" + this.why + ")";
        }

        public OnboardingFlowFinishedProperties(long j, int i, int i2, int i3, String name, List<Integer> how, List<Integer> why) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(how, "how");
            Intrinsics.checkNotNullParameter(why, "why");
            this.onboardingFlowTime = j;
            this.topicsCount = i;
            this.strugglesCount = i2;
            this.strugglesVideosCount = i3;
            this.name = name;
            this.how = how;
            this.why = why;
        }






        public final List<Integer> getHow() {
            return this.how;
        }

        public final List<Integer> getWhy() {
            return this.why;
        }
    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$SubscriptionSuccessfulProperties;", "", "paywallTime", "", "paywallActivitiesCount", "", "paywallSource", "", "<init>", "(JILjava/lang/String;)V", "getPaywallTime", "()J", "getPaywallActivitiesCount", "()I", "getPaywallSource", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class SubscriptionSuccessfulProperties {

        @SerializedName("paywall_activities_count")
        private final int paywallActivitiesCount;

        @SerializedName("paywall_source")
        private final String paywallSource;

        @SerializedName("paywall_time")
        private final long paywallTime;

        public static /* synthetic */ SubscriptionSuccessfulProperties copy$default(SubscriptionSuccessfulProperties subscriptionSuccessfulProperties, long j, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = subscriptionSuccessfulProperties.paywallTime;
            }
            if ((i2 & 2) != 0) {
                i = subscriptionSuccessfulProperties.paywallActivitiesCount;
            }
            if ((i2 & 4) != 0) {
                str = subscriptionSuccessfulProperties.paywallSource;
            }
            return subscriptionSuccessfulProperties.copy(j, i, str);
        }

        /* renamed from: component1, reason: from getter */
        public final long getPaywallTime() {
            return this.paywallTime;
        }

        /* renamed from: component2, reason: from getter */
        public final int getPaywallActivitiesCount() {
            return this.paywallActivitiesCount;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPaywallSource() {
            return this.paywallSource;
        }

        public final SubscriptionSuccessfulProperties copy(long paywallTime, int paywallActivitiesCount, String paywallSource) {
            Intrinsics.checkNotNullParameter(paywallSource, "paywallSource");
            return new SubscriptionSuccessfulProperties(paywallTime, paywallActivitiesCount, paywallSource);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubscriptionSuccessfulProperties)) {
                return false;
            }
            SubscriptionSuccessfulProperties subscriptionSuccessfulProperties = (SubscriptionSuccessfulProperties) other;
            return this.paywallTime == subscriptionSuccessfulProperties.paywallTime && this.paywallActivitiesCount == subscriptionSuccessfulProperties.paywallActivitiesCount && Intrinsics.areEqual(this.paywallSource, subscriptionSuccessfulProperties.paywallSource);
        }

        public int hashCode() {
            return (((Long.hashCode(this.paywallTime) * 31) + Integer.hashCode(this.paywallActivitiesCount)) * 31) + this.paywallSource.hashCode();
        }

        public String toString() {
            return "SubscriptionSuccessfulProperties(paywallTime=" + this.paywallTime + ", paywallActivitiesCount=" + this.paywallActivitiesCount + ", paywallSource=" + this.paywallSource + ")";
        }

        public SubscriptionSuccessfulProperties(long j, int i, String paywallSource) {
            Intrinsics.checkNotNullParameter(paywallSource, "paywallSource");
            this.paywallTime = j;
            this.paywallActivitiesCount = i;
            this.paywallSource = paywallSource;
        }



    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$CancelSubscriptionViewProperties;", "", "step", "", "<init>", "(I)V", "getStep", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class CancelSubscriptionViewProperties {
        private final int step;

        public static /* synthetic */ CancelSubscriptionViewProperties copy$default(CancelSubscriptionViewProperties cancelSubscriptionViewProperties, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = cancelSubscriptionViewProperties.step;
            }
            return cancelSubscriptionViewProperties.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        public final CancelSubscriptionViewProperties copy(int step) {
            return new CancelSubscriptionViewProperties(step);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CancelSubscriptionViewProperties) && this.step == ((CancelSubscriptionViewProperties) other).step;
        }

        public int hashCode() {
            return Integer.hashCode(this.step);
        }

        public String toString() {
            return "CancelSubscriptionViewProperties(step=" + this.step + ")";
        }

        public CancelSubscriptionViewProperties(int i) {
            this.step = i;
        }

    }

    /* compiled from: InternalAnalytics.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$Companion;", "", "<init>", "()V", "isDebugMode", "", "osVersion", "", "kotlin.jvm.PlatformType", "deviceModel", "locale", "userCreationDateMillis", "", "getUserCreationDateMillis", "()Ljava/lang/Long;", "MAX_TIME_FROM_CREATION_DATE_MILLIS", "httpClient", "Lokhttp3/OkHttpClient;", "getHttpClient", "()Lokhttp3/OkHttpClient;", "httpClient$delegate", "Lkotlin/Lazy;", "retrofit", "Lretrofit2/Retrofit;", "getRetrofit", "()Lretrofit2/Retrofit;", "retrofit$delegate", "service", "Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$Service;", "getService", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal/InternalAnalytics$Service;", "service$delegate", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Long getUserCreationDateMillis() {
            FirebaseUserMetadata metadata;
            FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
            if (currentUser == null || (metadata = currentUser.getMetadata()) == null) {
                return null;
            }
            return Long.valueOf(metadata.getCreationTimestamp());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final OkHttpClient getHttpClient() {
            return (OkHttpClient) InternalAnalytics.httpClient$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Retrofit getRetrofit() {
            Object value = InternalAnalytics.retrofit$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Retrofit) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Service getService() {
            Object value = InternalAnalytics.service$delegate.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (Service) value;
        }
    }

    static {
        String str;
        try {
            String languageTag = Resources.getSystem().getConfiguration().getLocales().get(0).toLanguageTag();
            Intrinsics.checkNotNullExpressionValue(languageTag, "toLanguageTag(...)");
            str = StringsKt.replace$default(languageTag, "-", "_", false, 4, (Object) null);
        } catch (Exception unused) {
            str = "";
        }
        locale = str;
        httpClient$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                OkHttpClient httpClient_delegate$lambda$0;
                httpClient_delegate$lambda$0 = InternalAnalytics.httpClient_delegate$lambda$0();
                return httpClient_delegate$lambda$0;
            }
        });
        retrofit$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Retrofit retrofit_delegate$lambda$0;
                retrofit_delegate$lambda$0 = InternalAnalytics.retrofit_delegate$lambda$0();
                return retrofit_delegate$lambda$0;
            }
        });
        service$delegate = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InternalAnalytics.Service service_delegate$lambda$0;
                service_delegate$lambda$0 = InternalAnalytics.service_delegate$lambda$0();
                return service_delegate$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient httpClient_delegate$lambda$0() {
        return new OkHttpClient.Builder().connectTimeout(2L, TimeUnit.MINUTES).readTimeout(2L, TimeUnit.MINUTES).writeTimeout(2L, TimeUnit.MINUTES).addInterceptor(new TokenInterceptor()).authenticator(new TokenAuthenticator()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Retrofit retrofit_delegate$lambda$0() {
        return new Retrofit.Builder().baseUrl("https://quickgrowthcapital.com:82").client(INSTANCE.getHttpClient()).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().serializeNulls().create())).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Service service_delegate$lambda$0() {
        return (Service) INSTANCE.getRetrofit().create(Service.class);
    }
}
