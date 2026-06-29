package com.lolaspeak.lolaspeak.modules.giftpurchase.presenter;

import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchasePresenter.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\fH\u0016J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/presenter/GiftPurchasePresenter;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/presenter/GiftPurchasePresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/activity/GiftPurchaseActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentRepeatTap", "presentPriceData", "annualPrice", "", "threeMonthPrice", "presentOptionsAnimation", "currentOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "presentCloseAlert", "presentPurchaseCompleted", "purchasedDuration", "", "generatedGiftCode", "presentActivationCodeCopy", "presentActivationCodeShare", "presentContinueButtonState", "loading", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchasePresenter implements GiftPurchasePresenterInput {
    private final WeakReference<GiftPurchaseActivityInput> activity;

    public GiftPurchasePresenter(WeakReference<GiftPurchaseActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void close() {
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentRepeatTap() {
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayRepeatTap();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentPriceData(String annualPrice, String threeMonthPrice) {
        Intrinsics.checkNotNullParameter(annualPrice, "annualPrice");
        Intrinsics.checkNotNullParameter(threeMonthPrice, "threeMonthPrice");
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayPriceData(annualPrice, threeMonthPrice);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentOptionsAnimation(OfferDuration currentOfferDuration) {
        Intrinsics.checkNotNullParameter(currentOfferDuration, "currentOfferDuration");
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayOptionsAnimation(currentOfferDuration);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentCloseAlert() {
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayCloseAlert();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentPurchaseCompleted(int purchasedDuration, String generatedGiftCode) {
        Intrinsics.checkNotNullParameter(generatedGiftCode, "generatedGiftCode");
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayPurchaseCompleted(purchasedDuration, generatedGiftCode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentActivationCodeCopy(String generatedGiftCode) {
        Intrinsics.checkNotNullParameter(generatedGiftCode, "generatedGiftCode");
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayActivationCodeCopy(generatedGiftCode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentActivationCodeShare(int purchasedDuration, String generatedGiftCode) {
        Intrinsics.checkNotNullParameter(generatedGiftCode, "generatedGiftCode");
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayActivationCodeShare(purchasedDuration, generatedGiftCode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.presenter.GiftPurchasePresenterInput
    public void presentContinueButtonState(boolean loading) {
        GiftPurchaseActivityInput giftPurchaseActivityInput = this.activity.get();
        if (giftPurchaseActivityInput != null) {
            giftPurchaseActivityInput.displayContinueButtonState(loading);
        }
    }
}
