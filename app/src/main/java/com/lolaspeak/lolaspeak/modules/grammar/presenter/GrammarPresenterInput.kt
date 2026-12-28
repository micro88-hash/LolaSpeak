package com.lolaspeak.lolaspeak.modules.grammar.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface GrammarPresenterInput {

    fun presentLoaderState(visible: Boolean)
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentAchievement(achievementItem: AchievementItem)
    fun presentLeaderboardResult(leaderboardResult: LeaderboardResultData)
    fun presentProfile()
    fun presentPaywall(source: Source)
    fun presentGrammarLevels(levels: List<GrammarLevel>, currentLevelIndex: Int)
    fun presentLevelData(level: GrammarLevel)
    fun presentLevelTopics(
        topics: List<GrammarTopic>,
        expandedTopicIndex: Int,
        currentExerciseIndex: Int
    )
    fun presentHeaderState(oldState: GrammarHeaderState, newState: GrammarHeaderState)
    fun presentSearchOpen()
    fun presentSearchClose()
    fun presentSearchResult(searchItems: List<GrammarSearchItem>)
    fun presentNoResultState(visible: Boolean)
    fun presentGrammarTheory(id: Int, programId: Int, exerciseSource: GrammarExerciseSource)
    fun presentGrammarTopic(id: Int, programId: Int)
    fun presentGrammarSpeaking(id: Int, programId: Int)
    fun presentFeedbackModal()
    fun presentFirstLoadTooltip()
    fun presentCurrentTopicBannerVisibility(visible: Boolean)
    fun presentCurrentTopicBannerData(topic: GrammarTopic)
    fun presentGiftPurchaseScreen()
}
