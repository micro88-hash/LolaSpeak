package com.lolaspeak.lolaspeak.modules.achievement.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import kotlin.Metadata;

/* compiled from: AchievementPresenterInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000fH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\tH&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0012\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u000fH&J\u0012\u0010\u0007\u001a\u00020\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u000fH&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/presenter/AchievementPresenterInput;", "", "close", "", "presentTitle", "isNewAchievement", "", "presentLogo", "image", "", "presentKind", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "presentLevel", "level", "", "presentResult", "totalAmount", "shareAchievement", "shareImage", "presentCourseLogo", "resId", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface AchievementPresenterInput {
    void close();

    void presentCourseLogo(String image);

    void presentKind(AchievementKind kind);

    void presentLevel(int level);

    void presentLogo(int resId);

    void presentLogo(String image);

    void presentResult(int resId);

    void presentResult(AchievementKind kind, int totalAmount);

    void presentTitle(boolean isNewAchievement);

    void shareAchievement(String shareImage);
}
