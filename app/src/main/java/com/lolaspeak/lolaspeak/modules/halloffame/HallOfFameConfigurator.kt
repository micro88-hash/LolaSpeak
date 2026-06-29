package com.lolaspeak.lolaspeak.modules.halloffame;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.halloffame.activity.HallOfFameActivity;
import com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractor;
import com.lolaspeak.lolaspeak.modules.halloffame.presenter.HallOfFamePresenter;
import com.lolaspeak.lolaspeak.modules.halloffame.router.HallOfFameRouter;
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworking;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HallOfFameConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/halloffame/HallOfFameConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/halloffame/activity/HallOfFameActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HallOfFameConfigurator {
    public static final HallOfFameConfigurator INSTANCE = new HallOfFameConfigurator();

    private HallOfFameConfigurator() {
    }

    public final void configure(HallOfFameActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        HallOfFamePresenter hallOfFamePresenter = new HallOfFamePresenter(new WeakReference(activity));
        HallOfFameRouter hallOfFameRouter = new HallOfFameRouter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new HallOfFameInteractor(hallOfFamePresenter, new ProfileNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), hallOfFameRouter);
    }
}
