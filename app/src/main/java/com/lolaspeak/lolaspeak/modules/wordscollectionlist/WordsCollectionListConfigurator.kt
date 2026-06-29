package com.lolaspeak.lolaspeak.modules.wordscollectionlist

import android.app.Application
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractor
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.networking.WordsCollectionListNetworking
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.presenter.WordsCollectionListPresenter
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.io.Serializable
import java.lang.ref.WeakReference
object WordsCollectionListConfigurator {
    private var xi: ,
    private var wordsCollectionListRouter: WordsCollectionListRouter
    private var wordsCollectionListPresenter: WordsCollectionListPresenter
    private var application: Application
    private var application2: Application
    fun getSource(activity: WordsCollectionListActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
