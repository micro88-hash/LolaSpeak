package com.lolaspeak.lolaspeak.modules.paywall.presenter;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallPresenter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016JP\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\nH\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\nH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\bH\u0016J8\u0010$\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0016J\u0018\u0010'\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H\u0016J\u0010\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0018H\u0016J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\b\u0010,\u001a\u00020\bH\u0016J\b\u0010-\u001a\u00020\bH\u0016J\b\u0010.\u001a\u00020\bH\u0016J\b\u0010/\u001a\u00020\bH\u0016J\u0010\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\u0015H\u0016J\u0010\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\u0018H\u0016J\b\u00104\u001a\u00020\bH\u0016J \u00105\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0013H\u0016J\b\u00108\u001a\u00020\bH\u0016J\b\u00109\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/presenter/PaywallPresenter;", "Lcom/lolaspeak/lolaspeak/modules/paywall/presenter/PaywallPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentFullPriceOfferScreen", "", "isFreeTrialAvailable", "", "isDualOptionPaywall", "presentSpecialOfferScreen", "presentBestOfferScreen", "presentOfferTimer", "expiresMillis", "", "presentFullPriceOfferData", "shortOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "shortOfferPrice", "", "shortOfferPricePerMonthOrWeek", "shortOfferTrialPeriod", "", "longOfferDuration", "longOfferPrice", "longOfferPricePerMonthOrWeek", "longOfferTrialPeriod", "longSubscribeButtonText", "presentFreeTrialContinueButton", "trialPeriod", "longText", "presentSubscribeButton", "presentContinueButton", "presentNormalCloseButtons", "presentSpecialOfferData", "longOfferBasePrice", "longOfferPricePerMonth", "presentBestOfferData", "presentDiscountAnimation", "discount", "presentRepeatTap", "presentPaywallOptionsModal", "hidePaywallOptions", "presentTermsAndConditions", "presentPrivacyPolicy", "presentConfirmationAlert", "presentSuccessScreen", "successVideoUrl", "setActivityResult", "result", "closeActivity", "presentPriceAndDurationText", "price", "offerDuration", "presentFirstPaywallClosedBroadcast", "presentLanguagesActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallPresenter implements PaywallPresenterInput {
    private final WeakReference<PaywallActivityInput> activity;

    public PaywallPresenter(WeakReference<PaywallActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentFullPriceOfferScreen(boolean isFreeTrialAvailable, boolean isDualOptionPaywall) {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayFullPriceOfferScreen(isFreeTrialAvailable, isDualOptionPaywall);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentSpecialOfferScreen() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displaySpecialOfferScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentBestOfferScreen() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayBestOfferScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentOfferTimer(long expiresMillis) {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayOfferTimer(expiresMillis);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentFullPriceOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, String shortOfferPricePerMonthOrWeek, int shortOfferTrialPeriod, OfferDuration longOfferDuration, String longOfferPrice, String longOfferPricePerMonthOrWeek, int longOfferTrialPeriod, boolean longSubscribeButtonText) {
        Intrinsics.checkNotNullParameter(shortOfferDuration, "shortOfferDuration");
        Intrinsics.checkNotNullParameter(shortOfferPrice, "shortOfferPrice");
        Intrinsics.checkNotNullParameter(shortOfferPricePerMonthOrWeek, "shortOfferPricePerMonthOrWeek");
        Intrinsics.checkNotNullParameter(longOfferDuration, "longOfferDuration");
        Intrinsics.checkNotNullParameter(longOfferPrice, "longOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferPricePerMonthOrWeek, "longOfferPricePerMonthOrWeek");
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayFullPriceOfferData(shortOfferDuration, shortOfferPrice, shortOfferPricePerMonthOrWeek, shortOfferTrialPeriod, longOfferDuration, longOfferPrice, longOfferPricePerMonthOrWeek, longOfferTrialPeriod, longSubscribeButtonText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentFreeTrialContinueButton(int trialPeriod, boolean longText) {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayFreeTrialContinueButton(trialPeriod, longText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentSubscribeButton() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displaySubscribeButton();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentContinueButton() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayContinueButton();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentNormalCloseButtons() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayNormalCloseButtons();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentSpecialOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, OfferDuration longOfferDuration, String longOfferPrice, String longOfferBasePrice, String longOfferPricePerMonth) {
        Intrinsics.checkNotNullParameter(shortOfferDuration, "shortOfferDuration");
        Intrinsics.checkNotNullParameter(shortOfferPrice, "shortOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferDuration, "longOfferDuration");
        Intrinsics.checkNotNullParameter(longOfferPrice, "longOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferBasePrice, "longOfferBasePrice");
        Intrinsics.checkNotNullParameter(longOfferPricePerMonth, "longOfferPricePerMonth");
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displaySpecialOfferData(shortOfferDuration, shortOfferPrice, longOfferDuration, longOfferPrice, longOfferBasePrice, longOfferPricePerMonth);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentBestOfferData(String longOfferPrice, String longOfferBasePrice) {
        Intrinsics.checkNotNullParameter(longOfferPrice, "longOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferBasePrice, "longOfferBasePrice");
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayBestOfferData(longOfferPrice, longOfferBasePrice);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentDiscountAnimation(int discount) {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayDiscountAnimation(discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentRepeatTap() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayRepeatTap();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentPaywallOptionsModal() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayPaywallOptionsModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void hidePaywallOptions() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.hidePaywallOptions();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentTermsAndConditions() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayTermsAndConditions();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentPrivacyPolicy() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayPrivacyPolicy();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentConfirmationAlert() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayConfirmationAlert();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentSuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displaySuccessScreen(successVideoUrl);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void setActivityResult(int result) {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.setActivityResult(-1);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void closeActivity() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.closeActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentPriceAndDurationText(int trialPeriod, String price, OfferDuration offerDuration) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayPriceAndDurationText(trialPeriod, price, offerDuration);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentFirstPaywallClosedBroadcast() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayFirstPaywallClosedBroadcast();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
    public void presentLanguagesActivity() {
        PaywallActivityInput paywallActivityInput = this.activity.get();
        if (paywallActivityInput != null) {
            paywallActivityInput.displayLanguagesActivity();
        }
    }
}
