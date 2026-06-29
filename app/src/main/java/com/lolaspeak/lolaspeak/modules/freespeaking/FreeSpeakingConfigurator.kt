package com.lolaspeak.lolaspeak.modules.freespeaking

import android.app.Application
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity
import com.lolaspeak.lolaspeak.modules.freespeaking.interactor.FreeSpeakingInteractor
import com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking
import com.lolaspeak.lolaspeak.modules.freespeaking.presenter.FreeSpeakingPresenter
import com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworking
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
object FreeSpeakingConfigurator {
    private var xi: ,
    private var freeSpeakingRouter: FreeSpeakingRouter
    private var freeSpeakingPresenter: FreeSpeakingPresenter
    private var application: Application
    private var application2: Application
}
