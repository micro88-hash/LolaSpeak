package com.lolaspeak.lolaspeak.modules.profile.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivityInput;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import io.sentry.protocol.User;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProfilePresenter.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0016J<\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0010H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\u0010H\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0010H\u0016J\b\u0010'\u001a\u00020\bH\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0010H\u0016J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\b\u0010,\u001a\u00020\bH\u0016J\u0010\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020/H\u0016J\u0018\u00100\u001a\u00020\b2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0016J\u0010\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\nH\u0016J\u0010\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\nH\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u00109\u001a\u000202H\u0016J\u0016\u0010:\u001a\u00020\b2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0013H\u0016J\b\u0010<\u001a\u00020\bH\u0016J\b\u0010=\u001a\u00020\bH\u0016J\b\u0010>\u001a\u00020\bH\u0016J\b\u0010?\u001a\u00020\bH\u0016J\b\u0010@\u001a\u00020\bH\u0016J\u0010\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\nH\u0016J\b\u0010C\u001a\u00020\bH\u0016J\b\u0010D\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/presenter/ProfilePresenter;", "Lcom/lolaspeak/lolaspeak/modules/profile/presenter/ProfilePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/profile/activity/ProfileActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentLoaderState", "", "visible", "", "presentSettings", "presentLoginButtons", "isAnonymousUser", "presentUserStreak", "streaksCount", "", "freezeCount", "streaks", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "challengeStreaksDays", "challengeStreaksProgress", "presentActivityTime", "time", "presentWordsSpoken", "wordsCount", "presentAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "presentScrollToStreak", "presentShareStreak", "currentStreakCount", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "presentUserStreakIconButtonShow", "iconResId", "presentUserStreakIconButtonHide", "presentIconChangeModal", "lastAvailableIconNumber", "presentClose", "presentLeaderboard", "presentCompetitionStart", "presentLeaderboardButtons", "leaderboardButtonsData", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "presentLeaderboardUserEdit", "avatar", "", "username", "presentLoginButtonEnabled", "enabled", "presentMainActivity", "fromLogout", "presentSuccessEmailSent", "email", "presentHallOfFameCarousel", "achievements", "presentHallOfFame", "presentYoutube", "presentTiktok", "presentFacebook", "presentInstagram", "presentYourSubscription", "subscribed", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProfilePresenter implements ProfilePresenterInput {
    private final WeakReference<ProfileActivityInput> activity;

    public ProfilePresenter(WeakReference<ProfileActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentLoaderState(boolean visible) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentSettings() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displaySettings();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentLoginButtons(boolean isAnonymousUser) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayLoginButtons(isAnonymousUser);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentUserStreak(int streaksCount, int freezeCount, List<StreakData> streaks, List<Integer> challengeStreaksDays, int challengeStreaksProgress) {
        Intrinsics.checkNotNullParameter(streaks, "streaks");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayUserStreak(streaksCount, freezeCount, streaks, challengeStreaksDays, challengeStreaksProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentActivityTime(int time) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayActivityTime(time);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentWordsSpoken(int wordsCount) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayWordsSpoken(wordsCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentAchievement(AchievementItem item, boolean isNew) {
        Intrinsics.checkNotNullParameter(item, "item");
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayAchievement(item, isNew);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentScrollToStreak() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayScrollToStreak();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentShareStreak(int currentStreakCount) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayShareStreak(currentStreakCount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayStreakDayCompleted(streakProgress);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentUserStreakIconButtonShow(int iconResId) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayUserStreakIconButtonShow(iconResId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentUserStreakIconButtonHide() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayUserStreakIconButtonHide();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentIconChangeModal(int lastAvailableIconNumber) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayIconChangeModal(lastAvailableIconNumber);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentClose() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayClose();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentLeaderboard() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayLeaderboard();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentCompetitionStart() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayCompetitionStart();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentLeaderboardButtons(LeaderboardButtonsData leaderboardButtonsData) {
        Intrinsics.checkNotNullParameter(leaderboardButtonsData, "leaderboardButtonsData");
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayLeaderboardButtons(leaderboardButtonsData);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentLeaderboardUserEdit(String avatar, String username) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(username, "username");
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayLeaderboardUserEdit(avatar, username);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentLoginButtonEnabled(boolean enabled) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayLoginButtonEnabled(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentMainActivity(boolean fromLogout) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayMainActivity(fromLogout);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentSuccessEmailSent(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displaySuccessEmailSent(email);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentHallOfFameCarousel(List<AchievementItem> achievements) {
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayHallOfFameCarousel(achievements);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentHallOfFame() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayHallOfFame();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentYoutube() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayYoutube();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentTiktok() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayTiktok();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentFacebook() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayFacebook();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentInstagram() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayInstagram();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentYourSubscription(boolean subscribed) {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayYourSubscription(subscribed);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentPaywall() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.profile.presenter.ProfilePresenterInput
    public void presentWinbackOffer() {
        ProfileActivityInput profileActivityInput = this.activity.get();
        if (profileActivityInput != null) {
            profileActivityInput.displayWinbackOffer();
        }
    }
}
