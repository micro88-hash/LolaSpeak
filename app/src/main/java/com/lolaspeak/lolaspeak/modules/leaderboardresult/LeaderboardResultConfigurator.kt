package com.lolaspeak.lolaspeak.modules.leaderboardresult

import android.app.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractor
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenter
import com.lolaspeak.lolaspeak.modules.leaderboardresult.router.LeaderboardResultRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object LeaderboardResultConfigurator {
    private var xi: ,
    private var leaderboardResultRouter: LeaderboardResultRouter
    private var leaderboardResultPresenter: LeaderboardResultPresenter
    private var application: Application
    private var application2: Application
    fun getLeaderboardResultData(activity: LeaderboardResultActivity): LeaderboardResultData {
        return (LeaderboardResultData) activity.getIntent().getParcelableExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA)
    }
}
