package com.lolaspeak.lolaspeak.modules.wordscollectiondata

import android.app.Application
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.interactor.WordsCollectionDataInteractor
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.presenter.WordsCollectionDataPresenter
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.router.WordsCollectionDataRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference
object WordsCollectionDataConfigurator {
    private var xi: ,
    private var wordsCollectionDataRouter: WordsCollectionDataRouter
    private var wordsCollectionDataPresenter: WordsCollectionDataPresenter
    private var application: Application
    fun getPackId(activity: WordsCollectionDataActivity): Int {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0)
    }
    fun getPackTitle(activity: WordsCollectionDataActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("PACK_TITLE_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPackEmoji(activity: WordsCollectionDataActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("PACK_EMOJI_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
}
