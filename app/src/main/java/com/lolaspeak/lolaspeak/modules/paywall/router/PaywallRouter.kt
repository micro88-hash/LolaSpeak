package com.lolaspeak.lolaspeak.modules.paywall.router

import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import java.lang.ref.WeakReference
class PaywallRouter : PaywallRouterInput {
    private var xi: ,
    fun PaywallRouter(activity: WeakReference<PaywallActivity>): public {
        activity = activity
    }
    fun closeActivity(): Unit {
        val paywallActivity: PaywallActivity = activity.get()
        if (paywallActivity != null) {
        paywallActivity.finish()
    }
    fun openTermsAndConditions(): Unit {
        val paywallActivity: PaywallActivity = activity.get()
        if (paywallActivity != null) {
        val intent: Intent = Intent("android.intent.action.VIEW", Uri.parse(BuildConfig.TERMS_LINK))
        if (intent.resolveActivity(paywallActivity.getPackageManager()) != null) {
        paywallActivity.startActivity(intent)
    }
    fun openPrivacyPolicy(): Unit {
        val paywallActivity: PaywallActivity = activity.get()
        if (paywallActivity != null) {
        val intent: Intent = Intent("android.intent.action.VIEW", Uri.parse("https://lolaspeak.com/privacy"))
        if (intent.resolveActivity(paywallActivity.getPackageManager()) != null) {
        paywallActivity.startActivity(intent)
    }
    fun openLanguagesActivity(): Unit {
        val paywallActivity: PaywallActivity = activity.get()
        if (paywallActivity != null) {
        val intent: Intent = Intent(paywallActivity, (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
        paywallActivity.startActivity(intent)
    }
}
