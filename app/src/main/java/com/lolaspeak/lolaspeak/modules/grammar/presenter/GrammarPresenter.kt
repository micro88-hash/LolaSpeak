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
import java.lang.ref.WeakReference

class GrammarPresenter(
    private val fragment: WeakReference<GrammarFragmentInput>
) : GrammarPresenterInput {

    override fun presentLoaderState(visible: Boolean) {
        fragment.get()?.displayLoaderState(visible)
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        fragment.get()?.displayStreakDayCompleted(streakProgress)
    }

    override fun presentAchievement(achievementItem: AchievementItem) {
        fragment.get()?.displayAchievement(achievementItem)
    }

    override fun presentLeaderboardResult(leaderboardResult: LeaderboardResultData) {
        fragment.get()?.displayLeaderboardResult(leaderboardResult)
    }

    override fun presentProfile() {
        fragment.get()?.displayProfile()
    }

    override fun presentPaywall(source: Source) {
        fragment.get()?.displayPaywall(source)
    }

    override fun presentGrammarLevels(levels: List<GrammarLevel>, currentLevelIndex: Int) {
        fragment.get()?.displayGrammarLevels(levels, currentLevelIndex)
    }

    override fun presentLevelData(level: GrammarLevel) {
        fragment.get()?.displayLevelData(level)
    }

    override fun presentLevelTopics(
        topics: List<GrammarTopic>,
        expandedTopicIndex: Int,
        currentExerciseIndex: Int
    ) {
        fragment.get()?.displayLevelTopics(topics, expandedTopicIndex, currentExerciseIndex)
    }

    override fun presentHeaderState(oldState: GrammarHeaderState, newState: GrammarHeaderState) {
        fragment.get()?.displayHeaderState(oldState, newState)
    }

    override fun presentSearchOpen() {
        fragment.get()?.displaySearchOpen()
    }

    override fun presentSearchClose() {
        fragment.get()?.displaySearchClose()
    }

    override fun presentSearchResult(searchItems: List<GrammarSearchItem>) {
        fragment.get()?.displaySearchResult(searchItems)
    }

    override fun presentNoResultState(visible: Boolean) {
        fragment.get()?.displayNoResultState(visible)
    }

    override fun presentGrammarTheory(id: Int, programId: Int, exerciseSource: GrammarExerciseSource) {
        fragment.get()?.displayGrammarTheory(id, programId, exerciseSource)
    }

    override fun presentGrammarTopic(id: Int, programId: Int) {
        fragment.get()?.displayGrammarTopic(id, programId)
    }

    override fun presentGrammarSpeaking(id: Int, programId: Int) {
        fragment.get()?.displayGrammarSpeaking(id, programId)
    }

    override fun presentFeedbackModal() {
        fragment.get()?.displayFeedbackModal()
    }

    override fun presentFirstLoadTooltip() {
        fragment.get()?.displayFirstLoadTooltip()
    }

    override fun presentCurrentTopicBannerVisibility(visible: Boolean) {
        fragment.get()?.displayCurrentTopicBannerVisibility(visible)
    }

    override fun presentCurrentTopicBannerData(topic: GrammarTopic) {
        fragment.get()?.displayCurrentTopicBannerData(topic)
    }

    override fun presentGiftPurchaseScreen() {
        fragment.get()?.displayGiftPurchaseScreen()
    }
}
