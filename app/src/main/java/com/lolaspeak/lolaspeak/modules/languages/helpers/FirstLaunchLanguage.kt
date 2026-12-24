package com.lolaspeak.lolaspeak.modules.languages.helpers

import android.app.Activity
import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import java.lang.ref.WeakReference
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * The learning language is fixed to English and the native language to Korean ([UserLanguageHelper]): there is
 * no language selection screen. At the end of the intro the English language is stored and the app opens Main,
 * which goes on with the first-launch questionnaire (MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA).
 */
object FirstLaunchLanguage {

    /** English in the server's language list (GET /api/v1/languages), and in the offline DB. */
    private const val ENGLISH_ID = 97
    private const val ENGLISH_NAME = "English"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    /** Stores English as the learning language, opens Main, then closes [activity]. */
    fun applyAndOpenMain(activity: Activity) {
        val application = activity.application as Application
        val localStorage = application.localStorage
        val internalAnalytics = InternalAnalytics(WeakReference(activity))
        scope.launch {
            application.mixpanelAnalytics.FIRST_LAUNCH_LANGUAGE_SELECTED(UserLanguageHelper.ENG_LANG_CODE)
            internalAnalytics.eventLanguage(UserLanguageHelper.ENG_LANG_CODE)
            localStorage.currentLanguage = UserLanguageHelper.ENG_LANG_CODE
            localStorage.currentLanguageName = ENGLISH_NAME
            try {
                NetworkApi.INSTANCE.service.saveLanguage(
                    LanguageRequest(language = ENGLISH_ID, setOnboardingFinished = false)
                )
            } catch (_: Exception) {
            }
            withContext(Dispatchers.Main) {
                openMain(activity)
            }
        }
    }

    private fun openMain(activity: Activity) {
        try {
            val launchIntent = activity.packageManager.getLaunchIntentForPackage(activity.packageName)
            if (launchIntent != null) {
                launchIntent.putExtra(MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA, true)
                activity.startActivity(launchIntent)
            }
        } catch (_: Exception) {
        }
        activity.finish()
    }
}
