package com.lolaspeak.lolaspeak.modules.wordslist

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity
import com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractor
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking
import com.lolaspeak.lolaspeak.modules.wordslist.presenter.WordsListPresenter
import com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object WordsListConfigurator {

    fun configure(activity: WordsListActivity) {
        val wordsListRouter = WordsListRouter(WeakReference(activity))
        val wordsListPresenter = WordsListPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            WordsListInteractor(
                wordsListPresenter,
                WordsListNetworking(NetworkApi.INSTANCE.service),
                PaywallService(NetworkApi.INSTANCE.service),
                LeaderboardMyXpService(
                    WeakReference(activity),
                    LeaderboardNetworking(NetworkApi.INSTANCE.service)
                ),
                application.localStorage,
                application.mixpanelAnalytics,
                getSource(activity),
                getWordsCollectionKind(activity),
                getPackId(activity),
                getPackTitle(activity),
                getPackIcon(activity),
                getPackEmoji(activity),
                getDifficulty(activity),
                getWordsCount(activity)
            ),
            wordsListRouter
        )
    }

    private fun getSource(activity: WordsListActivity): Source {
        return activity.intent.getSerializableExtra(WordsListActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }

    private fun getWordsCollectionKind(activity: WordsListActivity): WordsCollectionKind {
        return activity.intent.getSerializableExtra(WordsListActivity.WORDS_COLLECTION_KIND_EXTRA) as WordsCollectionKind
    }

    private fun getPackId(activity: WordsListActivity): Int {
        return activity.intent.getIntExtra(WordsListActivity.PACK_ID_EXTRA, 0)
    }

    private fun getPackTitle(activity: WordsListActivity): String {
        return activity.intent.getStringExtra(WordsListActivity.PACK_TITLE_EXTRA) ?: ""
    }

    private fun getPackIcon(activity: WordsListActivity): String {
        return activity.intent.getStringExtra(WordsListActivity.PACK_ICON_EXTRA) ?: ""
    }

    private fun getPackEmoji(activity: WordsListActivity): String {
        return activity.intent.getStringExtra(WordsListActivity.PACK_EMOJI_EXTRA) ?: ""
    }

    private fun getDifficulty(activity: WordsListActivity): String {
        return activity.intent.getStringExtra(WordsListActivity.DIFFICULTY_EXTRA) ?: ""
    }

    private fun getWordsCount(activity: WordsListActivity): Int {
        return activity.intent.getIntExtra(WordsListActivity.WORDS_COUNT_EXTRA, 0)
    }
}
