package com.lolaspeak.lolaspeak.modules.familyplanadd.presenter;

import com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanAddPresenter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanadd/presenter/FamilyPlanAddPresenter;", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/presenter/FamilyPlanAddPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/activity/FamilyPlanAddActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentSendButtonState", "enabled", "", "presentButtonLoader", "visible", "presentIncorrectEmailBanner", "presentHideKeyboard", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanAddPresenter implements FamilyPlanAddPresenterInput {
    private final WeakReference<FamilyPlanAddActivityInput> activity;

    public FamilyPlanAddPresenter(WeakReference<FamilyPlanAddActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput
    public void close() {
        FamilyPlanAddActivityInput familyPlanAddActivityInput = this.activity.get();
        if (familyPlanAddActivityInput != null) {
            familyPlanAddActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput
    public void presentSendButtonState(boolean enabled) {
        FamilyPlanAddActivityInput familyPlanAddActivityInput = this.activity.get();
        if (familyPlanAddActivityInput != null) {
            familyPlanAddActivityInput.displaySendButtonState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput
    public void presentButtonLoader(boolean visible) {
        FamilyPlanAddActivityInput familyPlanAddActivityInput = this.activity.get();
        if (familyPlanAddActivityInput != null) {
            familyPlanAddActivityInput.displayButtonLoader(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput
    public void presentIncorrectEmailBanner() {
        FamilyPlanAddActivityInput familyPlanAddActivityInput = this.activity.get();
        if (familyPlanAddActivityInput != null) {
            familyPlanAddActivityInput.displayIncorrectEmailBanner();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput
    public void presentHideKeyboard() {
        FamilyPlanAddActivityInput familyPlanAddActivityInput = this.activity.get();
        if (familyPlanAddActivityInput != null) {
            familyPlanAddActivityInput.displayHideKeyboard();
        }
    }
}
