package com.lolaspeak.lolaspeak.modules.giftpurchaselist;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor.GiftPurchaseListInteractor;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.networking.GiftPurchaseListNetworking;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.presenter.GiftPurchaseListPresenter;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchaseListConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/GiftPurchaseListConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/activity/GiftPurchaseListActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseListConfigurator {
    public static final GiftPurchaseListConfigurator INSTANCE = new GiftPurchaseListConfigurator();

    private GiftPurchaseListConfigurator() {
    }

    public final void configure(GiftPurchaseListActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        GiftPurchaseListRouter giftPurchaseListRouter = new GiftPurchaseListRouter(new WeakReference(activity));
        GiftPurchaseListPresenter giftPurchaseListPresenter = new GiftPurchaseListPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new GiftPurchaseListInteractor(giftPurchaseListPresenter, new GiftPurchaseListNetworking(NetworkApi.INSTANCE.getService()), ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics()), giftPurchaseListRouter);
    }
}
