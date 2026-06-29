package com.lolaspeak.lolaspeak.modules.freespeakingreward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractor
import com.lolaspeak.lolaspeak.modules.freespeakingreward.presenter.FreeSpeakingRewardPresenter
import com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference
object FreeSpeakingRewardConfigurator {
    private var xi: ,
    private var freeSpeakingRewardRouter: FreeSpeakingRewardRouter
    private var freeSpeakingRewardPresenter: FreeSpeakingRewardPresenter
    private var application: Application
    fun getScore(activity: FreeSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra("SCORE_EXTRA", 0)
    }
    fun getWordsSpoken(activity: FreeSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.WORDS_SPOKEN_EXTRA, 0)
    }
    fun getNativeness(activity: FreeSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.NATIVENESS_EXTRA, 0)
    }
    fun getLevel(activity: FreeSpeakingRewardActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(FreeSpeakingRewardActivity.LEVEL_EXTRA)
        val stringExtra: return == null ? "A1" : stringExtra
    }
    fun getAvailable(activity: FreeSpeakingRewardActivity): Boolean {
        return activity.getIntent().getBooleanExtra(FreeSpeakingRewardActivity.AVAILABLE_EXTRA, false)
    }
    fun getTotalTasks(activity: FreeSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.TOTAL_TASKS_EXTRA, 0)
    }
    fun getCompletedTasks(activity: FreeSpeakingRewardActivity): Int {
        return activity.getIntent().getIntExtra(FreeSpeakingRewardActivity.COMPLETED_TASKS_EXTRA, 0)
    }
}
