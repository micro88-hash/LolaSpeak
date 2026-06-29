package com.lolaspeak.lolaspeak.modules.giftactivation.router

import android.content.Intent
import android.content.pm.PackageManager
import com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity
import java.lang.ref.WeakReference
class GiftActivationRouter : GiftActivationRouterInput {
    private var xi: ,
    fun GiftActivationRouter(activity: WeakReference<GiftActivationActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val giftActivationActivity: GiftActivationActivity = activity.get()
        if (giftActivationActivity != null) {
        giftActivationActivity.finish()
    }
    fun openMainActivity(): Unit {
        val giftActivationActivity: GiftActivationActivity = activity.get()
        if (giftActivationActivity != null) {
        giftActivationActivity.finishAffinity()
        try {
        val packageManager: PackageManager = giftActivationActivity.getPackageManager()
        val launchIntentForPackage: Intent = packageManager != null ? packageManager.getLaunchIntentForPackage(giftActivationActivity.getPackageName()) : null
        if (launchIntentForPackage != null) {
        giftActivationActivity.startActivity(launchIntentForPackage)
        } catch (Exception unused) {
    }
}
