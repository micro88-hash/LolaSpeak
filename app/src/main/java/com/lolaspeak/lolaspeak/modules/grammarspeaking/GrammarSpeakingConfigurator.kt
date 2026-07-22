package com.lolaspeak.lolaspeak.modules.grammarspeaking

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity
import com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractor
import com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking
import com.lolaspeak.lolaspeak.modules.grammarspeaking.presenter.GrammarSpeakingPresenter
import com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.grammar.GrammarService
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.lang.ref.WeakReference

object GrammarSpeakingConfigurator {
    fun configure(activity: GrammarSpeakingActivity) {
        val grammarSpeakingRouter = GrammarSpeakingRouter(WeakReference(activity))
        val grammarSpeakingPresenter = GrammarSpeakingPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            GrammarSpeakingInteractor(
                grammarSpeakingPresenter,
                GrammarSpeakingNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                Recognizer(activity, true),
                GrammarService(),
                RemoteConfigService(),
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                getGrammarSpeakingId(activity),
                getGrammarProgramId(activity),
                getIsAiContent(activity)
            ),
            grammarSpeakingRouter
        )
    }

    private fun getGrammarSpeakingId(activity: GrammarSpeakingActivity): Int {
        return activity.intent.getIntExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, 0)
    }

    private fun getGrammarProgramId(activity: GrammarSpeakingActivity): Int {
        return activity.intent.getIntExtra(GrammarSpeakingActivity.GRAMMAR_PROGRAM_ID_EXTRA, 0)
    }

    private fun getIsAiContent(activity: GrammarSpeakingActivity): Boolean {
        return activity.intent.getBooleanExtra(GrammarSpeakingActivity.IS_AI_CONTENT_EXTRA, false)
    }
}
