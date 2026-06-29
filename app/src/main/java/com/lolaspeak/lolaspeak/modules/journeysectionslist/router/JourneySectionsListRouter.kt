package com.lolaspeak.lolaspeak.modules.journeysectionslist.router

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import java.lang.ref.WeakReference
class JourneySectionsListRouter : JourneySectionsListRouterInput {
    private var xi: ,
    fun JourneySectionsListRouter(activity: WeakReference<JourneySectionsListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val journeySectionsListActivity: JourneySectionsListActivity = activity.get()
        if (journeySectionsListActivity != null) {
        journeySectionsListActivity.finish()
    }
    fun openFutureContentHint(): Unit {
        val journeySectionsListActivity: JourneySectionsListActivity = activity.get()
        if (journeySectionsListActivity != null) {
        LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(journeySectionsListActivity.getSupportFragmentManager(), LockedContentHint.TAG)
    }
}
