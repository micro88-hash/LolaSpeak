package com.lolaspeak.lolaspeak.modules.englishlevel.router

import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import java.lang.ref.WeakReference

class EnglishLevelRouter(
    private val activity: WeakReference<EnglishLevelActivity>
) : EnglishLevelRouterInput {

    override fun close() {
        activity.get()?.finish()
    }
}
