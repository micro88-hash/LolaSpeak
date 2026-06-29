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
import java.util.List
interface GrammarPresenterInput {

    fun presentAchievement(achievementItem: AchievementItem): Unit
    fun presentCurrentTopicBannerData(topic: GrammarTopic): Unit
    fun presentCurrentTopicBannerVisibility(visible: Boolean): Unit
    fun presentFeedbackModal(): Unit
    fun presentFirstLoadTooltip(): Unit
    fun presentGiftPurchaseScreen(): Unit
    fun presentGrammarLevels(levels: List<GrammarLevel>, currentLevelIndex: Int): Unit
    fun presentGrammarSpeaking(id: Int, programId: Int): Unit
    fun presentGrammarTheory(id: Int, programId: Int, exerciseSource: GrammarExerciseSource): Unit
    fun presentGrammarTopic(id: Int, programId: Int): Unit
    fun presentHeaderState(oldState: GrammarHeaderState, newState: GrammarHeaderState): Unit
    fun presentLeaderboardResult(leaderboardResult: LeaderboardResultData): Unit
    fun presentLevelData(level: GrammarLevel): Unit
    fun presentLevelTopics(topics: List<GrammarTopic>, expandedTopicIndex: Int, currentExerciseIndex: Int): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentNoResultState(visible: Boolean): Unit
    fun presentPaywall(source: Source): Unit
    fun presentProfile(): Unit
    fun presentSearchClose(): Unit
    fun presentSearchOpen(): Unit
    fun presentSearchResult(searchItems: List<GrammarSearchItem>): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
}
