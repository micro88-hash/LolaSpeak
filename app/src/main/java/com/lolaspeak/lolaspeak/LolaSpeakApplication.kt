package com.lolaspeak.lolaspeak

import android.util.Log
import android.app.Activity
import android.os.Bundle
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.activitytime.ActivityTimeResponseData
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationContentHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LolaSpeakApplication : Application() {

    private var currentActivity: Activity? = null

    private val sessionLifecycleCallbacks = object : ActivityLifecycleCallbacks {
        private var activityReferences = 0
        private var isActivityChangingConfigurations = false

        override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}

        override fun onActivityDestroyed(activity: Activity) {}

        override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}

        override fun onActivityStarted(activity: Activity) {
            activityReferences++
            if (activityReferences == 1 && !isActivityChangingConfigurations) {
                localStorage.userSessionStartTime = System.currentTimeMillis() / 1000
                saveActivityTimeToDatabase()
            }
        }

        override fun onActivityResumed(activity: Activity) {
            ScheduledNotificationContentHelper.updateLastActivity(localStorage)
            currentActivity = activity
        }

        override fun onActivityPaused(activity: Activity) {
            currentActivity = null
        }

        override fun onActivityStopped(activity: Activity) {
            isActivityChangingConfigurations = activity.isChangingConfigurations
            activityReferences--
            if (activityReferences == 0 && !isActivityChangingConfigurations) {
                val sessionStart = localStorage.userSessionStartTime
                localStorage.userSessionDuration =
                    (System.currentTimeMillis() / 1000 - sessionStart).toInt()
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        localStorage.lastLaunchTimeMillis = System.currentTimeMillis()
        registerActivityLifecycleCallbacks(sessionLifecycleCallbacks)
    }

    private fun saveActivityTimeToDatabase() {
        launch(Dispatchers.IO) {
            val timeToAdd = localStorage.userSessionDuration
            if (timeToAdd == 0) return@launch
            localStorage.userSessionDuration = 0
            try {
                NetworkApi.INSTANCE.service.increaseActivityTime(ActivityTimeResponseData(timeToAdd))
            } catch (e: Exception) {
                // No network / server error: keep the time so it is sent next time instead of crashing.
                localStorage.userSessionDuration += timeToAdd
                Log.w("LolaSpeakApplication", "activity_time not sent: ${e.message}")
            }
        }
    }

}
