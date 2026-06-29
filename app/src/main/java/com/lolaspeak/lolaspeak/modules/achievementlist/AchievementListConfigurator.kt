package com.lolaspeak.lolaspeak.modules.achievementlist;

import android.app.Application;
import android.os.Parcelable;
import com.lolaspeak.lolaspeak.modules.achievementlist.activity.AchievementListActivity;
import com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractor;
import com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenter;
import com.lolaspeak.lolaspeak.modules.achievementlist.router.AchievementListRouter;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementListConfigurator.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievementlist/AchievementListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/achievementlist/activity/AchievementListActivity;", "getAchievements", "", "Landroid/os/Parcelable;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementListConfigurator {
    public static final AchievementListConfigurator INSTANCE = new AchievementListConfigurator();

    private AchievementListConfigurator() {
    }

    public final void configure(AchievementListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AchievementListRouter achievementListRouter = new AchievementListRouter(new WeakReference(activity));
        AchievementListPresenter achievementListPresenter = new AchievementListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new AchievementListInteractor(achievementListPresenter, application2.getMixpanelAnalytics(), application2.getLocalStorage(), getAchievements(activity)), achievementListRouter);
    }

    private final List<Parcelable> getAchievements(AchievementListActivity activity) {
        List<Parcelable> list;
        Parcelable[] parcelableArrayExtra = activity.getIntent().getParcelableArrayExtra(AchievementListActivity.ACHIEVEMENTS_LIST_EXTRA);
        return (parcelableArrayExtra == null || (list = ArraysKt.toList(parcelableArrayExtra)) == null) ? CollectionsKt.emptyList() : list;
    }
}
