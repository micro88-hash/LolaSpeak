package com.lolaspeak.lolaspeak.modules.studybuddy

import android.app.Application
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking
import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity
import com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractor
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking
import com.lolaspeak.lolaspeak.modules.studybuddy.presenter.StudyBuddyPresenter
import com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouter
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService
import com.lolaspeak.lolaspeak.services.grammar.GrammarService
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import com.lolaspeak.lolaspeak.services.simplerecognizer.SimpleRecognizer
import java.lang.ref.WeakReference
object StudyBuddyConfigurator {
    private var xi: ,
    private var studyBuddyRouter: StudyBuddyRouter
    private var studyBuddyPresenter: StudyBuddyPresenter
    private var application: Application
    private var application2: Application
    private var studyBuddyActivity: StudyBuddyActivity
}
