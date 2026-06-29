package com.lolaspeak.lolaspeak.modules.journeysectionslist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.interactor.JourneySectionsListInteractor;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.networking.JourneySectionsListNetworking;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.presenter.JourneySectionsListPresenter;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.router.JourneySectionsListRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneySectionsListConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/JourneySectionsListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/activity/JourneySectionsListActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneySectionsListConfigurator {
    public static final JourneySectionsListConfigurator INSTANCE = new JourneySectionsListConfigurator();

    private JourneySectionsListConfigurator() {
    }

    public final void configure(JourneySectionsListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        JourneySectionsListRouter journeySectionsListRouter = new JourneySectionsListRouter(new WeakReference(activity));
        JourneySectionsListPresenter journeySectionsListPresenter = new JourneySectionsListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new JourneySectionsListInteractor(journeySectionsListPresenter, new JourneySectionsListNetworking(NetworkApi.INSTANCE.getService()), new EnglishLevelNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), journeySectionsListRouter);
    }
}
