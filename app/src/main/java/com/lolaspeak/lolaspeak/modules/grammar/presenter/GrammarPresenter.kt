package com.lolaspeak.lolaspeak.modules.grammar.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragmentInput
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarLevel
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
class GrammarPresenter : GrammarPresenterInput {
    private var k: ,
    fun GrammarPresenter(fragment: WeakReference<GrammarFragmentInput>): public {
        fragment = fragment
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayLoaderState(visible)
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayStreakDayCompleted(streakProgress)
    }
    fun presentAchievement(achievementItem: AchievementItem): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayAchievement(achievementItem)
    }
    fun presentLeaderboardResult(leaderboardResult: LeaderboardResultData): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayLeaderboardResult(leaderboardResult)
    }
    fun presentProfile(): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayProfile()
    }
    fun presentPaywall(source: Source): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayPaywall(source)
    }
    fun presentGrammarLevels(levels: List<GrammarLevel>, currentLevelIndex: Int): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayGrammarLevels(levels, currentLevelIndex)
    }
    fun presentLevelData(level: GrammarLevel): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayLevelData(level)
    }
    fun presentLevelTopics(topics: List<GrammarTopic>, expandedTopicIndex: Int, currentExerciseIndex: Int): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayLevelTopics(topics, expandedTopicIndex, currentExerciseIndex)
    }
    fun presentHeaderState(oldState: GrammarHeaderState, newState: GrammarHeaderState): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayHeaderState(oldState, newState)
    }
    fun presentSearchOpen(): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displaySearchOpen()
    }
    fun presentSearchClose(): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displaySearchClose()
    }
    fun presentSearchResult(searchItems: List<GrammarSearchItem>): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displaySearchResult(searchItems)
    }
    fun presentNoResultState(visible: Boolean): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayNoResultState(visible)
    }
    fun presentGrammarTheory(id: Int, programId: Int, exerciseSource: GrammarExerciseSource): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayGrammarTheory(id, programId, exerciseSource)
    }
    fun presentGrammarTopic(id: Int, programId: Int): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayGrammarTopic(id, programId)
    }
    fun presentGrammarSpeaking(id: Int, programId: Int): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayGrammarSpeaking(id, programId)
    }
    fun presentFeedbackModal(): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayFeedbackModal()
    }
    fun presentFirstLoadTooltip(): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayFirstLoadTooltip()
    }
    fun presentCurrentTopicBannerVisibility(visible: Boolean): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayCurrentTopicBannerVisibility(visible)
    }
    fun presentCurrentTopicBannerData(topic: GrammarTopic): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayCurrentTopicBannerData(topic)
    }
    fun presentGiftPurchaseScreen(): Unit {
        val grammarFragmentInput: GrammarFragmentInput = fragment.get()
        if (grammarFragmentInput != null) {
        grammarFragmentInput.displayGiftPurchaseScreen()
    }
}
