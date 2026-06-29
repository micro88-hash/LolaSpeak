package com.lolaspeak.lolaspeak.modules.grammar

import android.app.Application
import androidx.fragment.app.FragmentActivity
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment
import com.lolaspeak.lolaspeak.modules.grammar.interactor.GrammarInteractor
import com.lolaspeak.lolaspeak.modules.grammar.networking.GrammarNetworking
import com.lolaspeak.lolaspeak.modules.grammar.presenter.GrammarPresenter
import com.lolaspeak.lolaspeak.modules.grammar.router.GrammarRouter
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
object GrammarConfigurator {
    private var xi: ,
    private var activity: FragmentActivity
    private var localizedActivity: LocalizedActivity
    private var grammarRouter: GrammarRouter
    private var grammarPresenter: GrammarPresenter
    private var application: Application
    private var application2: Application
    private var leaderboardNetworking: LeaderboardNetworking
}
