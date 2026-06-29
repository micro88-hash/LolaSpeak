package com.lolaspeak.lolaspeak.modules.onboarding;

import android.app.Application;
import com.lolaspeak.lolaspeak.extensions.ActivityExtKt;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.modules.onboarding.activity.OnboardingActivity;
import com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor;
import com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding;
import com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenter;
import com.lolaspeak.lolaspeak.modules.onboarding.router.OnboardingRouter;
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput;
import com.lolaspeak.lolaspeak.services.recognizer.Recognizer;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingConfigurator.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/onboarding/OnboardingConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/onboarding/activity/OnboardingActivity;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OnboardingConfigurator {
    public static final OnboardingConfigurator INSTANCE = new OnboardingConfigurator();

    private OnboardingConfigurator() {
    }

    public final void configure(OnboardingActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        OnboardingRouter onboardingRouter = new OnboardingRouter(new WeakReference(activity));
        OnboardingPresenter onboardingPresenter = new OnboardingPresenter(new WeakReference(activity));
        OnboardingActivity onboardingActivity = activity;
        Recognizer recognizer = new Recognizer(onboardingActivity, true);
        InternalAnalytics internalAnalytics = new InternalAnalytics(new WeakReference(activity));
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.Application");
        com.lolaspeak.lolaspeak.Application application2 = (com.lolaspeak.lolaspeak.Application) application;
        MixpanelAnalyticsInput mixpanelAnalytics = application2.getMixpanelAnalytics();
        LocalStorageInput localStorage = application2.getLocalStorage();
        String absolutePath = ActivityExtKt.getOutputDirectory(onboardingActivity).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        OnboardingActivity onboardingActivity2 = activity;
        activity.configure(new OnboardingInteractor(onboardingPresenter, recognizer, internalAnalytics, mixpanelAnalytics, localStorage, absolutePath, ContextExtKt.readFileFromAssets(onboardingActivity2, "onboarding_intro.json"), ContextExtKt.readFileFromAssets(onboardingActivity2, "onboarding_review.json"), activity.getVideoFilePath(Onboarding.REVIEW.getFileName())), onboardingRouter);
    }
}
