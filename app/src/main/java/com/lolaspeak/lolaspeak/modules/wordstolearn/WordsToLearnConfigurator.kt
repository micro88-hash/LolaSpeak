package com.lolaspeak.lolaspeak.modules.wordstolearn

import android.app.Application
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
    private var xi: ,
    private var wordsToLearnRouter: WordsToLearnRouter
    private var wordsToLearnPresenter: WordsToLearnPresenter
    private var application: Application
    private var application2: Application
    fun getJourneyItemId(activity: WordsToLearnActivity): Int {
        return activity.getIntent().getIntExtra("JOURNEY_ITEM_ID_EXTRA", 0)
    }
    fun getIaContentId(activity: WordsToLearnActivity): Int {
        return activity.getIntent().getIntExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, 0)
    }
    fun getUseWordFromWidget(activity: WordsToLearnActivity): Boolean {
        return activity.getIntent().getBooleanExtra(WordsToLearnActivity.USE_WORD_FROM_WIDGET_EXTRA, false)
    }
}
