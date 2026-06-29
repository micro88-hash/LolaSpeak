package com.lolaspeak.lolaspeak.modules.profile.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import kotlin.Metadata;

/* compiled from: ProfileInteractorInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/interactor/ProfileInteractorInput;", "", "initialize", "", "onResume", "openSettings", "requestShareStreak", "requestChangeIcon", "requestCurrentIconUpdate", "requestClose", "requestLeaderboard", "requestCompetitionStart", "requestLeaderboardUserEdit", "requestAuthorization", "email", "", "packageName", "requestHallOfFame", "requestAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "requestYoutube", "requestTiktok", "requestFacebook", "requestInstagram", "requestPaywall", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ProfileInteractorInput {
    void initialize();

    void onResume();

    void openSettings();

    void requestAchievement(AchievementItem item);

    void requestAuthorization(String email, String packageName);

    void requestChangeIcon();

    void requestClose();

    void requestCompetitionStart();

    void requestCurrentIconUpdate();

    void requestFacebook();

    void requestHallOfFame();

    void requestInstagram();

    void requestLeaderboard();

    void requestLeaderboardUserEdit();

    void requestPaywall();

    void requestShareStreak();

    void requestTiktok();

    void requestYoutube();
}
