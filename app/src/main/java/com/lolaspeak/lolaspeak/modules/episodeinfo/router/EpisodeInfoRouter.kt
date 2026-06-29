package com.lolaspeak.lolaspeak.modules.episodeinfo.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class EpisodeInfoRouter : EpisodeInfoRouterInput {
    private var xi: ,
    fun EpisodeInfoRouter(activity: WeakReference<EpisodeInfoActivity>): public {
        activity = activity
    }
    fun openPractice(episodeId: Int, source: Source): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PracticeActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, false)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        episodeInfoActivity.startActivity(intent)
    }
    fun openTips(episodeId: Int): Unit {
        if (activity.get() == null) {
        return
        val intent: Intent = Intent(activity.get(), (Class<?>) TipsActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.EPISODE_TIPS)
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        episodeInfoActivity.startActivity(intent)
    }
    fun openOscar(episodeId: Int): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PracticeActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, true)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        episodeInfoActivity.startActivity(intent)
    }
    fun openReview(episode: EpisodeInfoData): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) ReviewActivity.class)
        intent.putExtra(ReviewActivity.EPISODE_EXTRA, episode)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        intent.putExtra(ReviewActivity.EPISODE_MODE_EXTRA, EpisodeMode.UNKNOWN)
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        episodeInfoActivity.startActivity(intent)
    }
    fun close(): Unit {
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        episodeInfoActivity.finish()
    }
    fun openPronunciation(episodeId: Int): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PronunciationActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_INFO)
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        episodeInfoActivity.startActivity(intent)
    }
    fun openAchievement(item: AchievementItem): Unit {
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        val intent: Intent = Intent(episodeInfoActivity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        episodeInfoActivity.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        val intent: Intent = Intent(episodeInfoActivity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        episodeInfoActivity.startActivity(intent)
    }
    fun openFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit {
        val episodeInfoActivity: EpisodeInfoActivity = activity.get()
        if (episodeInfoActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, dialogKind, Integer.valueOf(episodeId), Integer.valueOf(courseId), null, null, null, null, null, null, null, null, null, 4088, null).show(episodeInfoActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
}
