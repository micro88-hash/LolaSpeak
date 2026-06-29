package com.lolaspeak.lolaspeak.modules.profile.router;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.appiconselector.fragment.AppIconSelectorFragment;
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity;
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity;
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity;
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType;
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.User;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProfileRouter.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\fH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0011H\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\b\u0010$\u001a\u00020\bH\u0016J\b\u0010%\u001a\u00020\bH\u0016J\b\u0010&\u001a\u00020\bH\u0016J\b\u0010'\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/router/ProfileRouter;", "Lcom/lolaspeak/lolaspeak/modules/profile/router/ProfileRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/profile/activity/ProfileActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openSettings", "openCourse", "id", "", "openAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openShareStreak", "streakCount", "openIconChangeModal", "lastAvailableIconNumber", "openLeaderboard", "openCompetitionStart", "openLeaderboardUserEdit", "avatar", "", "username", "openMainActivity", "fromLogout", "openHallOfFame", "openYoutube", "openTiktok", "openFacebook", "openInstagram", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProfileRouter implements ProfileRouterInput {
    private final WeakReference<ProfileActivity> activity;

    public ProfileRouter(WeakReference<ProfileActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void close() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            profileActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openSettings() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            Intent intent = new Intent(profileActivity, (Class<?>) SettingsActivity.class);
            intent.putExtra(SettingsActivity.MENU_TYPE_EXTRA, SettingsMenuType.LOLA_SPEAK);
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openCourse(int id) {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            Intent intent = new Intent(profileActivity, (Class<?>) EpisodesActivity.class);
            intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id);
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openAchievement(AchievementItem item, boolean isNew) {
        Intrinsics.checkNotNullParameter(item, "item");
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            Intent intent = new Intent(profileActivity, (Class<?>) AchievementActivity.class);
            intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, item);
            intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew);
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            Intent intent = new Intent(profileActivity, (Class<?>) StreakDayCompletedActivity.class);
            intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openShareStreak(int streakCount) {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            Intent intent = new Intent(profileActivity, (Class<?>) ShareImageActivity.class);
            intent.putExtra(ShareImageActivity.STREAK_COUNT_EXTRA, String.valueOf(streakCount));
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openIconChangeModal(int lastAvailableIconNumber) {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            AppIconSelectorFragment.INSTANCE.newInstance(lastAvailableIconNumber).show(profileActivity.getSupportFragmentManager(), AppIconSelectorFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openLeaderboard() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            profileActivity.startActivity(new Intent(profileActivity, (Class<?>) LeaderboardActivity.class));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openCompetitionStart() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            Intent intent = new Intent(profileActivity, (Class<?>) LeaderboardUserActivity.class);
            intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false);
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openLeaderboardUserEdit(String avatar, String username) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(username, "username");
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            Intent intent = new Intent(profileActivity, (Class<?>) LeaderboardUserActivity.class);
            intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, true);
            intent.putExtra(LeaderboardUserActivity.AVATAR_URL_EXTRA, avatar);
            intent.putExtra(LeaderboardUserActivity.USERNAME_EXTRA, username);
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openMainActivity(boolean fromLogout) {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            profileActivity.finishAffinity();
            try {
                PackageManager packageManager = profileActivity.getPackageManager();
                Intent launchIntentForPackage = packageManager != null ? packageManager.getLaunchIntentForPackage(profileActivity.getPackageName()) : null;
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.putExtra(MainActivity.OPENED_FROM_LOGOUT_EXTRA, fromLogout);
                    profileActivity.startActivity(launchIntentForPackage);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openHallOfFame() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            profileActivity.startActivity(new Intent(profileActivity, (Class<?>) HallOfFameActivity.class));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openYoutube() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            try {
                profileActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/@LolaSpeak")));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openTiktok() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            try {
                profileActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.tiktok.com/@lola_englishspeak")));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openFacebook() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            try {
                profileActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.facebook.com/lolaspeakfb")));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openInstagram() {
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            try {
                profileActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.instagram.com/lola_speak")));
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PROFILE);
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            profileActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.router.ProfileRouterInput
    public void openWinbackOffer() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.PROFILE);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        ProfileActivity profileActivity = this.activity.get();
        if (profileActivity != null) {
            profileActivity.startActivity(intent);
        }
    }
}
