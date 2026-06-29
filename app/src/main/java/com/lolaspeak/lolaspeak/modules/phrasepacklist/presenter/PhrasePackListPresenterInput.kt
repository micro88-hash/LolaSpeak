package com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.util.List
interface PhrasePackListPresenterInput {

    fun close(): Unit
    fun presentAchievement(achievement: AchievementItem): Unit
    fun presentContentFilter(contentFilter: ContentFilter): Unit
    fun presentContentFilterPicker(contentFilterRequest: ContentFilterRequest): Unit
    fun presentPaywall(): Unit
    fun presentPhrasePack(packId: Int): Unit
    fun presentPhrasePacks(packs: List<PhrasePackListItem>): Unit
    fun presentStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun presentWinbackOffer(): Unit
}
