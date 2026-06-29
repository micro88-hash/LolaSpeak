package com.lolaspeak.lolaspeak.modules.studybuddyreward;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivity;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.interactor.StudyBuddyRewardInteractor;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenter;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.router.StudyBuddyRewardRouter;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyRewardConfigurator.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/StudyBuddyRewardConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivity;", "getResultItems", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyRewardConfigurator {
    public static final StudyBuddyRewardConfigurator INSTANCE = new StudyBuddyRewardConfigurator();

    private StudyBuddyRewardConfigurator() {
    }

    public final void configure(StudyBuddyRewardActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StudyBuddyRewardRouter studyBuddyRewardRouter = new StudyBuddyRewardRouter(new WeakReference(activity));
        StudyBuddyRewardPresenter studyBuddyRewardPresenter = new StudyBuddyRewardPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new StudyBuddyRewardInteractor(studyBuddyRewardPresenter, getResultItems(activity), new StudyBuddyNetworking(NetworkApi.INSTANCE.getService()), new PaywallService(NetworkApi.INSTANCE.getService()), application2.getMixpanelAnalytics(), application2.getLocalStorage()), studyBuddyRewardRouter);
    }

    private final List<StudyBuddyResultItem> getResultItems(StudyBuddyRewardActivity activity) {
        ArrayList parcelableArrayListExtra = activity.getIntent().getParcelableArrayListExtra(StudyBuddyRewardActivity.RESULT_ITEMS_EXTRA);
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : CollectionsKt.emptyList();
    }
}
