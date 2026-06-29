package com.lolaspeak.lolaspeak.modules.grammarspeaking

import android.app.Application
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
    private var xi: ,
    private var grammarSpeakingRouter: GrammarSpeakingRouter
    private var grammarSpeakingPresenter: GrammarSpeakingPresenter
    private var application: Application
    private var application2: Application
    fun getGrammarSpeakingId(activity: GrammarSpeakingActivity): Int {
        return activity.getIntent().getIntExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, 0)
    }
    fun getGrammarProgramId(activity: GrammarSpeakingActivity): Int {
        return activity.getIntent().getIntExtra("GRAMMAR_PROGRAM_ID_EXTRA", 0)
    }
    fun getIsAiContent(activity: GrammarSpeakingActivity): Boolean {
        return activity.getIntent().getBooleanExtra("IS_AI_CONTENT_EXTRA", false)
    }
}
