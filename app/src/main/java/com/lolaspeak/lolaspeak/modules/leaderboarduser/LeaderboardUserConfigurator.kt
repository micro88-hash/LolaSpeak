package com.lolaspeak.lolaspeak.modules.leaderboarduser

import android.app.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity
import com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractor
import com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenter
import com.lolaspeak.lolaspeak.modules.leaderboarduser.router.LeaderboardUserRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference
object LeaderboardUserConfigurator {
    private var xi: ,
    private var leaderboardUserRouter: LeaderboardUserRouter
    private var leaderboardUserPresenter: LeaderboardUserPresenter
    private var application: Application
    fun getIsEditModeExtra(activity: LeaderboardUserActivity): Boolean {
        return activity.getIntent().getBooleanExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false)
    }
    fun getAvatarUrl(activity: LeaderboardUserActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(LeaderboardUserActivity.AVATAR_URL_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getUsername(activity: LeaderboardUserActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(LeaderboardUserActivity.USERNAME_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
}
