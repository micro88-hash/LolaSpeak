package com.lolaspeak.lolaspeak.modules.wordslist

import android.app.Application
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
import java.io.Serializable
import java.lang.ref.WeakReference
object WordsListConfigurator {
    private var xi: ,
    private var wordsListRouter: WordsListRouter
    private var wordsListPresenter: WordsListPresenter
    private var application: Application
    private var application2: Application
    fun getSource(activity: WordsListActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
    fun getWordsCollectionKind(activity: WordsListActivity): WordsCollectionKind {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind")
        return (WordsCollectionKind) serializableExtra
    }
    fun getPackId(activity: WordsListActivity): Int {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0)
    }
    fun getPackTitle(activity: WordsListActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("PACK_TITLE_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPackIcon(activity: WordsListActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(WordsListActivity.PACK_ICON_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPackEmoji(activity: WordsListActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("PACK_EMOJI_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getDifficulty(activity: WordsListActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("DIFFICULTY_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getWordsCount(activity: WordsListActivity): Int {
        return activity.getIntent().getIntExtra("WORDS_COUNT_EXTRA", 0)
    }
}
