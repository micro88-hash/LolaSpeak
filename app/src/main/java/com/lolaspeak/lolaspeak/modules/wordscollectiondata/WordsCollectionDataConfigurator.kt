package com.lolaspeak.lolaspeak.modules.wordscollectiondata

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenter
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object WordsCollectionDataConfigurator {

    fun configure(activity: WordsCollectionDataActivity) {
        val router = WordsCollectionDataRouter(WeakReference(activity))
        val presenter = WordsCollectionDataPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            WordsCollectionDataInteractor(
                presenter,
                WordsCollectionDataNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                getPackId(activity),
                getPackTitle(activity),
                getPackEmoji(activity)
            ),
            router
        )
    }

    private fun getPackId(activity: WordsCollectionDataActivity): Int {
        return activity.intent.getIntExtra(WordsCollectionDataActivity.PACK_ID_EXTRA, 0)
    }

    private fun getPackTitle(activity: WordsCollectionDataActivity): String {
        return activity.intent.getStringExtra(WordsCollectionDataActivity.PACK_TITLE_EXTRA) ?: ""
    }

    private fun getPackEmoji(activity: WordsCollectionDataActivity): String {
        return activity.intent.getStringExtra(WordsCollectionDataActivity.PACK_EMOJI_EXTRA) ?: ""
    }
}
