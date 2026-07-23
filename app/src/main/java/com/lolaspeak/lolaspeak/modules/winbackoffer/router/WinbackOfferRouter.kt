package com.lolaspeak.lolaspeak.modules.winbackoffer.router

import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import java.lang.ref.WeakReference

class WinbackOfferRouter(
    private val activity: WeakReference<WinbackOfferActivity>
) : WinbackOfferRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openTermsAndConditions() {
        val winbackOfferActivity = activity.get() ?: return
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://lolaspeak.com/terms"))
        if (intent.resolveActivity(winbackOfferActivity.packageManager) != null) {
            winbackOfferActivity.startActivity(intent)
        }
    }

    override fun openPrivacyPolicy() {
        val winbackOfferActivity = activity.get() ?: return
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://lolaspeak.com/privacy"))
        if (intent.resolveActivity(winbackOfferActivity.packageManager) != null) {
            winbackOfferActivity.startActivity(intent)
        }
    }
}
