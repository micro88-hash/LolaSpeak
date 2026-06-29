package com.lolaspeak.lolaspeak.modules.reward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractor
import com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenter
import com.lolaspeak.lolaspeak.modules.reward.router.RewardRouter
import java.lang.ref.WeakReference
object RewardConfigurator {
    private var xi: ,
    private var rewardRouter: RewardRouter
    private var rewardPresenter: RewardPresenter
    private var application: Application
    private var application2: Application
    fun getQuality(activity: RewardActivity): Int {
        return activity.getIntent().getIntExtra("QUALITY_EXTRA", 0)
    }
    fun getPronunciationScore(activity: RewardActivity): Int {
        return activity.getIntent().getIntExtra("PRONUNCIATION_SCORE_EXTRA", 0)
    }
    fun getSmoothness(activity: RewardActivity): Int {
        return activity.getIntent().getIntExtra(RewardActivity.SMOOTHNESS_EXTRA, 0)
    }
    fun getIntonation(activity: RewardActivity): Int {
        return activity.getIntent().getIntExtra(RewardActivity.INTONATION_EXTRA, 0)
    }
    fun getFinishedEpisodesCount(activity: RewardActivity): Int {
        return activity.getIntent().getIntExtra(RewardActivity.FINISHED_EPISODES_COUNT_EXTRA, 0)
    }
    fun getEpisodesCount(activity: RewardActivity): Int {
        return activity.getIntent().getIntExtra(RewardActivity.EPISODES_COUNT_EXTRA, 0)
    }
    fun getIsOscarMode(activity: RewardActivity): Boolean {
        return activity.getIntent().getBooleanExtra(RewardActivity.IS_OSCAR_MODE_EXTRA, false)
    }
    fun getImproveEpisodesPronunciation(activity: RewardActivity): Boolean {
        return activity.getIntent().getBooleanExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", true)
    }
    fun getEpisodeId(activity: RewardActivity): Int {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", 0)
    }
    fun getEpisodeName(activity: RewardActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("EPISODE_NAME_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getCourseTitle(activity: RewardActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(RewardActivity.COURSE_TITLE_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
}
