package com.lolaspeak.lolaspeak.modules.achievement.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivityInput;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementPresenter.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J\u0012\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/presenter/AchievementPresenter;", "Lcom/lolaspeak/lolaspeak/modules/achievement/presenter/AchievementPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/achievement/activity/AchievementActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentTitle", "isNewAchievement", "", "presentLogo", "image", "", "resId", "", "presentKind", "kind", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementKind;", "presentLevel", "level", "presentCourseLogo", "presentResult", "totalAmount", "shareAchievement", "shareImage", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementPresenter implements AchievementPresenterInput {
    private final WeakReference<AchievementActivityInput> activity;

    public AchievementPresenter(WeakReference<AchievementActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void close() {
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentTitle(boolean isNewAchievement) {
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayTitle(isNewAchievement);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentLogo(String image) {
        Intrinsics.checkNotNullParameter(image, "image");
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayLogo(image);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentLogo(int resId) {
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayLogo(resId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentKind(AchievementKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayKind(kind);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentLevel(int level) {
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayLevel(level);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentCourseLogo(String image) {
        Intrinsics.checkNotNullParameter(image, "image");
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayCourseLogo(image);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentResult(AchievementKind kind, int totalAmount) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayResult(kind, totalAmount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void presentResult(int resId) {
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.displayResult(resId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
    public void shareAchievement(String shareImage) {
        Intrinsics.checkNotNullParameter(shareImage, "shareImage");
        AchievementActivityInput achievementActivityInput = this.activity.get();
        if (achievementActivityInput != null) {
            achievementActivityInput.shareAchievement(shareImage);
        }
    }
}
