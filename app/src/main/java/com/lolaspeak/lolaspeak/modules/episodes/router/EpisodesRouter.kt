package com.lolaspeak.lolaspeak.modules.episodes.router

import android.content.Intent
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity.MoreAboutCourseActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class EpisodesRouter : EpisodesRouterInput {
    private var xi: ,
    fun EpisodesRouter(activity: WeakReference<EpisodesActivity>): public {
        activity = activity
    }
    fun goBack(): Unit {
        val episodesActivity: EpisodesActivity = activity.get()
        if (episodesActivity != null) {
        episodesActivity.finish()
    }
    fun openEpisodeInfo(episodeId: Int): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) EpisodeInfoActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.EPISODE_LIST)
        val episodesActivity: EpisodesActivity = activity.get()
        if (episodesActivity != null) {
        episodesActivity.startActivity(intent)
    }
    fun openPaywall(source: Source, episodeName: String): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        intent.putExtra("EPISODE_NAME_EXTRA", episodeName)
        val episodesActivity: EpisodesActivity = activity.get()
        if (episodesActivity != null) {
        episodesActivity.startActivity(intent)
    }
    fun openWinbackOffer(source: Source, episodeName: String): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", source)
        intent.putExtra("EPISODE_NAME_EXTRA", episodeName)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val episodesActivity: EpisodesActivity = activity.get()
        if (episodesActivity != null) {
        episodesActivity.startActivity(intent)
    }
    fun openMoreAboutCourseActivity(courseData: CourseData): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) MoreAboutCourseActivity.class)
        intent.putExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA, courseData)
        val episodesActivity: EpisodesActivity = activity.get()
        if (episodesActivity != null) {
        episodesActivity.startActivity(intent)
    }
    fun openLoscarAward(loscarAwardItem: AchievementItem): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, loscarAwardItem)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false)
        val episodesActivity: EpisodesActivity = activity.get()
        if (episodesActivity != null) {
        episodesActivity.startActivity(intent)
    }
}
