package com.lolaspeak.lolaspeak.modules.chatpractice

import com.lolaspeak.lolaspeak.Application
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
import java.lang.ref.WeakReference

object ChatPracticeConfigurator {

    fun configure(activity: ChatPracticeActivity) {
        val chatPracticeRouter = ChatPracticeRouter(WeakReference(activity))
        val chatPracticePresenter = ChatPracticePresenter(WeakReference(activity))
        val application = activity.application as Application
        val recognizer = Recognizer(activity, true)
        val pronunciationService = PronunciationService(false)
        activity.configure(
            ChatPracticeInteractor(
                chatPracticePresenter,
                application.localStorage,
                ChatPracticeNetworking(NetworkApi.INSTANCE.service),
                EnglishLevelNetworking(NetworkApi.INSTANCE.service),
                recognizer,
                pronunciationService,
                LinkingService(),
                IntonationService(),
                GrammarService(),
                RemoteConfigService(),
                TextToSpeechService(WeakReference(activity)),
                application.proxy,
                application.mixpanelAnalytics,
                InternalAnalytics(WeakReference(activity)),
                InternalAnalyticsV2(WeakReference(activity)),
                getChatId(activity),
                getChatDifficulty(activity),
                getChallengeId(activity),
                getIsFreeSpeaking(activity),
                getIsUserGeneratedExtra(activity),
                getSource(activity),
            ),
            chatPracticeRouter,
        )
    }

    private fun getChatId(activity: ChatPracticeActivity): Int {
        return activity.intent.getIntExtra("CHAT_ID_EXTRA", 0)
    }

    private fun getChatDifficulty(activity: ChatPracticeActivity): String {
        return activity.intent.getStringExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA) ?: ""
    }

    private fun getChallengeId(activity: ChatPracticeActivity): Int? {
        return if (activity.intent.hasExtra("CHALLENGE_ID_EXTRA")) {
            activity.intent.getIntExtra("CHALLENGE_ID_EXTRA", 0)
        } else {
            null
        }
    }

    private fun getIsFreeSpeaking(activity: ChatPracticeActivity): Boolean {
        return activity.intent.getBooleanExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, false)
    }

    private fun getIsUserGeneratedExtra(activity: ChatPracticeActivity): Boolean {
        return activity.intent.getBooleanExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, false)
    }

    private fun getSource(activity: ChatPracticeActivity): Source {
        return activity.intent.getSerializableExtra("ACTIVITY_SOURCE_EXTRA") as Source
    }
}
