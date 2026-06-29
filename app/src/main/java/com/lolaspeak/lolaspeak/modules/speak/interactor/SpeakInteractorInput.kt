package com.lolaspeak.lolaspeak.modules.speak.interactor

import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import java.util.List
interface SpeakInteractorInput {

    fun onPromptItemClickedFromHeader(item: SearchPromptItem): Unit
    fun onResume(): Unit
    fun onStudyBuddyLanguageSelected(): Unit
    fun requestCourse(item: SpeakListItem): Unit
    fun requestCourseList(): Unit
    fun requestFreeSpeaking(item: SpeakListItem): Unit
    fun requestFreeSpeakingList(): Unit
    fun requestGiftPurchaseScreen(): Unit
    fun requestGrammarNextPractice(nextPractice: GrammarNextPractice): Unit
    fun requestLastGeneratedAiContent(): Unit
    fun requestPaywallFromBadge(): Unit
    fun requestPhrasePack(item: SpeakListItem): Unit
    fun requestPhrasePackList(): Unit
    fun requestPreviewImages(): Unit
    fun requestProfile(): Unit
    fun requestReadingChat(item: SpeakListItem): Unit
    fun requestReadingChats(): Unit
    fun requestSearchHistory(): Unit
    fun requestSelectedWordsPractice(wordsToLearnList: List<Integer>): Unit
    fun requestStudyBuddy(): Unit
}
