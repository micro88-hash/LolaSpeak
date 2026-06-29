package com.lolaspeak.lolaspeak.modules.winbackoffer.presenter;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WinbackOfferPresenter.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0016\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\bH\u0016J\u0010\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u001dH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/winbackoffer/presenter/WinbackOfferPresenter;", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/presenter/WinbackOfferPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/activity/WinbackOfferActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentFeedbackScreen", "presentCancellationReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "presentFeedbackNextButtonState", "enabled", "", "presentSubscriptionScreen", "presentOnlyOffer", "presentLoaderState", "visible", "presentPrivacyPolicy", "presentTermsAndConditions", "presentDiscountImage", "discount", "", "presentDiscountImageAnimation", "presentFullPrice", "price", "", "presentPricePerWeek", "pricePerWeek", "presentOfferTimer", "expiresMillis", "", "presentGratitudeBanner", "presentSuccessScreen", "successVideoUrl", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WinbackOfferPresenter implements WinbackOfferPresenterInput {
    private final WeakReference<WinbackOfferActivityInput> activity;

    public WinbackOfferPresenter(WeakReference<WinbackOfferActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void close() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentFeedbackScreen() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayFeedbackScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentCancellationReasons(List<UserComplaintReasonItem> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayCancellationReasons(reasons);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentFeedbackNextButtonState(boolean enabled) {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayFeedbackNextButtonState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentSubscriptionScreen() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displaySubscriptionScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentOnlyOffer() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayOnlyOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentLoaderState(boolean visible) {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentPrivacyPolicy() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayPrivacyPolicy();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentTermsAndConditions() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayTermsAndConditions();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentDiscountImage(int discount) {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayDiscountImage(discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentDiscountImageAnimation() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayDiscountImageAnimation();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentFullPrice(String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayFullPrice(price);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentPricePerWeek(String pricePerWeek) {
        Intrinsics.checkNotNullParameter(pricePerWeek, "pricePerWeek");
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayPricePerWeek(pricePerWeek);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentOfferTimer(long expiresMillis) {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayOfferTimer(expiresMillis);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentGratitudeBanner() {
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displayGratitudeBanner();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
    public void presentSuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        WinbackOfferActivityInput winbackOfferActivityInput = this.activity.get();
        if (winbackOfferActivityInput != null) {
            winbackOfferActivityInput.displaySuccessScreen(successVideoUrl);
        }
    }
}
