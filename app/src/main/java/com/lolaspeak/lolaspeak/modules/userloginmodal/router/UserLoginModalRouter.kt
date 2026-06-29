package com.lolaspeak.lolaspeak.modules.userloginmodal.router

import android.content.Intent
import android.content.pm.PackageManager
import androidx.fragment.app.FragmentActivity
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class UserLoginModalRouter : UserLoginModalRouterInput {
    private var xi: ,
    fun UserLoginModalRouter(fragment: WeakReference<UserLoginModalFragment>): public {
        fragment = fragment
    }
    fun close(): Unit {
        val userLoginModalFragment: UserLoginModalFragment = fragment.get()
        if (userLoginModalFragment != null) {
        userLoginModalFragment.dismiss()
    }
    fun openMainActivity(): Unit {
        FragmentActivity activity
        val userLoginModalFragment: UserLoginModalFragment = fragment.get()
        if (userLoginModalFragment == null || (activity = userLoginModalFragment.getActivity()) == null) {
        return
        activity.finishAffinity()
        try {
        val packageManager: PackageManager = activity.getPackageManager()
        val launchIntentForPackage: Intent = packageManager != null ? packageManager.getLaunchIntentForPackage(activity.getPackageName()) : null
        if (launchIntentForPackage != null) {
        activity.startActivity(launchIntentForPackage)
        } catch (Exception unused) {
    }
}
