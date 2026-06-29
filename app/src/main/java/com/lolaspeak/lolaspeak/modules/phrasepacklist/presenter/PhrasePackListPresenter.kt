package com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference
import java.util.List
class PhrasePackListPresenter : PhrasePackListPresenterInput {
    private var xi: ,
    fun PhrasePackListPresenter(activity: WeakReference<PhrasePackListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.close()
    }
    fun presentPhrasePack(packId: Int): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayPhrasePack(packId)
    }
    fun presentPhrasePacks(packs: List<PhrasePackListItem>): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayPhrasePacks(packs)
    }
    fun presentAchievement(achievement: AchievementItem): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayAchievement(achievement)
    }
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayStreakDayCompleted(streakProgress)
    }
    fun presentPaywall(): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayPaywall()
    }
    fun presentWinbackOffer(): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayWinbackOffer()
    }
    fun presentContentFilterPicker(contentFilterRequest: ContentFilterRequest): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayContentFilterPicker(contentFilterRequest)
    }
    fun presentContentFilter(contentFilter: ContentFilter): Unit {
        val phrasePackListActivityInput: PhrasePackListActivityInput = activity.get()
        if (phrasePackListActivityInput != null) {
        phrasePackListActivityInput.displayContentFilter(contentFilter)
    }
}
