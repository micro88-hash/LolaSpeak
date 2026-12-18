package com.lolaspeak.lolaspeak

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.danikula.videocache.HttpProxyCacheServer
import com.facebook.login.widget.ToolTipPopup
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.messaging.FirebaseMessaging
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.notifications.FcmTokenData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalytics
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorage
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

open class Application : android.app.Application(), CoroutineScope by MainScope() {

    private var currentActivity: Activity? = null

    val proxy: HttpProxyCacheServer by lazy {
        HttpProxyCacheServer(applicationContext)
    }

    val localStorage: LocalStorageInput by lazy {
        LocalStorage.createInstance(applicationContext)
    }

    val backendDatabase: BackendDatabase by lazy {
        BackendDatabase.getInstance(applicationContext)
    }

    val mixpanelAnalytics: MixpanelAnalyticsInput by lazy {
        MixpanelAnalytics.INSTANCE.createInstance(applicationContext)
    }

    private val activityLifecycleCallbacks = object : ActivityLifecycleCallbacks {
        override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}

        override fun onActivityDestroyed(activity: Activity) {
            Log.e("APP", "onActivityDestroyed: ${activity.javaClass.simpleName}" )
        }

        override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}

        override fun onActivityStarted(activity: Activity) {}

        override fun onActivityStopped(activity: Activity) {}

        override fun onActivityResumed(activity: Activity) {
            currentActivity = activity
            Log.e("APP", "onActivityResumed: ${activity.javaClass.simpleName}" )
        }

        override fun onActivityPaused(activity: Activity) {
            currentActivity = null
            Log.e("APP", "onActivityPaused: ${activity.javaClass.simpleName}" )
        }
    }

    override fun onCreate() {
        super.onCreate()
        FirebaseAuth.getInstance().addAuthStateListener { auth ->
            val user = auth.currentUser
            Log.e("APP", "Auth User = $user")
        }
        FirebaseAuth.getInstance().currentUser?.let { firebaseUser ->
            Log.e("APP", "Firebase User ID: ${firebaseUser.uid}, Email: ${firebaseUser.email}")
            //Sentry.setUser(User().apply { id = firebaseUser.uid })
        }
        registerActivityLifecycleCallbacks(activityLifecycleCallbacks)
        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            if (throwable is RuntimeException && throwable.message == "error reading audio buffer") {
                return@setDefaultUncaughtExceptionHandler
            }
            defaultHandler?.uncaughtException(thread, throwable)
        }
        NetworkApi.INSTANCE.init(this)
        com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech.install(this)
        // JSON documents (Lottie animations, onboarding data) live in the DB (asset_json): load them early
        launch(Dispatchers.IO) { com.lolaspeak.lolaspeak.services.jsonassets.JsonAssets.preload(this@Application) }
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) {
            // load the offline ASR / TTS models in the background, so the first use is not delayed
            launch(Dispatchers.IO) {
                kotlinx.coroutines.delay(5_000)
                com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech.warmUp(this@Application)
                com.lolaspeak.lolaspeak.services.tutor.OfflineTutor.warmUp(this@Application)
            }
        }
        NetworkApi.INSTANCE.onConnectionError = ::onConnectionError
        //initializeFCM()
    }

    private fun initializeFCM() {
        launch(Dispatchers.IO) {
            try {
                val token = FirebaseMessaging.getInstance().token.await()
                NetworkApi.INSTANCE.service.registerFcmToken(FcmTokenData(token))
            } catch (_: Exception) {
            }
        }
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        // free the offline speech + tutor models (a few hundred MB native memory) when the system needs memory
        // not on TRIM_MEMORY_UI_HIDDEN: going to the background briefly must not drop the models
        if (level == android.content.ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL ||
            level >= android.content.ComponentCallbacks2.TRIM_MEMORY_BACKGROUND
        ) {
            launch(Dispatchers.IO) {
                com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech.release()
                com.lolaspeak.lolaspeak.services.tutor.OfflineTutor.release()
            }
        }
    }

    private fun onConnectionError() {
        Handler(Looper.getMainLooper()).post {
            val activity = currentActivity ?: return@post
            if (activity.isFinishing || activity.isDestroyed) return@post

            InnerNotificationBanner.Builder(activity)
                .type(InnerNotificationBanner.NotificationType.ERROR)
                .duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
                .title(activity.getString(R.string.connection_lost_title))
                .message(activity.getString(R.string.connection_lost_message))
                .show()
        }
    }
}
