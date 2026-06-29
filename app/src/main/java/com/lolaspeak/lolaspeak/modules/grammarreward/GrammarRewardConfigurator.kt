package com.lolaspeak.lolaspeak.modules.grammarreward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractor
import com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenter
import com.lolaspeak.lolaspeak.modules.grammarreward.router.GrammarRewardRouter
import java.lang.ref.WeakReference
object GrammarRewardConfigurator {
    private var xi: ,
    private var grammarRewardRouter: GrammarRewardRouter
    private var grammarRewardPresenter: GrammarRewardPresenter
    private var application: Application
    fun getQuality(activity: GrammarRewardActivity): Int {
        return activity.getIntent().getIntExtra("QUALITY_EXTRA", 0)
    }
    fun getNextPracticeAvailable(activity: GrammarRewardActivity): Boolean {
        return activity.getIntent().getBooleanExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, false)
    }
}
