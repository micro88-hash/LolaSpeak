package com.lolaspeak.lolaspeak.modules.shortonboarding;

import android.app.Application;
import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivity;
import com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractor;
import com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenter;
import com.lolaspeak.lolaspeak.modules.shortonboarding.router.ShortOnboardingRouter;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigService;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortOnboardingConfigurator.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/ShortOnboardingConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/activity/ShortOnboardingActivity;", "getIsSubscribed", "", "getFreeTrialAvailable", "getFreeTrialDays", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingConfigurator {
    public static final ShortOnboardingConfigurator INSTANCE = new ShortOnboardingConfigurator();

    private ShortOnboardingConfigurator() {
    }

    public final void configure(ShortOnboardingActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ShortOnboardingRouter shortOnboardingRouter = new ShortOnboardingRouter(new WeakReference(activity));
        ShortOnboardingPresenter shortOnboardingPresenter = new ShortOnboardingPresenter(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        activity.configure(new ShortOnboardingInteractor(shortOnboardingPresenter, ((com.lolaspeak.lolaspeak.Application) application).getMixpanelAnalytics(), new InternalAnalytics(new WeakReference(activity)), new RemoteConfigService(), getIsSubscribed(activity), getFreeTrialAvailable(activity), getFreeTrialDays(activity)), shortOnboardingRouter);
    }

    private final boolean getIsSubscribed(ShortOnboardingActivity activity) {
        return activity.getIntent().getBooleanExtra(ShortOnboardingActivity.IS_SUBSCRIBED_EXTRA, false);
    }

    private final boolean getFreeTrialAvailable(ShortOnboardingActivity activity) {
        return activity.getIntent().getBooleanExtra(ShortOnboardingActivity.FREE_TRIAL_AVAILABLE_EXTRA, false);
    }

    private final int getFreeTrialDays(ShortOnboardingActivity activity) {
        return activity.getIntent().getIntExtra(ShortOnboardingActivity.FREE_TRIAL_DAYS_EXTRA, 0);
    }
}
