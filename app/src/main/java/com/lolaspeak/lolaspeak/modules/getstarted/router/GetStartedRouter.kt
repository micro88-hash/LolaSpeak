package com.lolaspeak.lolaspeak.modules.getstarted.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity
import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragment
import java.lang.ref.WeakReference
class GetStartedRouter : GetStartedRouterInput {
    private var xi: ,
    fun GetStartedRouter(activity: WeakReference<GetStartedActivity>): public {
        activity = activity
    }
    fun openLanguagesActivity(): Unit {
        val getStartedActivity: GetStartedActivity = activity.get()
        if (getStartedActivity != null) {
        val intent: Intent = Intent(getStartedActivity, (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.FIRST_LAUNCH)
        getStartedActivity.startActivity(intent)
        getStartedActivity.finish()
    }
    fun openUserLoginModal(): Unit {
        val getStartedActivity: GetStartedActivity = activity.get()
        if (getStartedActivity == null || getStartedActivity.getSupportFragmentManager().findFragmentByTag(UserLoginModalFragment.TAG) != null) {
        return
        UserLoginModalFragment.INSTANCE.newInstance().show(getStartedActivity.getSupportFragmentManager(), UserLoginModalFragment.TAG)
    }
    fun openShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int): Unit {
        val getStartedActivity: GetStartedActivity = activity.get()
        if (getStartedActivity != null) {
        val intent: Intent = Intent(getStartedActivity, (Class<?>) ShortOnboardingActivity.class)
        intent.putExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, isSubscribed)
        intent.putExtra(ShortOnboardingActivity.FREE_TRIAL_AVAILABLE_EXTRA, freeTrialAvailable)
        intent.putExtra(ShortOnboardingActivity.FREE_TRIAL_DAYS_EXTRA, freeTrialDays)
        getStartedActivity.startActivity(intent)
        getStartedActivity.finish()
    }
}
