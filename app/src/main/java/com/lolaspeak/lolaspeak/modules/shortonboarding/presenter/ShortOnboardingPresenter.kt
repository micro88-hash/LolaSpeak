package com.lolaspeak.lolaspeak.modules.shortonboarding.presenter;

import com.lolaspeak.lolaspeak.modules.shortonboarding.activity.ShortOnboardingActivityInput;
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShortOnboardingPresenter.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shortonboarding/presenter/ShortOnboardingPresenter;", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/presenter/ShortOnboardingPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/activity/ShortOnboardingActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "displayPages", "", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/shortonboarding/model/ShortOnboardingPageItem;", "presentPage", "index", "", "presentWhatYouGetPaging", "presentFreeTrialEnabled", "presentPaywall", "presentLanguagesActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShortOnboardingPresenter implements ShortOnboardingPresenterInput {
    private final WeakReference<ShortOnboardingActivityInput> activity;

    public ShortOnboardingPresenter(WeakReference<ShortOnboardingActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
    public void displayPages(List<ShortOnboardingPageItem> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        ShortOnboardingActivityInput shortOnboardingActivityInput = this.activity.get();
        if (shortOnboardingActivityInput != null) {
            shortOnboardingActivityInput.displayPages(pages);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
    public void presentPage(int index) {
        ShortOnboardingActivityInput shortOnboardingActivityInput = this.activity.get();
        if (shortOnboardingActivityInput != null) {
            shortOnboardingActivityInput.displayPage(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
    public void presentWhatYouGetPaging(int index) {
        ShortOnboardingActivityInput shortOnboardingActivityInput = this.activity.get();
        if (shortOnboardingActivityInput != null) {
            shortOnboardingActivityInput.displayWhatYouGetPaging(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
    public void presentFreeTrialEnabled(int index) {
        ShortOnboardingActivityInput shortOnboardingActivityInput = this.activity.get();
        if (shortOnboardingActivityInput != null) {
            shortOnboardingActivityInput.displayFreeTrialEnabled(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
    public void presentPaywall() {
        ShortOnboardingActivityInput shortOnboardingActivityInput = this.activity.get();
        if (shortOnboardingActivityInput != null) {
            shortOnboardingActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
    public void presentLanguagesActivity() {
        ShortOnboardingActivityInput shortOnboardingActivityInput = this.activity.get();
        if (shortOnboardingActivityInput != null) {
            shortOnboardingActivityInput.displayLanguagesActivity();
        }
    }
}
