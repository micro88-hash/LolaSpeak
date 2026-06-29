package com.lolaspeak.lolaspeak.modules.chatpractice

import android.app.Application
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.chatpractice.interactor.ChatPracticeInteractor
import com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking
import com.lolaspeak.lolaspeak.modules.chatpractice.presenter.ChatPracticePresenter
import com.lolaspeak.lolaspeak.modules.chatpractice.router.ChatPracticeRouter
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammar.GrammarService
import com.lolaspeak.lolaspeak.services.intonation.IntonationService
import com.lolaspeak.lolaspeak.services.linking.LinkingService
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService
import java.io.Serializable
import java.lang.ref.WeakReference
object ChatPracticeConfigurator {
    private var xi: ,
    private var chatPracticeRouter: ChatPracticeRouter
    private var chatPracticePresenter: ChatPracticePresenter
    private var application: Application
    private var application2: Application
    fun getChatId(activity: ChatPracticeActivity): Int {
        return activity.getIntent().getIntExtra("CHAT_ID_EXTRA", 0)
    }
    fun getChatDifficulty(activity: ChatPracticeActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getChallengeId(activity: ChatPracticeActivity): Integer {
        if (activity.getIntent().hasExtra("CHALLENGE_ID_EXTRA")) {
        return Integer.valueOf(activity.getIntent().getIntExtra("CHALLENGE_ID_EXTRA", 0))
        return null
    }
    fun getIsFreeSpeaking(activity: ChatPracticeActivity): Boolean {
        return activity.getIntent().getBooleanExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, false)
    }
    fun getIsUserGeneratedExtra(activity: ChatPracticeActivity): Boolean {
        return activity.getIntent().getBooleanExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, false)
    }
    fun getSource(activity: ChatPracticeActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
