package com.lolaspeak.lolaspeak.modules.grammar.interactor

import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarHeaderState
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarSearchItem
import com.lolaspeak.lolaspeak.modules.grammar.model.GrammarTopic
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource

interface GrammarInteractorInput {

    fun collapseExpandedHeader(): Unit
    fun onExerciseClicked(topic: GrammarTopic, exercise: GrammarExercise, exerciseSource: GrammarExerciseSource): Unit
    fun onExpandedTopicVisibilityChanged(shouldShowBanner: Boolean): Unit
    fun onPause(): Unit
    fun onResume(): Unit
    fun onSearchTopicClicked(item: GrammarSearchItem): Unit
    fun onTopicClicked(position: Int): Unit
    fun requestGiftPurchaseScreen(): Unit
    fun requestHeaderState(state: GrammarHeaderState): Unit
    fun requestLevel(position: Int): Unit
    fun requestPaywallFromBadge(): Unit
    fun requestProfile(): Unit
    fun requestSearchClose(): Unit
    fun requestSearchOpen(): Unit
    fun searchTextChanged(text: String): Unit
    fun setNextPractice(nextPractice: GrammarNextPractice): Unit
}
