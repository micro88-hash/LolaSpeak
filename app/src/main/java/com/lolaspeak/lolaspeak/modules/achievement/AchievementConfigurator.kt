package com.lolaspeak.lolaspeak.modules.achievement;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractor;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenter;
import com.lolaspeak.lolaspeak.modules.achievement.router.AchievementRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/AchievementConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/achievement/activity/AchievementActivity;", "getAchievementItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "getIsNewAchievement", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementConfigurator {
    public static final AchievementConfigurator INSTANCE = new AchievementConfigurator();

    private AchievementConfigurator() {
    }

    public final void configure(AchievementActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AchievementRouter achievementRouter = new AchievementRouter(new WeakReference(activity));
        AchievementPresenter achievementPresenter = new AchievementPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new AchievementInteractor(achievementPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getAchievementItem(activity), getIsNewAchievement(activity)), achievementRouter);
    }

    private final AchievementItem getAchievementItem(AchievementActivity activity) {
        return (AchievementItem) activity.getIntent().getParcelableExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA);
    }

    private final boolean getIsNewAchievement(AchievementActivity activity) {
        return activity.getIntent().getBooleanExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, false);
    }
}
