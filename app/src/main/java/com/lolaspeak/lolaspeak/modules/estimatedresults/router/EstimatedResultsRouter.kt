package com.lolaspeak.lolaspeak.modules.estimatedresults.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class EstimatedResultsRouter(
    private val activity: WeakReference<EstimatedResultsActivity>
) : EstimatedResultsRouterInput {

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.FIRST_LAUNCH)
        activity.get()?.startActivity(intent)
        activity.get()?.finish()
    }

    override fun closeActivity() {
        activity.get()?.finish()
    }
}
