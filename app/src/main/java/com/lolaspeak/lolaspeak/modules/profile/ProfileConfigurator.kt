package com.lolaspeak.lolaspeak.modules.profile

import android.app.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.profile.interactor.ProfileInteractor
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenter
import com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference
object ProfileConfigurator {
    private var xi: ,
    private var profileRouter: ProfileRouter
    private var profilePresenter: ProfilePresenter
    private var application: Application
    private var application2: Application
    fun getScrollToStreak(activity: ProfileActivity): Boolean {
        return activity.getIntent().getBooleanExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, false)
    }
}
