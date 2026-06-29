package com.lolaspeak.lolaspeak.modules.words

import android.app.Application
import androidx.fragment.app.FragmentActivity
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment
import com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractor
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworking
import com.lolaspeak.lolaspeak.modules.words.presenter.WordsPresenter
import com.lolaspeak.lolaspeak.modules.words.router.WordsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
object WordsConfigurator {
    private var xi: ,
    private var activity: FragmentActivity
    private var localizedActivity: LocalizedActivity
    private var wordsRouter: WordsRouter
    private var wordsPresenter: WordsPresenter
    private var application: Application
    private var application2: Application
    private var leaderboardNetworking: LeaderboardNetworking
}
