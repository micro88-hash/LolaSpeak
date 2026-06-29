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
class PhrasePackListRouter : PhrasePackListRouterInput {
    private var xi: ,
    fun PhrasePackListRouter(activity: WeakReference<PhrasePackListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val phrasePackListActivity: PhrasePackListActivity = activity.get()
        if (phrasePackListActivity != null) {
        phrasePackListActivity.finish()
    }
    fun openPhrasePack(packId: Int): Unit {
        val phrasePackListActivity: PhrasePackListActivity = activity.get()
        if (phrasePackListActivity != null) {
        val intent: Intent = Intent(phrasePackListActivity, (Class<?>) PronunciationActivity.class)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PHRASE_PACK_LIST)
        phrasePackListActivity.startActivity(intent)
    }
    fun openAchievement(achievement: AchievementItem): Unit {
        val phrasePackListActivity: PhrasePackListActivity = activity.get()
        if (phrasePackListActivity != null) {
        val intent: Intent = Intent(phrasePackListActivity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        phrasePackListActivity.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val phrasePackListActivity: PhrasePackListActivity = activity.get()
        if (phrasePackListActivity != null) {
        val intent: Intent = Intent(phrasePackListActivity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        phrasePackListActivity.startActivity(intent)
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PHRASE_PACK_LIST)
        val phrasePackListActivity: PhrasePackListActivity = activity.get()
        if (phrasePackListActivity != null) {
        phrasePackListActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PHRASE_PACK_LIST)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val phrasePackListActivity: PhrasePackListActivity = activity.get()
        if (phrasePackListActivity != null) {
        phrasePackListActivity.startActivity(intent)
    }
    fun openContentFilterPicker(launcher: ActivityResultLauncher<ContentFilterRequest>, request: ContentFilterRequest): Unit {
        launcher.launch(request)
    }
}
