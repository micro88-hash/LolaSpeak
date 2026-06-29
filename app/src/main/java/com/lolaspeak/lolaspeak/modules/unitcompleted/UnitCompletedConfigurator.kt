package com.lolaspeak.lolaspeak.modules.unitcompleted;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity;
import com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractor;
import com.lolaspeak.lolaspeak.modules.unitcompleted.presenter.UnitCompletedPresenter;
import com.lolaspeak.lolaspeak.modules.unitcompleted.router.UnitCompletedRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UnitCompletedConfigurator.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/UnitCompletedConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/unitcompleted/activity/UnitCompletedActivity;", "getUnitNumber", "", "getShowSectionCompleted", "", "getSectionNumber", "getSectionName", "", "getSectionImage", "getSectionLessons", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UnitCompletedConfigurator {
    public static final UnitCompletedConfigurator INSTANCE = new UnitCompletedConfigurator();

    private UnitCompletedConfigurator() {
    }

    public final void configure(UnitCompletedActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UnitCompletedRouter unitCompletedRouter = new UnitCompletedRouter(new WeakReference(activity));
        UnitCompletedPresenter unitCompletedPresenter = new UnitCompletedPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new UnitCompletedInteractor(unitCompletedPresenter, new ProfileNetworking(NetworkApi.INSTANCE.getService()), new LeaderboardNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), getUnitNumber(activity), getShowSectionCompleted(activity), getSectionNumber(activity), getSectionName(activity), getSectionImage(activity), getSectionLessons(activity)), unitCompletedRouter);
    }

    private final int getUnitNumber(UnitCompletedActivity activity) {
        return activity.getIntent().getIntExtra(UnitCompletedActivity.UNIT_NUMBER_EXTRA, 0);
    }

    private final boolean getShowSectionCompleted(UnitCompletedActivity activity) {
        return activity.getIntent().getBooleanExtra(UnitCompletedActivity.SHOW_SECTION_COMPLETED_EXTRA, false);
    }

    private final int getSectionNumber(UnitCompletedActivity activity) {
        return activity.getIntent().getIntExtra(UnitCompletedActivity.SECTION_NUMBER_EXTRA, 0);
    }

    private final String getSectionName(UnitCompletedActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(UnitCompletedActivity.SECTION_NAME_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getSectionImage(UnitCompletedActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(UnitCompletedActivity.SECTION_IMAGE_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final int getSectionLessons(UnitCompletedActivity activity) {
        return activity.getIntent().getIntExtra(UnitCompletedActivity.SECTION_LESSONS_EXTRA, 0);
    }
}
