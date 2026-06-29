package com.lolaspeak.lolaspeak.modules.words.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import java.util.List
interface WordsInteractorInput {

    fun closeVocabularyTestInvitation(): Unit
    fun onResume(): Unit
    fun openAchievement(item: AchievementItem): Unit
    fun requestAlreadyLearnedWordsPractice(): Unit
    fun requestFeedback(words: List<Integer>): Unit
    fun requestGiftPurchaseScreen(): Unit
    fun requestInProgressWordsList(): Unit
    fun requestLearnedWordsList(): Unit
    fun requestPaywallFromBadge(): Unit
    fun requestProfile(): Unit
    fun requestSelectedWordsPractice(selectedWords: List<Integer>, launchedFromWidget: Boolean): Unit
    fun requestVocabularyTest(startPracticeAfter: Boolean): Unit
    fun requestWordsBuiltInPack(item: WordsPack): Unit
    fun requestWordsCollectionAdd(): Unit
    fun requestWordsCollectionList(): Unit
    fun requestWordsCount(selectedWordsCount: WordsCountItem): Unit
    fun requestWordsCountModal(): Unit
    fun requestWordsToLearn(): Unit
    fun requestWordsToLearnAfterTest(): Unit
    fun requestWordsUserPack(item: WordsPack): Unit
    fun sendFiveStarRateResult(result: Int): Unit
    fun sendFiveStarRateSkip(): Unit
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean): Unit
    fun showFeedback(): Unit
    fun trackDailyWordsWidgetModalResult(result: Boolean): Unit
    fun wordsTimerFinished(): Unit
}
