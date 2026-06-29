package com.lolaspeak.lolaspeak.modules.giftpurchase.interactor;

import android.app.Activity;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import kotlin.Metadata;

/* compiled from: GiftPurchaseInteractorInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/interactor/GiftPurchaseInteractorInput;", "", "initialize", "", "requestToClose", "close", "requestOfferByDuration", "offerDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "requestPayment", "activity", "Landroid/app/Activity;", "requestActivationCodeCopy", "requestActivationCodeShare", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GiftPurchaseInteractorInput {
    void close();

    void initialize();

    void requestActivationCodeCopy();

    void requestActivationCodeShare();

    void requestOfferByDuration(OfferDuration offerDuration);

    void requestPayment(Activity activity);

    void requestToClose();
}
