package com.lolaspeak.lolaspeak.modules.words.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack

interface WordsInteractorInput {
    fun onResume()
    fun setCanShowWidgetPicker(canShowWidgetPicker: Boolean)
    fun requestProfile()
    fun openAchievement(item: AchievementItem)
    fun wordsTimerFinished()
    fun requestWordsCountModal()
    fun requestWordsCount(selectedWordsCount: WordsCountItem)
    fun requestWordsBuiltInPack(item: WordsPack)
    fun requestWordsUserPack(item: WordsPack)
    fun requestLearnedWordsList()
    fun requestInProgressWordsList()
    fun requestWordsToLearn()
    fun requestWordsToLearnAfterTest()
    fun requestAlreadyLearnedWordsPractice()
    fun requestSelectedWordsPractice(selectedWords: List<Int>, launchedFromWidget: Boolean)
    fun requestFeedback(words: List<Int>?)
    fun showFeedback()
    fun sendFiveStarRateResult(result: Int)
    fun sendFiveStarRateSkip()
    fun requestVocabularyTest(startPracticeAfter: Boolean)
    fun closeVocabularyTestInvitation()
    fun trackDailyWordsWidgetModalResult(result: Boolean)
    fun requestWordsCollectionList()
    fun requestWordsCollectionAdd()
    fun requestPaywallFromBadge()
    fun requestGiftPurchaseScreen()
}
