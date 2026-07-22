package com.lolaspeak.lolaspeak.modules.speak.interactor

import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice

interface SpeakInteractorInput {

    fun requestPreviewImages(): Unit
    fun onResume(): Unit
    fun requestCourse(item: SpeakListItem): Unit
    fun requestFreeSpeaking(item: SpeakListItem): Unit
    fun requestReadingChat(item: SpeakListItem): Unit
    fun requestPhrasePack(item: SpeakListItem): Unit
    fun requestProfile(): Unit
    fun requestCourseList(): Unit
    fun requestPhrasePackList(): Unit
    fun requestFreeSpeakingList(): Unit
    fun requestReadingChats(): Unit
    fun requestLastGeneratedAiContent(): Unit
    fun requestSelectedWordsPractice(wordsToLearnList: List<Int>): Unit
    fun requestGrammarNextPractice(nextPractice: GrammarNextPractice): Unit
    fun onPromptItemClickedFromHeader(item: SearchPromptItem): Unit
    fun requestStudyBuddy(): Unit
    fun onStudyBuddyLanguageSelected(): Unit
    fun requestSearchHistory(): Unit
    fun requestPaywallFromBadge(): Unit
    fun requestGiftPurchaseScreen(): Unit
}
