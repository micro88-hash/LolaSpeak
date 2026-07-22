package com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivityInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import java.lang.ref.WeakReference

class PhrasePackListPresenter(
    private val activity: WeakReference<PhrasePackListActivityInput>
) : PhrasePackListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentPhrasePack(packId: Int) {
        activity.get()?.displayPhrasePack(packId)
    }

    override fun presentPhrasePacks(packs: List<PhrasePackListItem>) {
        activity.get()?.displayPhrasePacks(packs)
    }

    override fun presentAchievement(achievement: AchievementItem) {
        activity.get()?.displayAchievement(achievement)
    }

    override fun presentStreakDayCompleted(streakProgress: StreakProgress) {
        activity.get()?.displayStreakDayCompleted(streakProgress)
    }

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun presentWinbackOffer() {
        activity.get()?.displayWinbackOffer()
    }

    override fun presentContentFilterPicker(contentFilterRequest: ContentFilterRequest) {
        activity.get()?.displayContentFilterPicker(contentFilterRequest)
    }

    override fun presentContentFilter(contentFilter: ContentFilter) {
        activity.get()?.displayContentFilter(contentFilter)
    }
}
