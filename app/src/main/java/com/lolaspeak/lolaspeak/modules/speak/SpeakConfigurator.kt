package com.lolaspeak.lolaspeak.modules.speak

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking
import com.lolaspeak.lolaspeak.modules.readingchats.networking.ReadingChatsNetworking
import com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment
import com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractor
import com.lolaspeak.lolaspeak.modules.speak.networking.SpeakNetworking
import com.lolaspeak.lolaspeak.modules.speak.presenter.SpeakPresenter
import com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouter
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import java.lang.ref.WeakReference

object SpeakConfigurator {

    fun configure(fragment: SpeakFragment) {
        val localizedActivity = fragment.activity as? LocalizedActivity ?: return
        val speakRouter = SpeakRouter(WeakReference(fragment))
        val speakPresenter = SpeakPresenter(WeakReference(fragment))
        val application = localizedActivity.application as Application
        val leaderboardNetworking = LeaderboardNetworking(NetworkApi.INSTANCE.service)
        fragment.configure(
            SpeakInteractor(
                speakPresenter,
                application.mixpanelAnalytics,
                SpeakNetworking(NetworkApi.INSTANCE.service),
                CustomPracticeNetworking(NetworkApi.INSTANCE.service),
                ProfileNetworking(NetworkApi.INSTANCE.service),
                ReadingChatsNetworking(NetworkApi.INSTANCE.service),
                StudyBuddyNetworking(NetworkApi.INSTANCE.service),
                leaderboardNetworking,
                LeaderboardMyXpService(WeakReference(localizedActivity), leaderboardNetworking),
                application.localStorage
            ),
            speakRouter
        )
    }
}
