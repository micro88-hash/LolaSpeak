package com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter;

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelSubscriptionPresenter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/presenter/CancelSubscriptionPresenter;", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/presenter/CancelSubscriptionPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/activity/CancelSubscriptionActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentCancellationReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "presentContinueButtonState", "enabled", "", "presentConfirmationAlert", "presentStoreInstructions", "presentWebInstructions", "presentGooglePlayStartScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CancelSubscriptionPresenter implements CancelSubscriptionPresenterInput {
    private final WeakReference<CancelSubscriptionActivityInput> activity;

    public CancelSubscriptionPresenter(WeakReference<CancelSubscriptionActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
    public void close() {
        CancelSubscriptionActivityInput cancelSubscriptionActivityInput = this.activity.get();
        if (cancelSubscriptionActivityInput != null) {
            cancelSubscriptionActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
    public void presentCancellationReasons(List<UserComplaintReasonItem> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        CancelSubscriptionActivityInput cancelSubscriptionActivityInput = this.activity.get();
        if (cancelSubscriptionActivityInput != null) {
            cancelSubscriptionActivityInput.displayCancellationReasons(reasons);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
    public void presentContinueButtonState(boolean enabled) {
        CancelSubscriptionActivityInput cancelSubscriptionActivityInput = this.activity.get();
        if (cancelSubscriptionActivityInput != null) {
            cancelSubscriptionActivityInput.displayContinueButtonState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
    public void presentConfirmationAlert() {
        CancelSubscriptionActivityInput cancelSubscriptionActivityInput = this.activity.get();
        if (cancelSubscriptionActivityInput != null) {
            cancelSubscriptionActivityInput.displayConfirmationAlert();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
    public void presentStoreInstructions() {
        CancelSubscriptionActivityInput cancelSubscriptionActivityInput = this.activity.get();
        if (cancelSubscriptionActivityInput != null) {
            cancelSubscriptionActivityInput.displayStoreInstructions();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
    public void presentWebInstructions() {
        CancelSubscriptionActivityInput cancelSubscriptionActivityInput = this.activity.get();
        if (cancelSubscriptionActivityInput != null) {
            cancelSubscriptionActivityInput.displayWebInstructions();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
    public void presentGooglePlayStartScreen() {
        CancelSubscriptionActivityInput cancelSubscriptionActivityInput = this.activity.get();
        if (cancelSubscriptionActivityInput != null) {
            cancelSubscriptionActivityInput.displayGooglePlayStartScreen();
        }
    }
}
