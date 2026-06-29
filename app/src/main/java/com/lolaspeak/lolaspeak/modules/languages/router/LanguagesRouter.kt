package com.lolaspeak.lolaspeak.modules.languages.router

import android.content.Intent
import android.content.pm.PackageManager
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import java.lang.ref.WeakReference
class LanguagesRouter : LanguagesRouterInput {
    private var xi: ,
    fun LanguagesRouter(activity: WeakReference<LanguagesActivity>): public {
        activity = activity
    }
    fun openMainActivity(isFirstStart: Boolean): Unit {
        val languagesActivity: LanguagesActivity = activity.get()
        if (languagesActivity != null) {
        if (!isFirstStart) {
        languagesActivity.finishAffinity()
        try {
        val packageManager: PackageManager = languagesActivity.getPackageManager()
        val launchIntentForPackage: Intent = packageManager != null ? packageManager.getLaunchIntentForPackage(languagesActivity.getPackageName()) : null
        if (launchIntentForPackage != null) {
        launchIntentForPackage.putExtra(MainActivity.OPENED_FROM_ONBOARDING_LANGUAGES_EXTRA, isFirstStart)
        languagesActivity.startActivity(launchIntentForPackage)
        } catch (Exception unused) {
    }
    fun close(): Unit {
        val languagesActivity: LanguagesActivity = activity.get()
        if (languagesActivity != null) {
        languagesActivity.finish()
    }
}
