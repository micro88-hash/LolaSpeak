package com.lolaspeak.lolaspeak.modules.profile.activity;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ProfileActivityInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H&J<\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000bH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000bH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000bH&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000bH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u000bH&J\b\u0010$\u001a\u00020\u0003H&J\u0010\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u000bH&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,H&J\u0018\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0005H&J\u0010\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u0005H&J\u0010\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020/H&J\u0016\u00107\u001a\u00020\u00032\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000eH&J\b\u00109\u001a\u00020\u0003H&J\b\u0010:\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020\u0003H&J\b\u0010<\u001a\u00020\u0003H&J\b\u0010=\u001a\u00020\u0003H&J\u0010\u0010>\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u0005H&J\b\u0010@\u001a\u00020\u0003H&J\b\u0010A\u001a\u00020\u0003H&¨\u0006BÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/activity/ProfileActivityInput;", "", "displayLoaderState", "", "visible", "", "displaySettings", "displayLoginButtons", "isAnonymousUser", "displayUserStreak", "streaksCount", "", "freezeCount", "streaks", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "challengeStreaksDays", "challengeStreaksProgress", "displayActivityTime", "time", "displayWordsSpoken", "wordsCount", "displayCourse", "courseId", "displayAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "displayScrollToStreak", "displayShareStreak", "currentStreakCount", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayUserStreakIconButtonShow", "iconResId", "displayUserStreakIconButtonHide", "displayIconChangeModal", "lastAvailableIconNumber", "displayClose", "displayLeaderboard", "displayCompetitionStart", "displayLeaderboardButtons", "leaderboardButtonsData", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "displayLeaderboardUserEdit", "avatar", "", "username", "displayLoginButtonEnabled", "enabled", "displayMainActivity", "fromLogout", "displaySuccessEmailSent", "email", "displayHallOfFameCarousel", "achievements", "displayHallOfFame", "displayYoutube", "displayTiktok", "displayFacebook", "displayInstagram", "displayYourSubscription", "subscribed", "displayPaywall", "displayWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ProfileActivityInput {
    void displayAchievement(AchievementItem item, boolean isNew);

    void displayActivityTime(int time);

    void displayClose();

    void displayCompetitionStart();

    void displayCourse(int courseId);

    void displayFacebook();

    void displayHallOfFame();

    void displayHallOfFameCarousel(List<AchievementItem> achievements);

    void displayIconChangeModal(int lastAvailableIconNumber);

    void displayInstagram();

    void displayLeaderboard();

    void displayLeaderboardButtons(LeaderboardButtonsData leaderboardButtonsData);

    void displayLeaderboardUserEdit(String avatar, String username);

    void displayLoaderState(boolean visible);

    void displayLoginButtonEnabled(boolean enabled);

    void displayLoginButtons(boolean isAnonymousUser);

    void displayMainActivity(boolean fromLogout);

    void displayPaywall();

    void displayScrollToStreak();

    void displaySettings();

    void displayShareStreak(int currentStreakCount);

    void displayStreakDayCompleted(StreakProgress streakProgress);

    void displaySuccessEmailSent(String email);

    void displayTiktok();

    void displayUserStreak(int streaksCount, int freezeCount, List<StreakData> streaks, List<Integer> challengeStreaksDays, int challengeStreaksProgress);

    void displayUserStreakIconButtonHide();

    void displayUserStreakIconButtonShow(int iconResId);

    void displayWinbackOffer();

    void displayWordsSpoken(int wordsCount);

    void displayYourSubscription(boolean subscribed);

    void displayYoutube();
}
