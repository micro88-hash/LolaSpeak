package com.lolaspeak.lolaspeak.modules.custompractice;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity;
import com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking;
import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenter;
import com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomPracticeConfigurator.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/CustomPracticeConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/custompractice/activity/CustomPracticeActivity;", "getSearchText", "", "getSelectedTab", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomPracticeConfigurator {
    public static final CustomPracticeConfigurator INSTANCE = new CustomPracticeConfigurator();

    private CustomPracticeConfigurator() {
    }

    public final void configure(CustomPracticeActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CustomPracticeRouter customPracticeRouter = new CustomPracticeRouter(new WeakReference(activity));
        CustomPracticePresenter customPracticePresenter = new CustomPracticePresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new CustomPracticeInteractor(customPracticePresenter, new CustomPracticeNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), application2.getLocalStorage(), application2.getMixpanelAnalytics(), getSearchText(activity), getSelectedTab(activity)), customPracticeRouter);
    }

    private final String getSearchText(CustomPracticeActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(CustomPracticeActivity.SEARCH_TEXT_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final AiTabLayoutItemType getSelectedTab(CustomPracticeActivity activity) {
        int intExtra = activity.getIntent().getIntExtra(CustomPracticeActivity.SELECTED_TAB_EXTRA, -1);
        return intExtra >= 0 ? AiTabLayoutItemType.INSTANCE.getByPosition(intExtra) : AiTabLayoutItemType.AI_CHAT;
    }
}
