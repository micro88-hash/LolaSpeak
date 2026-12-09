package com.lolaspeak.lolaspeak.modules.wordstolearn

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.words.networking.WordsNetworking
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractor
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking
import com.lolaspeak.lolaspeak.modules.wordstolearn.presenter.WordsToLearnPresenter
import com.lolaspeak.lolaspeak.modules.wordstolearn.router.WordsToLearnRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object WordsToLearnConfigurator {

    fun configure(activity: WordsToLearnActivity) {
        val wordsToLearnRouter = WordsToLearnRouter(WeakReference(activity))
        val wordsToLearnPresenter = WordsToLearnPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            WordsToLearnInteractor(
                wordsToLearnPresenter,
                WordsToLearnNetworking(NetworkApi.INSTANCE.service),
                WordsNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                getJourneyItemId(activity),
                getIaContentId(activity),
                getUseWordFromWidget(activity)
            ),
            wordsToLearnRouter
        )
    }

    private fun getJourneyItemId(activity: WordsToLearnActivity): Int {
        return activity.intent.getIntExtra(WordsToLearnActivity.JOURNEY_ITEM_ID_EXTRA, 0)
    }

    private fun getIaContentId(activity: WordsToLearnActivity): Int {
        return activity.intent.getIntExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, 0)
    }

    private fun getUseWordFromWidget(activity: WordsToLearnActivity): Boolean {
        return activity.intent.getBooleanExtra(WordsToLearnActivity.USE_WORD_FROM_WIDGET_EXTRA, false)
    }
}
