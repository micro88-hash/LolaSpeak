package com.lolaspeak.lolaspeak.modules.guidedspeakingreward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractor
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.presenter.GuidedSpeakingRewardPresenter
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router.GuidedSpeakingRewardRouter
import java.lang.ref.WeakReference
object GuidedSpeakingRewardConfigurator {
    private var xi: ,
    private var guidedSpeakingRewardRouter: GuidedSpeakingRewardRouter
    private var guidedSpeakingRewardPresenter: GuidedSpeakingRewardPresenter
    private var application: Application
    fun getScore(activity: GuidedSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra("SCORE_EXTRA", 0)
    }
    fun getPhrasesCount(activity: GuidedSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra(GuidedSpeakingRewardActivity.PHRASES_COUNT_EXTRA, 0)
    }
    fun getCorrectMeaning(activity: GuidedSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra(GuidedSpeakingRewardActivity.CORRECT_MEANING_EXTRA, 0)
    }
    fun getCorrectGrammar(activity: GuidedSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra(GuidedSpeakingRewardActivity.CORRECT_GRAMMAR_EXTRA, 0)
    }
}
