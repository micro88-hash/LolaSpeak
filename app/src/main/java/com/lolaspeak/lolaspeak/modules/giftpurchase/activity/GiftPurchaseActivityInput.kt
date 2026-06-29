package com.lolaspeak.lolaspeak.modules.giftpurchase.activity;

import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import kotlin.Metadata;

/* compiled from: GiftPurchaseActivityInput.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/activity/GiftPurchaseActivityInput;", "", "close", "", "displayRepeatTap", "displayPriceData", "annualPrice", "", "threeMonthPrice", "displayOptionsAnimation", "currentOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "displayCloseAlert", "displayPurchaseCompleted", "purchasedDuration", "", "generatedGiftCode", "displayActivationCodeCopy", "displayActivationCodeShare", "displayContinueButtonState", "loading", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GiftPurchaseActivityInput {
    void close();

    void displayActivationCodeCopy(String generatedGiftCode);

    void displayActivationCodeShare(int purchasedDuration, String generatedGiftCode);

    void displayCloseAlert();

    void displayContinueButtonState(boolean loading);

    void displayOptionsAnimation(OfferDuration currentOfferDuration);

    void displayPriceData(String annualPrice, String threeMonthPrice);

    void displayPurchaseCompleted(int purchasedDuration, String generatedGiftCode);

    void displayRepeatTap();
}
