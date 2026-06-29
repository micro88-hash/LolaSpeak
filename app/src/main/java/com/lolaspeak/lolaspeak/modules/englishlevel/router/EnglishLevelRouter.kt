package com.lolaspeak.lolaspeak.modules.englishlevel.router

import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import java.lang.ref.WeakReference
class EnglishLevelRouter : EnglishLevelRouterInput {
    private var xi: ,
    fun EnglishLevelRouter(activity: WeakReference<EnglishLevelActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val englishLevelActivity: EnglishLevelActivity = activity.get()
        if (englishLevelActivity != null) {
        englishLevelActivity.finish()
    }
}
