package com.lolaspeak.lolaspeak.modules.journeysectionslist.router

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import java.lang.ref.WeakReference

class JourneySectionsListRouter(
    private val activity: WeakReference<JourneySectionsListActivity>
) : JourneySectionsListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openFutureContentHint() {
        activity.get()?.let { journeySectionsListActivity ->
            LockedContentHint.newInstance(
                R.drawable.ic_locked_content_glassy,
                R.string.screen_journey_locked_content_hint_text
            ).show(journeySectionsListActivity.supportFragmentManager, "LockedContentHint")
        }
    }
}
