package com.lolaspeak.lolaspeak.modules.getstarted.presenter;

import com.lolaspeak.lolaspeak.modules.getstarted.activity.GetStartedActivityInput;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetStartedPresenter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J \u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/getstarted/presenter/GetStartedPresenter;", "Lcom/lolaspeak/lolaspeak/modules/getstarted/presenter/GetStartedPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/getstarted/activity/GetStartedActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentLoaderState", "", "visible", "", "presentLanguagesActivity", "presentUserLoginModal", "presentShortOnboardingActivity", "isSubscribed", "freeTrialAvailable", "freeTrialDays", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetStartedPresenter implements GetStartedPresenterInput {
    private final WeakReference<GetStartedActivityInput> activity;

    public GetStartedPresenter(WeakReference<GetStartedActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenterInput
    public void presentLoaderState(boolean visible) {
        GetStartedActivityInput getStartedActivityInput = this.activity.get();
        if (getStartedActivityInput != null) {
            getStartedActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenterInput
    public void presentLanguagesActivity() {
        GetStartedActivityInput getStartedActivityInput = this.activity.get();
        if (getStartedActivityInput != null) {
            getStartedActivityInput.displayLanguagesActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenterInput
    public void presentUserLoginModal() {
        GetStartedActivityInput getStartedActivityInput = this.activity.get();
        if (getStartedActivityInput != null) {
            getStartedActivityInput.displayUserLoginModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.getstarted.presenter.GetStartedPresenterInput
    public void presentShortOnboardingActivity(boolean isSubscribed, boolean freeTrialAvailable, int freeTrialDays) {
        GetStartedActivityInput getStartedActivityInput = this.activity.get();
        if (getStartedActivityInput != null) {
            getStartedActivityInput.displayShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays);
        }
    }
}
