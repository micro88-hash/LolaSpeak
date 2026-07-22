package com.lolaspeak.lolaspeak.modules.wordsreward

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor
import com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking
import com.lolaspeak.lolaspeak.modules.wordsreward.presenter.WordsRewardPresenter
import com.lolaspeak.lolaspeak.modules.wordsreward.router.WordsRewardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object WordsRewardConfigurator {

    fun configure(activity: WordsRewardActivity) {
        val router = WordsRewardRouter(WeakReference(activity))
        val presenter = WordsRewardPresenter(WeakReference(activity))
        val application = activity.application as Application
        val interactor = WordsRewardInteractor(
            presenter,
            WordsRewardNetworking(NetworkApi.INSTANCE.service),
            application.localStorage,
            application.mixpanelAnalytics,
            getWords(activity),
            getCorrectAmount(activity),
            getExercisesAmount(activity),
            getWordsLearnedBeforePractice(activity),
            getWordsInProgressBeforePractice(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getWords(activity: WordsRewardActivity): List<Int> {
        return activity.intent.getIntArrayExtra(WordsRewardActivity.WORDS_EXTRA)?.toList() ?: emptyList()
    }

    private fun getCorrectAmount(activity: WordsRewardActivity): Int {
        return activity.intent.getIntExtra(WordsRewardActivity.CORRECT_AMOUNT_EXTRA, 0)
    }

    private fun getExercisesAmount(activity: WordsRewardActivity): Int {
        return activity.intent.getIntExtra(WordsRewardActivity.EXERCISES_AMOUNT_EXTRA, 0)
    }

    private fun getWordsLearnedBeforePractice(activity: WordsRewardActivity): Int {
        return activity.intent.getIntExtra(WordsRewardActivity.WORDS_LEARNED_BEFORE_PRACTICE_EXTRA, 0)
    }

    private fun getWordsInProgressBeforePractice(activity: WordsRewardActivity): Int {
        return activity.intent.getIntExtra(WordsRewardActivity.WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA, 0)
    }
}
