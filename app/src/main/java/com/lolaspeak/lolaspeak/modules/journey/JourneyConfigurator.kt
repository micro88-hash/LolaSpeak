package com.lolaspeak.lolaspeak.modules.journey

import android.app.Application
import androidx.fragment.app.FragmentActivity
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment
import com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractor
import com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking
import com.lolaspeak.lolaspeak.modules.journey.presenter.JourneyPresenter
import com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouter
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
object JourneyConfigurator {
    private var xi: ,
    private var activity: FragmentActivity
    private var localizedActivity: LocalizedActivity
    private var journeyRouter: JourneyRouter
    private var journeyPresenter: JourneyPresenter
    private var application: Application
    private var application2: Application
}
