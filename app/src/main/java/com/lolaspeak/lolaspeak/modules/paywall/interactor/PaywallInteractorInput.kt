package com.lolaspeak.lolaspeak.modules.paywall.interactor;

import android.app.Activity;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import kotlin.Metadata;

/* compiled from: PaywallInteractorInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/interactor/PaywallInteractorInput;", "", "initialize", "", "requestPayment", "activity", "Landroid/app/Activity;", "requestPaywallOptionsModal", "requestOfferByDuration", "offerDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "resetOfferDuration", "requestPrivacyPolicy", "requestTermsAndConditions", "closeButtonClick", "requestClose", "onScroll", "requestPriceAndDurationTextUpdate", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PaywallInteractorInput {
    void closeButtonClick();

    void initialize();

    void onScroll();

    void requestClose();

    void requestOfferByDuration(OfferDuration offerDuration);

    void requestPayment(Activity activity);

    void requestPaywallOptionsModal();

    void requestPriceAndDurationTextUpdate(OfferDuration offerDuration);

    void requestPrivacyPolicy();

    void requestTermsAndConditions();

    void resetOfferDuration();
}
