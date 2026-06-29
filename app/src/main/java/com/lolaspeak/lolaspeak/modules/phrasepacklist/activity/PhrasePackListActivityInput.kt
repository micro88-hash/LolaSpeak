package com.lolaspeak.lolaspeak.modules.phrasepacklist.activity

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.util.List
interface PhrasePackListActivityInput {

    fun close(): Unit
    fun displayAchievement(achievement: AchievementItem): Unit
    fun displayContentFilter(contentFilter: ContentFilter): Unit
    fun displayContentFilterPicker(contentFilterRequest: ContentFilterRequest): Unit
    fun displayPaywall(): Unit
    fun displayPhrasePack(packId: Int): Unit
    fun displayPhrasePacks(packs: List<PhrasePackListItem>): Unit
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit
    fun displayWinbackOffer(): Unit
}
