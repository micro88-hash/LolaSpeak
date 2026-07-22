package com.lolaspeak.lolaspeak.modules.phrasepacklist.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress

interface PhrasePackListActivityInput {
    fun close()
    fun displayPhrasePack(packId: Int)
    fun displayPhrasePacks(packs: List<PhrasePackListItem>)
    fun displayAchievement(achievement: AchievementItem)
    fun displayStreakDayCompleted(streakProgress: StreakProgress)
    fun displayPaywall()
    fun displayWinbackOffer()
    fun displayContentFilterPicker(contentFilterRequest: ContentFilterRequest)
    fun displayContentFilter(contentFilter: ContentFilter)
}
