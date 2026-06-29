package com.lolaspeak.lolaspeak.modules.universalfeedback.presenter;

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UniversalFeedbackPresenter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/presenter/UniversalFeedbackPresenter;", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/presenter/UniversalFeedbackPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/activity/UniversalFeedbackActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentUserComplaintReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "presentNoComplaintReasons", "presentContinueButtonState", "enabled", "", "presentActivityResult", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UniversalFeedbackPresenter implements UniversalFeedbackPresenterInput {
    private final WeakReference<UniversalFeedbackActivityInput> activity;

    public UniversalFeedbackPresenter(WeakReference<UniversalFeedbackActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
    public void close() {
        UniversalFeedbackActivityInput universalFeedbackActivityInput = this.activity.get();
        if (universalFeedbackActivityInput != null) {
            universalFeedbackActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
    public void presentUserComplaintReasons(List<UserComplaintReasonItem> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        UniversalFeedbackActivityInput universalFeedbackActivityInput = this.activity.get();
        if (universalFeedbackActivityInput != null) {
            universalFeedbackActivityInput.displayUserComplaintReasons(reasons);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
    public void presentNoComplaintReasons() {
        UniversalFeedbackActivityInput universalFeedbackActivityInput = this.activity.get();
        if (universalFeedbackActivityInput != null) {
            universalFeedbackActivityInput.displayNoComplaintReasons();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
    public void presentContinueButtonState(boolean enabled) {
        UniversalFeedbackActivityInput universalFeedbackActivityInput = this.activity.get();
        if (universalFeedbackActivityInput != null) {
            universalFeedbackActivityInput.displayContinueButtonState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
    public void presentActivityResult() {
        UniversalFeedbackActivityInput universalFeedbackActivityInput = this.activity.get();
        if (universalFeedbackActivityInput != null) {
            universalFeedbackActivityInput.displayActivityResult();
        }
    }
}
