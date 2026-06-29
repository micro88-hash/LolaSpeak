package com.lolaspeak.lolaspeak.modules.speak

import android.app.Application
import androidx.fragment.app.FragmentActivity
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
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
object SpeakConfigurator {
    private var xi: ,
    private var activity: FragmentActivity
    private var localizedActivity: LocalizedActivity
    private var speakRouter: SpeakRouter
    private var speakPresenter: SpeakPresenter
    private var application: Application
    private var application2: Application
    private var leaderboardNetworking: LeaderboardNetworking
}
