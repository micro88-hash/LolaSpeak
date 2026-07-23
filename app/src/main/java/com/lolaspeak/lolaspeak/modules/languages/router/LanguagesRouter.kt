package com.lolaspeak.lolaspeak.modules.languages.router

import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import java.lang.ref.WeakReference

class LanguagesRouter(
    private val activity: WeakReference<LanguagesActivity>
) : LanguagesRouterInput {

    override fun openMainActivity(isFirstStart: Boolean) {
        val languagesActivity = activity.get() ?: return
        if (!isFirstStart) {
            languagesActivity.finishAffinity()
        }
        try {
            val packageManager = languagesActivity.packageManager
            val launchIntent = packageManager?.getLaunchIntentForPackage(languagesActivity.packageName)
            if (launchIntent != null) {
                launchIntent.putExtra(MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA, isFirstStart)
                languagesActivity.startActivity(launchIntent)
            }
        } catch (_: Exception) {
        }
    }

    override fun close() {
        activity.get()?.finish()
    }
}
