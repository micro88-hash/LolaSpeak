package com.lolaspeak.lolaspeak.modules.watch.router

import android.content.Intent
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.recent.activity.RecentActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.watch.fragment.WatchFragment
import com.lolaspeak.lolaspeak.modules.watchlist.activity.WatchListActivity
import com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity
import com.lolaspeak.lolaspeak.modules.youtubevideo.activity.YoutubeVideoActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class WatchRouter(
    private val fragment: WeakReference<WatchFragment>
) : WatchRouterInput {

    override fun openPaywall(source: Source) {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }

    override fun openWatchVideo(tipId: Int) {
        val watchFragment = fragment.get() ?: return
        val intent = Intent(watchFragment.activity, TipsActivity::class.java)
        intent.putExtra(TipsActivity.TIP_ID_EXTRA, tipId)
        intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.WATCH)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
        watchFragment.activity?.startActivity(intent)
    }

    override fun openWatchPack(watchPackId: Int) {
        val watchFragment = fragment.get() ?: return
        val intent = Intent(watchFragment.activity, WatchListActivity::class.java)
        intent.putExtra(WatchListActivity.WATCH_PACK_ID, watchPackId)
        watchFragment.activity?.startActivity(intent)
    }

    override fun openYoutubeVideo(youtubeVideo: YoutubeVideo) {
        val watchFragment = fragment.get() ?: return
        val intent = Intent(watchFragment.activity, YoutubeVideoActivity::class.java)
        intent.putExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA, youtubeVideo.videoId)
        intent.putExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA, youtubeVideo.image)
        watchFragment.activity?.startActivity(intent)
    }

    override fun openYoutubePack() {
        val watchFragment = fragment.get() ?: return
        val intent = Intent(watchFragment.activity, YoutubeListActivity::class.java)
        watchFragment.activity?.startActivity(intent)
    }

    override fun openRecent() {
        val watchFragment = fragment.get() ?: return
        val intent = Intent(watchFragment.activity, RecentActivity::class.java)
        watchFragment.activity?.startActivity(intent)
    }

    override fun openInbox() {
        val watchFragment = fragment.get() ?: return
        val intent = Intent(watchFragment.activity, InboxActivity::class.java)
        watchFragment.activity?.startActivity(intent)
    }

    override fun openAchievement(achievement: AchievementItem) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        activity.startActivity(intent)
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, StreakDayCompletedActivity::class.java)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        activity.startActivity(intent)
    }

    override fun openLockedGiftContentHint() {
        val watchFragment = fragment.get() ?: return
        LockedContentHint.newInstance(
            R.drawable.ic_gift_content_locked_glassy,
            R.string.screen_watch_modal_grow_your_streak
        ).show(watchFragment.parentFragmentManager, LockedContentHint.TAG)
    }

    override fun openProfile() {
        val watchFragment = fragment.get() ?: return
        val intent = Intent(watchFragment.activity, ProfileActivity::class.java)
        watchFragment.activity?.startActivity(intent)
    }

    override fun openLeaderboardResult(data: LeaderboardResultData) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, LeaderboardResultActivity::class.java)
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
        activity.startActivity(intent)
    }

    override fun openGiftPurchaseScreen() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
