package com.lolaspeak.lolaspeak.modules.familyplanlist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivity;
import com.lolaspeak.lolaspeak.modules.familyplanlist.interactor.FamilyPlanListInteractor;
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworking;
import com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenter;
import com.lolaspeak.lolaspeak.modules.familyplanlist.router.FamilyPlanListRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanListConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/FamilyPlanListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/activity/FamilyPlanListActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanListConfigurator {
    public static final FamilyPlanListConfigurator INSTANCE = new FamilyPlanListConfigurator();

    private FamilyPlanListConfigurator() {
    }

    public final void configure(FamilyPlanListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FamilyPlanListRouter familyPlanListRouter = new FamilyPlanListRouter(new WeakReference(activity));
        FamilyPlanListPresenter familyPlanListPresenter = new FamilyPlanListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new FamilyPlanListInteractor(familyPlanListPresenter, new FamilyPlanListNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), familyPlanListRouter);
    }
}
