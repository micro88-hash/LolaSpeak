package com.lolaspeak.lolaspeak.modules.changelanguage.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.lang.ref.WeakReference
class ChangeLanguageRouter : ChangeLanguageRouterInput {
    private var xi: ,
    fun ChangeLanguageRouter(activity: WeakReference<ChangeLanguageActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val changeLanguageActivity: ChangeLanguageActivity = activity.get()
        if (changeLanguageActivity != null) {
        changeLanguageActivity.finish()
    }
    fun openLanguagesScreen(screenType: LanguagesScreenType): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, screenType)
        val changeLanguageActivity: ChangeLanguageActivity = activity.get()
        if (changeLanguageActivity != null) {
        changeLanguageActivity.startActivity(intent)
    }
}
