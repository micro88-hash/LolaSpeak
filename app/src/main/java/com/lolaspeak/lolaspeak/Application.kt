package com.lolaspeak.lolaspeak;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.danikula.videocache.HttpProxyCacheServer;
import com.facebook.login.widget.ToolTipPopup;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import io.sentry.Sentry;
import io.sentry.protocol.User;
import java.lang.Thread;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: Application.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u001eX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/Application;", "Landroid/app/Application;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "proxy", "Lcom/danikula/videocache/HttpProxyCacheServer;", "getProxy", "()Lcom/danikula/videocache/HttpProxyCacheServer;", "proxy$delegate", "Lkotlin/Lazy;", "localStorage", "Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "getLocalStorage", "()Lcom/lolaspeak/lolaspeak/services/localstorage/LocalStorageInput;", "localStorage$delegate", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "getMixpanelAnalytics", "()Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "mixpanelAnalytics$delegate", "onCreate", "", "initializeFCM", "onConnectionError", "currentActivity", "Landroid/app/Activity;", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public class Application extends android.app.Application implements CoroutineScope {
    private Activity currentActivity;
    private final /* synthetic */ CoroutineScope $$delegate_0 = CoroutineScopeKt.MainScope();

    /* renamed from: proxy$delegate, reason: from kotlin metadata */
    private final Lazy proxy = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.Application$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            HttpProxyCacheServer proxy_delegate$lambda$0;
            proxy_delegate$lambda$0 = Application.proxy_delegate$lambda$0(Application.this);
            return proxy_delegate$lambda$0;
        }
    });

    /* renamed from: localStorage$delegate, reason: from kotlin metadata */
    private final Lazy localStorage = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.Application$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            LocalStorageInput localStorage_delegate$lambda$0;
            localStorage_delegate$lambda$0 = Application.localStorage_delegate$lambda$0(Application.this);
            return localStorage_delegate$lambda$0;
        }
    });

    /* renamed from: mixpanelAnalytics$delegate, reason: from kotlin metadata */
    private final Lazy mixpanelAnalytics = LazyKt.lazy(new Function0() { // from class: com.lolaspeak.lolaspeak.Application$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            MixpanelAnalyticsInput mixpanelAnalytics_delegate$lambda$0;
            mixpanelAnalytics_delegate$lambda$0 = Application.mixpanelAnalytics_delegate$lambda$0(Application.this);
            return mixpanelAnalytics_delegate$lambda$0;
        }
    });
    private final android.app.Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new android.app.Application.ActivityLifecycleCallbacks() { // from class: com.lolaspeak.lolaspeak.Application$activityLifecycleCallbacks$1
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Application.this.currentActivity = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Application.this.currentActivity = null;
        }
    };

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HttpProxyCacheServer proxy_delegate$lambda$0(Application application) {
        return new HttpProxyCacheServer(application.getApplicationContext());
    }

    public final HttpProxyCacheServer getProxy() {
        return (HttpProxyCacheServer) this.proxy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalStorageInput localStorage_delegate$lambda$0(Application application) {
        return LocalStorage.createInstance(application.getApplicationContext());
    }

    public final LocalStorageInput getLocalStorage() {
        return (LocalStorageInput) this.localStorage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MixpanelAnalyticsInput mixpanelAnalytics_delegate$lambda$0(Application application) {
        MixpanelAnalytics.Companion companion = MixpanelAnalytics.INSTANCE;
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.createInstance(applicationContext);
    }

    public final MixpanelAnalyticsInput getMixpanelAnalytics() {
        return (MixpanelAnalyticsInput) this.mixpanelAnalytics.getValue();
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser != null) {
            User user = new User();
            user.setId(currentUser.getUid());
            Sentry.setUser(user);
        }
        registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.lolaspeak.lolaspeak.Application$$ExternalSyntheticLambda3
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                Application.onCreate$lambda$0(defaultUncaughtExceptionHandler, thread, th);
            }
        });
        NetworkApi.INSTANCE.setOnConnectionError(new Application$onCreate$2(this));
        initializeFCM();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        if (((th instanceof RuntimeException) && Intrinsics.areEqual(((RuntimeException) th).getMessage(), "error reading audio buffer")) || uncaughtExceptionHandler == null) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    private final void initializeFCM() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new Application$initializeFCM$1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConnectionError() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lolaspeak.lolaspeak.Application$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Application.onConnectionError$lambda$0(Application.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onConnectionError$lambda$0(Application application) {
        Activity activity = application.currentActivity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            Activity activity2 = application.currentActivity;
            Intrinsics.checkNotNull(activity2);
            if (activity2.isDestroyed()) {
                return;
            }
            Activity activity3 = application.currentActivity;
            Intrinsics.checkNotNull(activity3);
            String string = activity3.getResources().getString(R.string.connection_lost_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Activity activity4 = application.currentActivity;
            Intrinsics.checkNotNull(activity4);
            String string2 = activity4.getResources().getString(R.string.connection_lost_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Activity activity5 = application.currentActivity;
            Intrinsics.checkNotNull(activity5);
            new InnerNotificationBanner.Builder(activity5, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.ERROR).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME).title(string).message(string2).show();
        }
    }
}
