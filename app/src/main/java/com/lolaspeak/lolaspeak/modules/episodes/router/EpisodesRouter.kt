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

class EpisodesRouter(
    private val activity: WeakReference<EpisodesActivity>
) : EpisodesRouterInput {

    override fun goBack() {
        activity.get()?.finish()
    }

    override fun openEpisodeInfo(episodeId: Int) {
        val episodesActivity = activity.get() ?: return
        val intent = Intent(episodesActivity, EpisodeInfoActivity::class.java)
        intent.putExtra(EpisodeInfoActivity.EPISODE_ID_EXTRA, episodeId)
        intent.putExtra(EpisodeInfoActivity.ACTIVITY_SOURCE_EXTRA, Source.EPISODE_LIST)
        episodesActivity.startActivity(intent)
    }

    override fun openPaywall(source: Source, episodeName: String) {
        val episodesActivity = activity.get() ?: return
        val intent = Intent(episodesActivity, PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, source)
        intent.putExtra(PaywallActivity.EPISODE_NAME_EXTRA, episodeName)
        episodesActivity.startActivity(intent)
    }

    override fun openWinbackOffer(source: Source, episodeName: String) {
        val episodesActivity = activity.get() ?: return
        val intent = Intent(episodesActivity, WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, source)
        intent.putExtra(WinbackOfferActivity.EPISODE_NAME_EXTRA, episodeName)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        episodesActivity.startActivity(intent)
    }

    override fun openMoreAboutCourseActivity(courseData: CourseData) {
        val episodesActivity = activity.get() ?: return
        val intent = Intent(episodesActivity, MoreAboutCourseActivity::class.java)
        intent.putExtra(MoreAboutCourseActivity.COURSE_DATA_EXTRA, courseData)
        episodesActivity.startActivity(intent)
    }

    override fun openLoscarAward(loscarAwardItem: AchievementItem) {
        val episodesActivity = activity.get() ?: return
        val intent = Intent(episodesActivity, AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, loscarAwardItem)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false)
        episodesActivity.startActivity(intent)
    }
}
