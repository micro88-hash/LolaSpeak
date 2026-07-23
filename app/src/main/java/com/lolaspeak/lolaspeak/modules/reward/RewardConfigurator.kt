package com.lolaspeak.lolaspeak.modules.reward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.modules.reward.interactor.RewardInteractor
import com.lolaspeak.lolaspeak.modules.reward.presenter.RewardPresenter
import com.lolaspeak.lolaspeak.modules.reward.router.RewardRouter
import java.lang.ref.WeakReference

object RewardConfigurator {

    fun configure(activity: RewardActivity) {
        val rewardRouter = RewardRouter(WeakReference(activity))
        val rewardPresenter = RewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            RewardInteractor(
                rewardPresenter,
                application.mixpanelAnalytics,
                getQuality(activity),
                getPronunciationScore(activity),
                getSmoothness(activity),
                getIntonation(activity),
                getEpisodesCount(activity),
                getFinishedEpisodesCount(activity),
                getIsOscarMode(activity),
                getImproveEpisodesPronunciation(activity),
                getEpisodeId(activity),
                getEpisodeName(activity),
                getCourseTitle(activity),
                application.proxy
            ),
            rewardRouter
        )
    }

    private fun getQuality(activity: RewardActivity): Int {
        return activity.intent.getIntExtra(RewardActivity.QUALITY_EXTRA, 0)
    }

    private fun getPronunciationScore(activity: RewardActivity): Int {
        return activity.intent.getIntExtra(RewardActivity.PRONUNCIATION_SCORE_EXTRA, 0)
    }

    private fun getSmoothness(activity: RewardActivity): Int {
        return activity.intent.getIntExtra(RewardActivity.SMOOTHNESS_EXTRA, 0)
    }

    private fun getIntonation(activity: RewardActivity): Int {
        return activity.intent.getIntExtra(RewardActivity.INTONATION_EXTRA, 0)
    }

    private fun getFinishedEpisodesCount(activity: RewardActivity): Int {
        return activity.intent.getIntExtra(RewardActivity.FINISHED_EPISODES_COUNT_EXTRA, 0)
    }

    private fun getEpisodesCount(activity: RewardActivity): Int {
        return activity.intent.getIntExtra(RewardActivity.EPISODES_COUNT_EXTRA, 0)
    }

    private fun getIsOscarMode(activity: RewardActivity): Boolean {
        return activity.intent.getBooleanExtra(RewardActivity.IS_OSCAR_MODE_EXTRA, false)
    }

    private fun getImproveEpisodesPronunciation(activity: RewardActivity): Boolean {
        return activity.intent.getBooleanExtra(RewardActivity.IMPROVE_EPISODES_PRONUNCIATION_EXTRA, true)
    }

    private fun getEpisodeId(activity: RewardActivity): Int {
        return activity.intent.getIntExtra(RewardActivity.EPISODE_ID_EXTRA, 0)
    }

    private fun getEpisodeName(activity: RewardActivity): String {
        return activity.intent.getStringExtra(RewardActivity.EPISODE_NAME_EXTRA) ?: ""
    }

    private fun getCourseTitle(activity: RewardActivity): String {
        return activity.intent.getStringExtra(RewardActivity.COURSE_TITLE_EXTRA) ?: ""
    }
}
