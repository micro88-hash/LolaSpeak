package com.lolaspeak.lolaspeak.modules.grammar.fragment

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

interface GrammarFragmentInput {

    fun displayLoaderState(visible: Boolean): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displayAchievement(achievementItem: AchievementItem): Unit
    fun displayLeaderboardResult(leaderboardResult: LeaderboardResultData): Unit
    fun displayProfile(): Unit
    fun displayPaywall(source: Source): Unit
    fun displayGrammarLevels(levels: List<GrammarLevel>, currentLevelIndex: Int): Unit
    fun displayLevelData(level: GrammarLevel): Unit
    fun displayLevelTopics(topics: List<GrammarTopic>, expandedTopicIndex: Int, currentExerciseIndex: Int): Unit
    fun displayHeaderState(oldState: GrammarHeaderState, newState: GrammarHeaderState): Unit
    fun displaySearchOpen(): Unit
    fun displaySearchClose(): Unit
    fun displaySearchResult(searchItems: List<GrammarSearchItem>): Unit
    fun displayNoResultState(visible: Boolean): Unit
    fun displayGrammarTheory(id: Int, programId: Int, exerciseSource: GrammarExerciseSource): Unit
    fun displayGrammarTopic(id: Int, programId: Int): Unit
    fun displayGrammarSpeaking(id: Int, programId: Int): Unit
    fun displayFeedbackModal(): Unit
    fun displayFirstLoadTooltip(): Unit
    fun displayCurrentTopicBannerVisibility(visible: Boolean): Unit
    fun displayCurrentTopicBannerData(topic: GrammarTopic): Unit
    fun displayGiftPurchaseScreen(): Unit
}
