package com.lolaspeak.lolaspeak.modules.estimatedresults.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class EstimatedResultsRouter : EstimatedResultsRouterInput {
    private var xi: ,
    fun EstimatedResultsRouter(activity: WeakReference<EstimatedResultsActivity>): public {
        activity = activity
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FIRST_LAUNCH)
        val estimatedResultsActivity: EstimatedResultsActivity = activity.get()
        if (estimatedResultsActivity != null) {
        estimatedResultsActivity.startActivity(intent)
        val estimatedResultsActivity2: EstimatedResultsActivity = activity.get()
        if (estimatedResultsActivity2 != null) {
        estimatedResultsActivity2.finish()
    }
    fun closeActivity(): Unit {
        val estimatedResultsActivity: EstimatedResultsActivity = activity.get()
        if (estimatedResultsActivity != null) {
        estimatedResultsActivity.finish()
    }
}
