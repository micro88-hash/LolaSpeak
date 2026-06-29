package com.lolaspeak.lolaspeak.modules.wordsreward

import android.app.Application
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractor
import com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking
import com.lolaspeak.lolaspeak.modules.wordsreward.presenter.WordsRewardPresenter
import com.lolaspeak.lolaspeak.modules.wordsreward.router.WordsRewardRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
object WordsRewardConfigurator {
    private var xi: ,
    private var wordsRewardRouter: WordsRewardRouter
    private var wordsRewardPresenter: WordsRewardPresenter
    private var application: Application
    private var application2: Application
    fun getWords(activity: WordsRewardActivity): List<Integer> {
        List<Integer> list
        val intArrayExtra: Array<Int> = activity.getIntent().getIntArrayExtra(WordsRewardActivity.WORDS_EXTRA)
        return (intArrayExtra == null || (list = toList(intArrayExtra)) == null) ? emptyList() : list
    }
    fun getCorrectAmount(activity: WordsRewardActivity): Int {
        return activity.getIntent().getIntExtra(WordsRewardActivity.CORRECT_AMOUNT_EXTRA, 0)
    }
    fun getExercisesAmount(activity: WordsRewardActivity): Int {
        return activity.getIntent().getIntExtra(WordsRewardActivity.EXERCISES_AMOUNT_EXTRA, 0)
    }
    fun getWordsLearnedBeforePractice(activity: WordsRewardActivity): Int {
        return activity.getIntent().getIntExtra(WordsRewardActivity.WORDS_LEARNED_BEFORE_PRACTICE_EXTRA, 0)
    }
    fun getWordsInProgressBeforePractice(activity: WordsRewardActivity): Int {
        return activity.getIntent().getIntExtra(WordsRewardActivity.WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA, 0)
    }
}
