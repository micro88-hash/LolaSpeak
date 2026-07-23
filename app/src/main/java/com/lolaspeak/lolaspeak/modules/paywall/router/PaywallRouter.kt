package com.lolaspeak.lolaspeak.modules.paywall.router

import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import java.lang.ref.WeakReference

class PaywallRouter(
    private val activity: WeakReference<PaywallActivity>
) : PaywallRouterInput {

    override fun closeActivity() {
        activity.get()?.finish()
    }

    override fun openTermsAndConditions() {
        val paywallActivity = activity.get() ?: return
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(BuildConfig.TERMS_LINK))
        if (intent.resolveActivity(paywallActivity.packageManager) != null) {
            paywallActivity.startActivity(intent)
        }
    }

    override fun openPrivacyPolicy() {
        val paywallActivity = activity.get() ?: return
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://lolaspeak.com/privacy"))
        if (intent.resolveActivity(paywallActivity.packageManager) != null) {
            paywallActivity.startActivity(intent)
        }
    }

    override fun openLanguagesActivity() {
        val paywallActivity = activity.get() ?: return
        val intent = Intent(paywallActivity, LanguagesActivity::class.java)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
        paywallActivity.startActivity(intent)
    }
}
