package com.lolaspeak.lolaspeak.modules.wordspractice

import android.app.Application
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractor
import com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking
import com.lolaspeak.lolaspeak.modules.wordspractice.presenter.WordsPracticePresenter
import com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammar.GrammarService
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService
import java.io.Serializable
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
object WordsPracticeConfigurator {
    private var xi: ,
    private var wordsPracticeRouter: WordsPracticeRouter
    private var wordsPracticePresenter: WordsPracticePresenter
    private var application: Application
    private var application2: Application
    fun getWordsCollectionKind(activity: WordsPracticeActivity): WordsCollectionKind {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind")
        return (WordsCollectionKind) serializableExtra
    }
    fun getPackId(activity: WordsPracticeActivity): Int {
        return activity.getIntent().getIntExtra("PACK_ID_EXTRA", 0)
    }
    fun getWords(activity: WordsPracticeActivity): List<Integer> {
        List<Integer> list
        val intArrayExtra: Array<Int> = activity.getIntent().getIntArrayExtra("WORDS_TO_LEARN_EXTRA")
        return (intArrayExtra == null || (list = toList(intArrayExtra)) == null) ? emptyList() : list
    }
    fun getDifficulty(activity: WordsPracticeActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("DIFFICULTY_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getWordsCount(activity: WordsPracticeActivity): Int {
        return activity.getIntent().getIntExtra("WORDS_COUNT_EXTRA", 0)
    }
    fun getJourneyItemId(activity: WordsPracticeActivity): Int {
        return activity.getIntent().getIntExtra("JOURNEY_ITEM_ID_EXTRA", 0)
    }
    fun getJourneyWordsType(activity: WordsPracticeActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(WordsPracticeActivity.JOURNEY_WORDS_TYPE_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getGrammarTopicId(activity: WordsPracticeActivity): Int {
        return activity.getIntent().getIntExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, 0)
    }
    fun getGrammarProgramId(activity: WordsPracticeActivity): Int {
        return activity.getIntent().getIntExtra("GRAMMAR_PROGRAM_ID_EXTRA", 0)
    }
    fun getSource(activity: WordsPracticeActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
