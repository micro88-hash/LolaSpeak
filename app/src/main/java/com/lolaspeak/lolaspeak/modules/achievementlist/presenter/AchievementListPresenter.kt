package com.lolaspeak.lolaspeak.modules.achievementlist.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivityInput;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementListPresenter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/presenter/AchievementListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/presenter/AchievementListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/activity/AchievementListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentAchievements", "items", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentCourse", "courseId", "", "presentAchievement", "item", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementListPresenter implements AchievementListPresenterInput {
    private final WeakReference<AchievementListActivityInput> activity;

    public AchievementListPresenter(WeakReference<AchievementListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenterInput
    public void close() {
        AchievementListActivityInput achievementListActivityInput = this.activity.get();
        if (achievementListActivityInput != null) {
            achievementListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenterInput
    public void presentAchievements(List<AchievementItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        AchievementListActivityInput achievementListActivityInput = this.activity.get();
        if (achievementListActivityInput != null) {
            achievementListActivityInput.displayAchievements(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenterInput
    public void presentCourse(int courseId) {
        AchievementListActivityInput achievementListActivityInput = this.activity.get();
        if (achievementListActivityInput != null) {
            achievementListActivityInput.displayCourse(courseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenterInput
    public void presentAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        AchievementListActivityInput achievementListActivityInput = this.activity.get();
        if (achievementListActivityInput != null) {
            achievementListActivityInput.displayAchievement(item);
        }
    }
}
