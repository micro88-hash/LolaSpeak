package com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor

import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.modules.leaderboarduser.presenter.LeaderboardUserPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import io.sentry.protocol.User
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class LeaderboardUserInteractor : LeaderboardUserInteractorInput, CoroutineScope {
    private var xi: ,
    private var avatarChanged: Boolean
    private var avatarUrl: String
    private val internalAnalyticsV2: InternalAnalyticsV2Input
    private val isEditMode: Boolean
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: LeaderboardNetworkingInput
    private val presenter: LeaderboardUserPresenterInput
    private var username: String
    private var usernameChanged: Boolean
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun LeaderboardUserInteractor(presenter: LeaderboardUserPresenterInput, networking: LeaderboardNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalyticsV2: InternalAnalyticsV2Input, z: Boolean, avatarUrl: String, username: String): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalyticsV2 = internalAnalyticsV2
        isEditMode = z
        avatarUrl = avatarUrl
        username = username
    }
    fun initialize(): Unit {
        if (isEditMode) {
        mixpanelAnalytics.LEADERBOARD_USER_INFO_VIEW()
        presenter.presentEditMode()
        presenter.presentAvatar(avatarUrl)
        presenter.presentUsername(username)
        return
        presenter.presentOnboardingMode()
        launch(this, Dispatchers.getIO(), null, LeaderboardUserInteractor$initialize$1(this, null), 2, null)
    }
    fun requestToClose(): Unit {
        presenter.close()
    }
    fun requestGenerateScreen(): Unit {
        mixpanelAnalytics.LEADERBOARD_USER_INFO_VIEW()
        presenter.presentGenerateScreen()
    }
    fun requestInvitationScreen(): Unit {
        presenter.presentInvitationScreen()
    }
    fun requestCompetitionStart(): Unit {
        launch(this, Dispatchers.getIO(), null, LeaderboardUserInteractor$requestCompetitionStart$1(this, null), 2, null)
    }
    fun requestSaveChanges(): Unit {
        launch(this, Dispatchers.getIO(), null, LeaderboardUserInteractor$requestSaveChanges$1(this, null), 2, null)
    }
    override suspend fun saveChanges(): Any {
        return CoroutineScopeKt.coroutineScope(LeaderboardUserInteractor$saveChanges$2(this, null), continuation)
    }
    fun requestGenerateAvatar(): Unit {
        launch(this, Dispatchers.getIO(), null, LeaderboardUserInteractor$requestGenerateAvatar$1(this, null), 2, null)
    }
    fun requestGenerateUsername(): Unit {
        launch(this, Dispatchers.getIO(), null, LeaderboardUserInteractor$requestGenerateUsername$1(this, null), 2, null)
    }
    fun trackLeaderboardJoinCloseEvent(): Unit {
        mixpanelAnalytics.LEADERBOARD_JOIN_CLOSE()
    }
    fun trackLeaderboardUserInfoCloseEvent(): Unit {
        mixpanelAnalytics.LEADERBOARD_USER_INFO_CLOSE()
    }
}
