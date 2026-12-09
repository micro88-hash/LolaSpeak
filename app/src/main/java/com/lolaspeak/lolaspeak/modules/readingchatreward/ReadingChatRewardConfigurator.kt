package com.lolaspeak.lolaspeak.modules.readingchatreward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractor
import com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenter
import com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouter
import java.lang.ref.WeakReference

object ReadingChatRewardConfigurator {

    fun configure(activity: ReadingChatRewardActivity) {
        val router = ReadingChatRewardRouter(WeakReference(activity))
        val presenter = ReadingChatRewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            ReadingChatRewardInteractor(
                presenter,
                application.mixpanelAnalytics,
                getQuality(activity),
                getChatId(activity),
                getChallengeId(activity),
                getShowGuidedSpeakingButtons(activity)
            ),
            router
        )
    }

    private fun getQuality(activity: ReadingChatRewardActivity): Int {
        return activity.intent.getIntExtra(ReadingChatRewardActivity.QUALITY_EXTRA, 0)
    }

    private fun getChatId(activity: ReadingChatRewardActivity): Int {
        return activity.intent.getIntExtra(ReadingChatRewardActivity.CHAT_ID_EXTRA, 0)
    }

    private fun getChallengeId(activity: ReadingChatRewardActivity): Int? {
        return if (activity.intent.hasExtra(ReadingChatRewardActivity.CHALLENGE_ID_EXTRA)) {
            activity.intent.getIntExtra(ReadingChatRewardActivity.CHALLENGE_ID_EXTRA, 0)
        } else {
            null
        }
    }

    private fun getShowGuidedSpeakingButtons(activity: ReadingChatRewardActivity): Boolean {
        return activity.intent.getBooleanExtra(
            ReadingChatRewardActivity.SHOW_GUIDED_SPEAKING_BUTTONS_EXTRA,
            false
        )
    }
}
