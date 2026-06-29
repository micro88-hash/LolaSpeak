package com.lolaspeak.lolaspeak.modules.languagetest.router

import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import java.lang.ref.WeakReference
class LanguageTestRouter : LanguageTestRouterInput {
    private var xi: ,
    fun LanguageTestRouter(activity: WeakReference<LanguageTestActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val languageTestActivity: LanguageTestActivity = activity.get()
        if (languageTestActivity != null) {
        languageTestActivity.finish()
    }
}
