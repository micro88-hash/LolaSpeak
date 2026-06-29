package com.lolaspeak.lolaspeak.modules.profile.router;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import io.sentry.protocol.User;
import kotlin.Metadata;

/* compiled from: ProfileRouterInput.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0007H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\fH&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&J\b\u0010 \u001a\u00020\u0003H&J\b\u0010!\u001a\u00020\u0003H&J\b\u0010\"\u001a\u00020\u0003H&¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/router/ProfileRouterInput;", "", "close", "", "openSettings", "openCourse", "id", "", "openAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openShareStreak", "streakCount", "openIconChangeModal", "lastAvailableIconNumber", "openLeaderboard", "openCompetitionStart", "openLeaderboardUserEdit", "avatar", "", "username", "openMainActivity", "fromLogout", "openHallOfFame", "openYoutube", "openTiktok", "openFacebook", "openInstagram", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ProfileRouterInput {
    void close();

    void openAchievement(AchievementItem item, boolean isNew);

    void openCompetitionStart();

    void openCourse(int id);

    void openFacebook();

    void openHallOfFame();

    void openIconChangeModal(int lastAvailableIconNumber);

    void openInstagram();

    void openLeaderboard();

    void openLeaderboardUserEdit(String avatar, String username);

    void openMainActivity(boolean fromLogout);

    void openPaywall();

    void openSettings();

    void openShareStreak(int streakCount);

    void openStreakDayCompleted(StreakProgress streakProgress);

    void openTiktok();

    void openWinbackOffer();

    void openYoutube();
}
