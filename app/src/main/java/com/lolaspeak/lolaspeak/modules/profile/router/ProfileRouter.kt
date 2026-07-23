package com.lolaspeak.lolaspeak.modules.profile.router

import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class ProfileRouter(
    private val activity: WeakReference<ProfileActivity>
) : ProfileRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openSettings() {
        val profileActivity = activity.get() ?: return
        val intent = Intent(profileActivity, SettingsActivity::class.java)
        intent.putExtra(SettingsActivity.MENU_TYPE_EXTRA, SettingsMenuType.LOLA_SPEAK)
        profileActivity.startActivity(intent)
    }

    override fun openCourse(id: Int) {
        val profileActivity = activity.get() ?: return
        val intent = Intent(profileActivity, EpisodesActivity::class.java)
        intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id)
        profileActivity.startActivity(intent)
    }

    override fun openAchievement(item: AchievementItem, isNew: Boolean) {
        val profileActivity = activity.get() ?: return
        val intent = Intent(profileActivity, AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew)
        profileActivity.startActivity(intent)
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        val profileActivity = activity.get() ?: return
        val intent = Intent(profileActivity, StreakDayCompletedActivity::class.java)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        profileActivity.startActivity(intent)
    }

    override fun openShareStreak(streakCount: Int) {
        val profileActivity = activity.get() ?: return
        val intent = Intent(profileActivity, ShareImageActivity::class.java)
        intent.putExtra(ShareImageActivity.STREAK_COUNT_EXTRA, streakCount.toString())
        profileActivity.startActivity(intent)
    }

    override fun openIconChangeModal(lastAvailableIconNumber: Int) {
        val profileActivity = activity.get() ?: return
        AppIconSelectorFragment.newInstance(lastAvailableIconNumber)
            .show(profileActivity.supportFragmentManager, AppIconSelectorFragment.TAG)
    }

    override fun openLeaderboard() {
        val profileActivity = activity.get() ?: return
        profileActivity.startActivity(Intent(profileActivity, LeaderboardActivity::class.java))
    }

    override fun openCompetitionStart() {
        val profileActivity = activity.get() ?: return
        val intent = Intent(profileActivity, LeaderboardUserActivity::class.java)
        intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false)
        profileActivity.startActivity(intent)
    }

    override fun openLeaderboardUserEdit(avatar: String, username: String) {
        val profileActivity = activity.get() ?: return
        val intent = Intent(profileActivity, LeaderboardUserActivity::class.java)
        intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, true)
        intent.putExtra(LeaderboardUserActivity.AVATAR_URL_EXTRA, avatar)
        intent.putExtra(LeaderboardUserActivity.USERNAME_EXTRA, username)
        profileActivity.startActivity(intent)
    }

    override fun openMainActivity(fromLogout: Boolean) {
        val profileActivity = activity.get() ?: return
        profileActivity.finishAffinity()
        try {
            val launchIntent = profileActivity.packageManager
                ?.getLaunchIntentForPackage(profileActivity.packageName)
            if (launchIntent != null) {
                launchIntent.putExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, fromLogout)
                profileActivity.startActivity(launchIntent)
            }
        } catch (_: Exception) {
        }
    }

    override fun openHallOfFame() {
        val profileActivity = activity.get() ?: return
        profileActivity.startActivity(Intent(profileActivity, HallOfFameActivity::class.java))
    }

    override fun openYoutube() {
        val profileActivity = activity.get() ?: return
        try {
            profileActivity.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/@LolaSpeak"))
            )
        } catch (_: Exception) {
        }
    }

    override fun openTiktok() {
        val profileActivity = activity.get() ?: return
        try {
            profileActivity.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse("https://www.tiktok.com/@lola_englishspeak"))
            )
        } catch (_: Exception) {
        }
    }

    override fun openFacebook() {
        val profileActivity = activity.get() ?: return
        try {
            profileActivity.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/lolaspeakfb"))
            )
        } catch (_: Exception) {
        }
    }

    override fun openInstagram() {
        val profileActivity = activity.get() ?: return
        try {
            profileActivity.startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/lola_speak"))
            )
        } catch (_: Exception) {
        }
    }

    override fun openPaywall() {
        val intent = Intent(activity.get(), PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.PROFILE)
        activity.get()?.startActivity(intent)
    }

    override fun openWinbackOffer() {
        val intent = Intent(activity.get(), WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.PROFILE)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        activity.get()?.startActivity(intent)
    }
}
