package com.lolaspeak.lolaspeak

import android.app.Activity
import android.os.Bundle
import com.appsflyer.AppsFlyerLib
import com.google.firebase.Firebase
import com.google.firebase.analytics.AnalyticsKt
import com.google.firebase.analytics.ConsentBuilder
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import com.revenuecat.purchases.LogLevel
import com.revenuecat.purchases.Purchases
import com.revenuecat.purchases.PurchasesConfiguration
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.Dispatchers
class LolaSpeakApplication {
    private var xi: ,
    private val REVENUE_CAT_API_KEY: String
    private val activityLifecycleCallbacks: ActivityLifecycleCallbacks
    private var isActivityChangingConfigurations: Boolean
    fun onActivityCreated(activity: Activity, bundle: Bundle): Unit {
    }
    fun onActivityDestroyed(activity: Activity): Unit {
    }
    fun onActivitySaveInstanceState(activity: Activity, bundle: Bundle): Unit {
    }
    fun onActivityStarted(activity: Activity): Unit {
        val i: Int = activityReferences + 1
        activityReferences = i
        if (i != 1 || isActivityChangingConfigurations) {
        return
        LolaSpeakApplication.getLocalStorage().setUserSessionStartTime(System.currentTimeMillis() / 1000)
        LolaSpeakApplication.saveActivityTimeToDatabase()
    }
    fun onActivityResumed(activity: Activity): Unit {
        ScheduledNotificationContentHelper.INSTANCE.updateLastActivity(LolaSpeakApplication.getLocalStorage())
        LolaSpeakApplication.currentActivity = activity
    }
    fun onActivityPaused(activity: Activity): Unit {
        LolaSpeakApplication.currentActivity = null
    }
    fun onActivityStopped(activity: Activity): Unit {
        val isChangingConfigurations: Boolean = activity.isChangingConfigurations()
        isActivityChangingConfigurations = isChangingConfigurations
        val i: Int = activityReferences - 1
        activityReferences = i
        if (i != 0 || isChangingConfigurations) {
        return
        LolaSpeakApplication.getLocalStorage().setUserSessionDuration((int) ((System.currentTimeMillis() / 1000) - LolaSpeakApplication.getLocalStorage().getUserSessionStartTime()))
    }
    private var currentActivity: Activity
    fun onCreate(): Unit {
        super.onCreate()
        getLocalStorage().setLastLaunchTimeMillis(System.currentTimeMillis())
        registerActivityLifecycleCallbacks(activityLifecycleCallbacks)
        val lolaSpeakApplication: LolaSpeakApplication = this
        AppsFlyerLib.getInstance().init(AF_DEV_KEY, null, lolaSpeakApplication)
        AppsFlyerLib.getInstance().start(lolaSpeakApplication)
        val appsFlyerUID: String = AppsFlyerLib.getInstance().getAppsFlyerUID(lolaSpeakApplication)
        Purchases.INSTANCE.setLogLevel(LogLevel.ERROR)
        Purchases.INSTANCE.configure(PurchasesConfiguration.Builder(lolaSpeakApplication, REVENUE_CAT_API_KEY).build())
        Purchases.INSTANCE.getSharedInstance().collectDeviceIdentifiers()
        Purchases.INSTANCE.getSharedInstance().setAppsflyerID(appsFlyerUID)
        val analytics: FirebaseAnalytics = AnalyticsKt.getAnalytics(Firebase.INSTANCE)
        val consentBuilder: ConsentBuilder = ConsentBuilder()
        consentBuilder.setAnalyticsStorage(FirebaseAnalytics.ConsentStatus.GRANTED)
        consentBuilder.setAdStorage(FirebaseAnalytics.ConsentStatus.GRANTED)
        consentBuilder.setAdUserData(FirebaseAnalytics.ConsentStatus.GRANTED)
        consentBuilder.setAdPersonalization(FirebaseAnalytics.ConsentStatus.GRANTED)
        analytics.setConsent(consentBuilder.asMap())
    }
    fun saveActivityTimeToDatabase(): Unit {
        launch(this, Dispatchers.getIO(), null, LolaSpeakApplication$saveActivityTimeToDatabase$1(this, null), 2, null)
    }
}
