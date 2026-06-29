package com.lolaspeak.lolaspeak.modules.halloffame.presenter;

import android.os.Parcelable;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivityInput;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HallOfFamePresenter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eH\u0016J\u0016\u0010\u0016\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0016\u0010\u0018\u001a\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0016\u0010\u001a\u001a\u00020\b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0016\u0010\u001c\u001a\u00020\b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/halloffame/presenter/HallOfFamePresenter;", "Lcom/lolaspeak/lolaspeak/modules/halloffame/presenter/HallOfFamePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/halloffame/activity/HallOfFameActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentLoscarAwards", "loscarAwardsItems", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentCourse", "courseId", "", "presentAchievementsList", "achievements", "Landroid/os/Parcelable;", "presentLordOfTime", "lordOfTimeItems", "presentPronunciationGuru", "pronunciationGuruItems", "presentSpeakingMaster", "speakingMasterItems", "presentStreakPower", "streakPowerItems", "presentAchievement", "item", "isNew", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HallOfFamePresenter implements HallOfFamePresenterInput {
    private final WeakReference<HallOfFameActivityInput> activity;

    public HallOfFamePresenter(WeakReference<HallOfFameActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void close() {
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentLoaderState(boolean visible) {
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentLoscarAwards(List<AchievementItem> loscarAwardsItems) {
        Intrinsics.checkNotNullParameter(loscarAwardsItems, "loscarAwardsItems");
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayLoscarAwards(loscarAwardsItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentCourse(int courseId) {
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayCourse(courseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentAchievementsList(List<? extends Parcelable> achievements) {
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayAchievementsList(achievements);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentLordOfTime(List<AchievementItem> lordOfTimeItems) {
        Intrinsics.checkNotNullParameter(lordOfTimeItems, "lordOfTimeItems");
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayLordOfTime(lordOfTimeItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentPronunciationGuru(List<AchievementItem> pronunciationGuruItems) {
        Intrinsics.checkNotNullParameter(pronunciationGuruItems, "pronunciationGuruItems");
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayPronunciationGuru(pronunciationGuruItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentSpeakingMaster(List<AchievementItem> speakingMasterItems) {
        Intrinsics.checkNotNullParameter(speakingMasterItems, "speakingMasterItems");
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displaySpeakingMaster(speakingMasterItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentStreakPower(List<AchievementItem> streakPowerItems) {
        Intrinsics.checkNotNullParameter(streakPowerItems, "streakPowerItems");
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayStreakPower(streakPowerItems);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenterInput
    public void presentAchievement(AchievementItem item, boolean isNew) {
        Intrinsics.checkNotNullParameter(item, "item");
        HallOfFameActivityInput hallOfFameActivityInput = this.activity.get();
        if (hallOfFameActivityInput != null) {
            hallOfFameActivityInput.displayAchievement(item, isNew);
        }
    }
}
