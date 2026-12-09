package com.lolaspeak.lolaspeak.modules.wordscollectionlist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworking
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenter
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

object WordsCollectionListConfigurator {
    fun configure(activity: WordsCollectionListActivity) {
        val router = WordsCollectionListRouter(WeakReference(activity))
        val presenter = WordsCollectionListPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = WordsCollectionListInteractor(
            presenter,
            WordsCollectionListNetworking(NetworkApi.INSTANCE.service),
            application.mixpanelAnalytics,
            application.localStorage,
            getSource(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getSource(activity: WordsCollectionListActivity): Source {
        return activity.intent.getSerializableExtra(WordsCollectionListActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }
}
