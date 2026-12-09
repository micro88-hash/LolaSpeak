package com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface PhrasePackListPresenterInput {
    fun close()
    fun presentPhrasePack(packId: Int)
    fun presentPhrasePacks(packs: List<PhrasePackListItem>)
    fun presentAchievement(achievement: AchievementItem)
    fun presentStreakDayCompleted(streakProgress: StreakProgress)
    fun presentPaywall()
    fun presentWinbackOffer()
    fun presentContentFilterPicker(contentFilterRequest: ContentFilterRequest)
    fun presentContentFilter(contentFilter: ContentFilter)
}
