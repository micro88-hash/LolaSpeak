package com.lolaspeak.lolaspeak.modules.watch.router

import android.content.Intent
import androidx.fragment.app.FragmentActivity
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
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class WatchRouter : WatchRouterInput {
    private var xi: ,
    fun WatchRouter(fragment: WeakReference<WatchFragment>): public {
        fragment = fragment
    }
    fun openPaywall(source: Source): Unit {
        val watchFragment: WatchFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (watchFragment != null ? watchFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }
    fun openWatchVideo(tipId: Int): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        val intent: Intent = Intent(watchFragment.getActivity(), (Class<?>) TipsActivity.class)
        intent.putExtra("TIP_ID_EXTRA", tipId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WATCH)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
        val activity: FragmentActivity = watchFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openWatchPack(watchPackId: Int): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        val intent: Intent = Intent(watchFragment.getActivity(), (Class<?>) WatchListActivity.class)
        intent.putExtra(WatchListActivity.WATCH_PACK_ID, watchPackId)
        val activity: FragmentActivity = watchFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openYoutubeVideo(youtubeVideo: YoutubeVideo): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        val intent: Intent = Intent(watchFragment.getActivity(), (Class<?>) YoutubeVideoActivity.class)
        intent.putExtra(YoutubeVideoActivity.VIDEO_ID_EXTRA, youtubeVideo.getVideoId())
        intent.putExtra(YoutubeVideoActivity.VIDEO_COVER_EXTRA, youtubeVideo.getImage())
        val activity: FragmentActivity = watchFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openYoutubePack(): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        val intent: Intent = Intent(watchFragment.getActivity(), (Class<?>) YoutubeListActivity.class)
        val activity: FragmentActivity = watchFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openRecent(): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        val intent: Intent = Intent(watchFragment.getActivity(), (Class<?>) RecentActivity.class)
        val activity: FragmentActivity = watchFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openInbox(): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        val intent: Intent = Intent(watchFragment.getActivity(), (Class<?>) InboxActivity.class)
        val activity: FragmentActivity = watchFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openAchievement(achievement: AchievementItem): Unit {
        FragmentActivity activity
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment == null || (activity = watchFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        activity.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        FragmentActivity activity
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment == null || (activity = watchFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        activity.startActivity(intent)
    }
    fun openLockedGiftContentHint(): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_gift_content_locked_glassy, R.string.screen_watch_modal_grow_your_streak, 0, 4, null).show(watchFragment.getParentFragmentManager(), LockedContentHint.TAG)
    }
    fun openProfile(): Unit {
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment != null) {
        val intent: Intent = Intent(watchFragment.getActivity(), (Class<?>) ProfileActivity.class)
        val activity: FragmentActivity = watchFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openLeaderboardResult(data: LeaderboardResultData): Unit {
        FragmentActivity activity
        val watchFragment: WatchFragment = fragment.get()
        if (watchFragment == null || (activity = watchFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) LeaderboardResultActivity.class)
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
        activity.startActivity(intent)
    }
    fun openGiftPurchaseScreen(): Unit {
        val watchFragment: WatchFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (watchFragment != null ? watchFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
