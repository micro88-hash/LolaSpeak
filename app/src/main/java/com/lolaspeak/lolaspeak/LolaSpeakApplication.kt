package com.lolaspeak.lolaspeak;

import android.app.Activity;
import android.os.Bundle;
import com.appsflyer.AppsFlyerLib;
import com.google.firebase.Firebase;
import com.google.firebase.analytics.AnalyticsKt;
import com.google.firebase.analytics.ConsentBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper;
import com.revenuecat.purchases.LogLevel;
import com.revenuecat.purchases.Purchases;
import com.revenuecat.purchases.PurchasesConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: LolaSpeakApplication.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/LolaSpeakApplication;", "Lcom/lolaspeak/lolaspeak/Application;", "<init>", "()V", "onCreate", "", "saveActivityTimeToDatabase", "currentActivity", "Landroid/app/Activity;", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LolaSpeakApplication extends com.lolaspeak.lolaspeak.Application {
    private static final String AF_DEV_KEY = "NfrFNLrVboNMdHbMnnbH75";
    private static final String REVENUE_CAT_API_KEY = "goog_cNIZXaQnAMutZeRRTKpmqBpQFtm";
    private final android.app.Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new android.app.Application.ActivityLifecycleCallbacks() { // from class: com.lolaspeak.lolaspeak.LolaSpeakApplication$activityLifecycleCallbacks$1
        private int activityReferences;
        private boolean isActivityChangingConfigurations;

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
            int i = this.activityReferences + 1;
            this.activityReferences = i;
            if (i != 1 || this.isActivityChangingConfigurations) {
                return;
            }
            LolaSpeakApplication.this.getLocalStorage().setUserSessionStartTime(System.currentTimeMillis() / 1000);
            LolaSpeakApplication.this.saveActivityTimeToDatabase();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ScheduledNotificationContentHelper.INSTANCE.updateLastActivity(LolaSpeakApplication.this.getLocalStorage());
            LolaSpeakApplication.this.currentActivity = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            LolaSpeakApplication.this.currentActivity = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            boolean isChangingConfigurations = activity.isChangingConfigurations();
            this.isActivityChangingConfigurations = isChangingConfigurations;
            int i = this.activityReferences - 1;
            this.activityReferences = i;
            if (i != 0 || isChangingConfigurations) {
                return;
            }
            LolaSpeakApplication.this.getLocalStorage().setUserSessionDuration((int) ((System.currentTimeMillis() / 1000) - LolaSpeakApplication.this.getLocalStorage().getUserSessionStartTime()));
        }
    };
    private Activity currentActivity;

    @Override // com.lolaspeak.lolaspeak.Application, android.app.Application
    public void onCreate() {
        super.onCreate();
        getLocalStorage().setLastLaunchTimeMillis(System.currentTimeMillis());
        registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        LolaSpeakApplication lolaSpeakApplication = this;
        AppsFlyerLib.getInstance().init(AF_DEV_KEY, null, lolaSpeakApplication);
        AppsFlyerLib.getInstance().start(lolaSpeakApplication);
        String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(lolaSpeakApplication);
        Purchases.INSTANCE.setLogLevel(LogLevel.ERROR);
        Purchases.INSTANCE.configure(new PurchasesConfiguration.Builder(lolaSpeakApplication, REVENUE_CAT_API_KEY).build());
        Purchases.INSTANCE.getSharedInstance().collectDeviceIdentifiers();
        Purchases.INSTANCE.getSharedInstance().setAppsflyerID(appsFlyerUID);
        FirebaseAnalytics analytics = AnalyticsKt.getAnalytics(Firebase.INSTANCE);
        ConsentBuilder consentBuilder = new ConsentBuilder();
        consentBuilder.setAnalyticsStorage(FirebaseAnalytics.ConsentStatus.GRANTED);
        consentBuilder.setAdStorage(FirebaseAnalytics.ConsentStatus.GRANTED);
        consentBuilder.setAdUserData(FirebaseAnalytics.ConsentStatus.GRANTED);
        consentBuilder.setAdPersonalization(FirebaseAnalytics.ConsentStatus.GRANTED);
        analytics.setConsent(consentBuilder.asMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveActivityTimeToDatabase() {
        BuildersKt.launch(this, Dispatchers.getIO(), null, new LolaSpeakApplication$saveActivityTimeToDatabase$1(this, null), 2, null);
    }
}
