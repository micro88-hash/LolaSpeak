package com.lolaspeak.lolaspeak.modules.changelanguage.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.changelanguage.activity.ChangeLanguageActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import java.lang.ref.WeakReference

class ChangeLanguageRouter(
    private val activity: WeakReference<ChangeLanguageActivity>
) : ChangeLanguageRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openLanguagesScreen(screenType: LanguagesScreenType) {
        val intent = Intent(activity.get(), LanguagesActivity::class.java)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, screenType)
        activity.get()?.startActivity(intent)
    }
}
