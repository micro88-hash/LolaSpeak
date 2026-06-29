package com.lolaspeak.lolaspeak.modules.phrasepacklist

import android.app.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity
import com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractor
import com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworking
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenter
import com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouter
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
object PhrasePackListConfigurator {
    private var xi: ,
    private var phrasePackListRouter: PhrasePackListRouter
    private var phrasePackListPresenter: PhrasePackListPresenter
    private var application: Application
}
