package com.lolaspeak.lolaspeak.modules.winbackoffer.router

import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import java.lang.ref.WeakReference
class WinbackOfferRouter : WinbackOfferRouterInput {
    private var xi: ,
    fun WinbackOfferRouter(activity: WeakReference<WinbackOfferActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val winbackOfferActivity: WinbackOfferActivity = activity.get()
        if (winbackOfferActivity != null) {
        winbackOfferActivity.finish()
    }
    fun openTermsAndConditions(): Unit {
        val winbackOfferActivity: WinbackOfferActivity = activity.get()
        if (winbackOfferActivity != null) {
        val intent: Intent = Intent("android.intent.action.VIEW", Uri.parse(BuildConfig.TERMS_LINK))
        if (intent.resolveActivity(winbackOfferActivity.getPackageManager()) != null) {
        winbackOfferActivity.startActivity(intent)
    }
    fun openPrivacyPolicy(): Unit {
        val winbackOfferActivity: WinbackOfferActivity = activity.get()
        if (winbackOfferActivity != null) {
        val intent: Intent = Intent("android.intent.action.VIEW", Uri.parse("https://lolaspeak.com/privacy"))
        if (intent.resolveActivity(winbackOfferActivity.getPackageManager()) != null) {
        winbackOfferActivity.startActivity(intent)
    }
}
