package com.lolaspeak.lolaspeak.modules.wordspractice

import com.lolaspeak.lolaspeak.Application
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
import java.lang.ref.WeakReference

object WordsPracticeConfigurator {
    fun configure(activity: WordsPracticeActivity) {
        val wordsPracticeRouter = WordsPracticeRouter(WeakReference(activity))
        val wordsPracticePresenter = WordsPracticePresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            WordsPracticeInteractor(
                wordsPracticePresenter,
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                WordsPracticeNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                Recognizer(activity, true),
                GrammarService(),
                RemoteConfigService(),
                getWordsCollectionKind(activity),
                getPackId(activity),
                getWords(activity),
                getDifficulty(activity),
                getWordsCount(activity),
                getJourneyItemId(activity),
                getJourneyWordsType(activity),
                getGrammarTopicId(activity),
                getGrammarProgramId(activity),
                getSource(activity),
            ),
            wordsPracticeRouter,
        )
    }

    private fun getWordsCollectionKind(activity: WordsPracticeActivity): WordsCollectionKind {
        return activity.intent.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA") as WordsCollectionKind
    }

    private fun getPackId(activity: WordsPracticeActivity): Int {
        return activity.intent.getIntExtra("PACK_ID_EXTRA", 0)
    }

    private fun getWords(activity: WordsPracticeActivity): List<Int> {
        return activity.intent.getIntArrayExtra("WORDS_TO_LEARN_EXTRA")?.toList() ?: emptyList()
    }

    private fun getDifficulty(activity: WordsPracticeActivity): String {
        return activity.intent.getStringExtra("DIFFICULTY_EXTRA") ?: ""
    }

    private fun getWordsCount(activity: WordsPracticeActivity): Int {
        return activity.intent.getIntExtra("WORDS_COUNT_EXTRA", 0)
    }

    private fun getJourneyItemId(activity: WordsPracticeActivity): Int {
        return activity.intent.getIntExtra("JOURNEY_ITEM_ID_EXTRA", 0)
    }

    private fun getJourneyWordsType(activity: WordsPracticeActivity): String {
        return activity.intent.getStringExtra(WordsPracticeActivity.JOURNEY_WORDS_TYPE_EXTRA) ?: ""
    }

    private fun getGrammarTopicId(activity: WordsPracticeActivity): Int {
        return activity.intent.getIntExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, 0)
    }

    private fun getGrammarProgramId(activity: WordsPracticeActivity): Int {
        return activity.intent.getIntExtra(WordsPracticeActivity.GRAMMAR_PROGRAM_ID_EXTRA, 0)
    }

    private fun getSource(activity: WordsPracticeActivity): Source {
        return activity.intent.getSerializableExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA) as Source
    }
}
