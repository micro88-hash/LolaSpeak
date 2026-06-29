package com.lolaspeak.lolaspeak.modules.estimatedresults;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivity;
import com.lolaspeak.lolaspeak.modules.estimatedresults.interactor.EstimatedResultsInteractor;
import com.lolaspeak.lolaspeak.modules.estimatedresults.presenter.EstimatedResultsPresenter;
import com.lolaspeak.lolaspeak.modules.estimatedresults.router.EstimatedResultsRouter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.networking.NetworkApi;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2;
import com.lolaspeak.lolaspeak.services.paywall.PaywallService;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EstimatedResultsConfigurator.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/estimatedresults/EstimatedResultsConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/estimatedresults/activity/EstimatedResultsActivity;", "getPracticeGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "getEngagementRate", "", "getAge", "", "getHow", "", "(Lcom/lolaspeak/lolaspeak/modules/estimatedresults/activity/EstimatedResultsActivity;)Ljava/lang/Integer;", "getUserLevel", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EstimatedResultsConfigurator {
    public static final EstimatedResultsConfigurator INSTANCE = new EstimatedResultsConfigurator();

    private EstimatedResultsConfigurator() {
    }

    public final void configure(EstimatedResultsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EstimatedResultsRouter estimatedResultsRouter = new EstimatedResultsRouter(new WeakReference(activity));
        EstimatedResultsPresenter estimatedResultsPresenter = new EstimatedResultsPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        activity.configure(new EstimatedResultsInteractor(estimatedResultsPresenter, application2.getLocalStorage(), application2.getMixpanelAnalytics(), new InternalAnalyticsV2(new WeakReference(activity)), new PaywallService(NetworkApi.INSTANCE.getService()), getPracticeGoal(activity), getEngagementRate(activity), getAge(activity), getHow(activity), getUserLevel(activity)), estimatedResultsRouter);
    }

    private final PracticeGoal getPracticeGoal(EstimatedResultsActivity activity) {
        Serializable serializableExtra = activity.getIntent().getSerializableExtra(EstimatedResultsActivity.PRACTICE_GOAL_EXTRA);
        PracticeGoal practiceGoal = serializableExtra instanceof PracticeGoal ? (PracticeGoal) serializableExtra : null;
        return practiceGoal == null ? PracticeGoal.MINUTES_15 : practiceGoal;
    }

    private final float getEngagementRate(EstimatedResultsActivity activity) {
        return activity.getIntent().getFloatExtra(EstimatedResultsActivity.ENGAGEMENT_RATE_EXTRA, 0.0f);
    }

    private final String getAge(EstimatedResultsActivity activity) {
        return activity.getIntent().getStringExtra(EstimatedResultsActivity.AGE_EXTRA);
    }

    private final Integer getHow(EstimatedResultsActivity activity) {
        if (activity.getIntent().hasExtra(EstimatedResultsActivity.HOW_EXTRA)) {
            return Integer.valueOf(activity.getIntent().getIntExtra(EstimatedResultsActivity.HOW_EXTRA, 0));
        }
        return null;
    }

    private final String getUserLevel(EstimatedResultsActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(EstimatedResultsActivity.USER_LEVEL_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }
}
