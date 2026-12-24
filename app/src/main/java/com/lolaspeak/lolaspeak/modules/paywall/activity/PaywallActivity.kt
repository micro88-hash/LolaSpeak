package com.lolaspeak.lolaspeak.modules.paywall.activity

import android.content.Intent
import android.os.Bundle
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.languages.helpers.FirstLaunchLanguage
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

/**
 * The subscription plans page is removed. The activity stays as the hand-over point the other screens open:
 * nothing is drawn, it continues the flow of its caller and finishes
 * (short onboarding -> main screen, first launch -> FIRST_PAYWALL_CLOSED_ACTION broadcast, otherwise back).
 */
class PaywallActivity : LocalizedActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        overridePendingTransition(0, 0)
        when (intent.getSerializableExtra(ACTIVITY_SOURCE_EXTRA) as? Source) {
            Source.SHORT_ONBOARDING -> FirstLaunchLanguage.applyAndOpenMain(this)
            Source.FIRST_LAUNCH ->
                LocalBroadcastManager.getInstance(this).sendBroadcast(Intent(FIRST_PAYWALL_CLOSED_ACTION))
            else -> Unit
        }
        finish()
    }

    companion object {
        /** The subscription plans page is removed. */
        const val PLANS_PAGE_ENABLED = false
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA"
        const val FIRST_PAYWALL_CLOSED_ACTION = "FIRST_PAYWALL_CLOSED_ACTION"
    }
}
