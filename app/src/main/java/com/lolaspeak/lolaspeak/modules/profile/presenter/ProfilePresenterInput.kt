package com.lolaspeak.lolaspeak.modules.profile.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ProfilePresenterInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H&J<\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0011\u001a\u00020\u000bH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u000bH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000bH&J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H&J\b\u0010\u001a\u001a\u00020\u0003H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u000bH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0012\u0010 \u001a\u00020\u00032\b\b\u0001\u0010!\u001a\u00020\u000bH&J\b\u0010\"\u001a\u00020\u0003H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u000bH&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020*H&J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-H&J\u0010\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0005H&J\u0010\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0005H&J\u0010\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020-H&J\u0016\u00105\u001a\u00020\u00032\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eH&J\b\u00107\u001a\u00020\u0003H&J\b\u00108\u001a\u00020\u0003H&J\b\u00109\u001a\u00020\u0003H&J\b\u0010:\u001a\u00020\u0003H&J\b\u0010;\u001a\u00020\u0003H&J\u0010\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020\u0005H&J\b\u0010>\u001a\u00020\u0003H&J\b\u0010?\u001a\u00020\u0003H&¨\u0006@À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/presenter/ProfilePresenterInput;", "", "presentLoaderState", "", "visible", "", "presentSettings", "presentLoginButtons", "isAnonymousUser", "presentUserStreak", "streaksCount", "", "freezeCount", "streaks", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "challengeStreaksDays", "challengeStreaksProgress", "presentActivityTime", "time", "presentWordsSpoken", "wordsCount", "presentAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "presentScrollToStreak", "presentShareStreak", "currentStreakCount", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentUserStreakIconButtonShow", "iconResId", "presentUserStreakIconButtonHide", "presentIconChangeModal", "lastAvailableIconNumber", "presentClose", "presentLeaderboard", "presentCompetitionStart", "presentLeaderboardButtons", "leaderboardButtonsData", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "presentLeaderboardUserEdit", "avatar", "", "username", "presentLoginButtonEnabled", "enabled", "presentMainActivity", "fromLogout", "presentSuccessEmailSent", "email", "presentHallOfFameCarousel", "achievements", "presentHallOfFame", "presentYoutube", "presentTiktok", "presentFacebook", "presentInstagram", "presentYourSubscription", "subscribed", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ProfilePresenterInput {
    void presentAchievement(AchievementItem item, boolean isNew);

    void presentActivityTime(int time);

    void presentClose();

    void presentCompetitionStart();

    void presentFacebook();

    void presentHallOfFame();

    void presentHallOfFameCarousel(List<AchievementItem> achievements);

    void presentIconChangeModal(int lastAvailableIconNumber);

    void presentInstagram();

    void presentLeaderboard();

    void presentLeaderboardButtons(LeaderboardButtonsData leaderboardButtonsData);

    void presentLeaderboardUserEdit(String avatar, String username);

    void presentLoaderState(boolean visible);

    void presentLoginButtonEnabled(boolean enabled);

    void presentLoginButtons(boolean isAnonymousUser);

    void presentMainActivity(boolean fromLogout);

    void presentPaywall();

    void presentScrollToStreak();

    void presentSettings();

    void presentShareStreak(int currentStreakCount);

    void presentStreakDayCompleted(StreakProgress streakProgress);

    void presentSuccessEmailSent(String email);

    void presentTiktok();

    void presentUserStreak(int streaksCount, int freezeCount, List<StreakData> streaks, List<Integer> challengeStreaksDays, int challengeStreaksProgress);

    void presentUserStreakIconButtonHide();

    void presentUserStreakIconButtonShow(int iconResId);

    void presentWinbackOffer();

    void presentWordsSpoken(int wordsCount);

    void presentYourSubscription(boolean subscribed);

    void presentYoutube();
}
