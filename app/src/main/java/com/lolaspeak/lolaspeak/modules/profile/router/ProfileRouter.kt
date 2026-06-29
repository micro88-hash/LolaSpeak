package com.lolaspeak.lolaspeak.modules.profile.router

import android.content.Intent
import android.content.pm.PackageManager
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
import io.sentry.protocol.User
import java.lang.ref.WeakReference
class ProfileRouter : ProfileRouterInput {
    private var xi: ,
    fun ProfileRouter(activity: WeakReference<ProfileActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        profileActivity.finish()
    }
    fun openSettings(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        val intent: Intent = Intent(profileActivity, (Class<?>) SettingsActivity.class)
        intent.putExtra(SettingsActivity.MENU_TYPE_EXTRA, SettingsMenuType.LOLA_SPEAK)
        profileActivity.startActivity(intent)
    }
    fun openCourse(id: Int): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        val intent: Intent = Intent(profileActivity, (Class<?>) EpisodesActivity.class)
        intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id)
        profileActivity.startActivity(intent)
    }
    fun openAchievement(item: AchievementItem, isNew: Boolean): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        val intent: Intent = Intent(profileActivity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew)
        profileActivity.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        val intent: Intent = Intent(profileActivity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        profileActivity.startActivity(intent)
    }
    fun openShareStreak(streakCount: Int): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        val intent: Intent = Intent(profileActivity, (Class<?>) ShareImageActivity.class)
        intent.putExtra(ShareImageActivity.STREAK_COUNT_EXTRA, String.valueOf(streakCount))
        profileActivity.startActivity(intent)
    }
    fun openIconChangeModal(lastAvailableIconNumber: Int): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        AppIconSelectorFragment.INSTANCE.newInstance(lastAvailableIconNumber).show(profileActivity.getSupportFragmentManager(), AppIconSelectorFragment.TAG)
    }
    fun openLeaderboard(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        profileActivity.startActivity(Intent(profileActivity, (Class<?>) LeaderboardActivity.class))
    }
    fun openCompetitionStart(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        val intent: Intent = Intent(profileActivity, (Class<?>) LeaderboardUserActivity.class)
        intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false)
        profileActivity.startActivity(intent)
    }
    fun openLeaderboardUserEdit(avatar: String, username: String): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        val intent: Intent = Intent(profileActivity, (Class<?>) LeaderboardUserActivity.class)
        intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, true)
        intent.putExtra(LeaderboardUserActivity.AVATAR_URL_EXTRA, avatar)
        intent.putExtra(LeaderboardUserActivity.USERNAME_EXTRA, username)
        profileActivity.startActivity(intent)
    }
    fun openMainActivity(fromLogout: Boolean): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        profileActivity.finishAffinity()
        try {
        val packageManager: PackageManager = profileActivity.getPackageManager()
        val launchIntentForPackage: Intent = packageManager != null ? packageManager.getLaunchIntentForPackage(profileActivity.getPackageName()) : null
        if (launchIntentForPackage != null) {
        launchIntentForPackage.putExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, fromLogout)
        profileActivity.startActivity(launchIntentForPackage)
        } catch (Exception unused) {
    }
    fun openHallOfFame(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        profileActivity.startActivity(Intent(profileActivity, (Class<?>) HallOfFameActivity.class))
    }
    fun openYoutube(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        try {
        profileActivity.startActivity(Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/@LolaSpeak")))
        } catch (Exception unused) {
    }
    fun openTiktok(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        try {
        profileActivity.startActivity(Intent("android.intent.action.VIEW", Uri.parse("https://www.tiktok.com/@lola_englishspeak")))
        } catch (Exception unused) {
    }
    fun openFacebook(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        try {
        profileActivity.startActivity(Intent("android.intent.action.VIEW", Uri.parse("https://www.facebook.com/lolaspeakfb")))
        } catch (Exception unused) {
    }
    fun openInstagram(): Unit {
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        try {
        profileActivity.startActivity(Intent("android.intent.action.VIEW", Uri.parse("https://www.instagram.com/lola_speak")))
        } catch (Exception unused) {
    }
    fun openPaywall(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PROFILE)
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        profileActivity.startActivity(intent)
    }
    fun openWinbackOffer(): Unit {
        val intent: Intent = Intent(activity.get(), (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PROFILE)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        val profileActivity: ProfileActivity = activity.get()
        if (profileActivity != null) {
        profileActivity.startActivity(intent)
    }
}
