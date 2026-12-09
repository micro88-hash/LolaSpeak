package com.lolaspeak.lolaspeak.modules.words.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface WordsRouterInput {
    fun openProfile()
    fun openAchievement(achievement: AchievementItem, isNew: Boolean)
    fun openStreakDayCompleted(streakProgress: StreakProgress)
    fun openPaywall(source: Source)
    fun openWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    )
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, useWordFromWidget: Boolean)
    fun openWordsPractice(
        launcher: ActivityResultLauncher<Intent>,
        wordsCollectionKind: WordsCollectionKind,
        selectedWords: List<Int>,
        difficulty: String,
        wordsCount: Int
    )
    fun openFiveStarRateModal()
    fun openFirstWordsFeedbackModal()
    fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, startPracticeAfter: Boolean)
    fun openDailyWordsWidgetModal()
    fun openWordsCollectionList()
    fun openWordsCollectionAdd()
    fun openLeaderboardResult(data: LeaderboardResultData)
    fun openGiftPurchaseScreen()
}
