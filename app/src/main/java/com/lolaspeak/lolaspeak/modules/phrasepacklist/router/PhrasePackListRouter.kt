package com.lolaspeak.lolaspeak.modules.phrasepacklist.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class PhrasePackListRouter(
    private val activity: WeakReference<PhrasePackListActivity>
) : PhrasePackListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openPhrasePack(packId: Int) {
        val phrasePackListActivity = activity.get() ?: return
        val intent = Intent(phrasePackListActivity, PronunciationActivity::class.java)
        intent.putExtra(PronunciationActivity.PACK_ID_EXTRA, packId)
        intent.putExtra(PronunciationActivity.ACTIVITY_SOURCE_EXTRA, Source.PHRASE_PACK_LIST)
        phrasePackListActivity.startActivity(intent)
    }

    override fun openAchievement(achievement: AchievementItem) {
        val phrasePackListActivity = activity.get() ?: return
        val intent = Intent(phrasePackListActivity, AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        phrasePackListActivity.startActivity(intent)
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        val phrasePackListActivity = activity.get() ?: return
        val intent = Intent(phrasePackListActivity, StreakDayCompletedActivity::class.java)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        phrasePackListActivity.startActivity(intent)
    }

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.PHRASE_PACK_LIST)
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.PHRASE_PACK_LIST)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        activity.get()?.startActivity(intent)
    }

    override fun openContentFilterPicker(
        launcher: ActivityResultLauncher<ContentFilterRequest>,
        request: ContentFilterRequest
    ) {
        launcher.launch(request)
    }
}
