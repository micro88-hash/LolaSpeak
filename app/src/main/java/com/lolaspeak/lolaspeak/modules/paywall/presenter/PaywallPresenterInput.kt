package com.lolaspeak.lolaspeak.modules.paywall.presenter;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import kotlin.Metadata;

/* compiled from: PaywallPresenterInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&JP\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0005H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0005H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J8\u0010\u001f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H&J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0013H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0010H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0013H&J\b\u0010/\u001a\u00020\u0003H&J \u00100\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u000eH&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&¨\u00065À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/presenter/PaywallPresenterInput;", "", "presentFullPriceOfferScreen", "", "isFreeTrialAvailable", "", "isDualOptionPaywall", "presentSpecialOfferScreen", "presentBestOfferScreen", "presentOfferTimer", "expiresMillis", "", "presentFullPriceOfferData", "shortOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "shortOfferPrice", "", "shortOfferPricePerMonthOrWeek", "shortOfferTrialPeriod", "", "longOfferDuration", "longOfferPrice", "longOfferPricePerMonthOrWeek", "longOfferTrialPeriod", "longSubscribeButtonText", "presentFreeTrialContinueButton", "trialPeriod", "longText", "presentSubscribeButton", "presentContinueButton", "presentNormalCloseButtons", "presentSpecialOfferData", "longOfferBasePrice", "longOfferPricePerMonth", "presentBestOfferData", "presentDiscountAnimation", "discount", "presentRepeatTap", "presentPaywallOptionsModal", "hidePaywallOptions", "presentTermsAndConditions", "presentPrivacyPolicy", "presentConfirmationAlert", "presentSuccessScreen", "successVideoUrl", "setActivityResult", "result", "closeActivity", "presentPriceAndDurationText", "price", "offerDuration", "presentFirstPaywallClosedBroadcast", "presentLanguagesActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PaywallPresenterInput {
    void closeActivity();

    void hidePaywallOptions();

    void presentBestOfferData(String longOfferPrice, String longOfferBasePrice);

    void presentBestOfferScreen();

    void presentConfirmationAlert();

    void presentContinueButton();

    void presentDiscountAnimation(int discount);

    void presentFirstPaywallClosedBroadcast();

    void presentFreeTrialContinueButton(int trialPeriod, boolean longText);

    void presentFullPriceOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, String shortOfferPricePerMonthOrWeek, int shortOfferTrialPeriod, OfferDuration longOfferDuration, String longOfferPrice, String longOfferPricePerMonthOrWeek, int longOfferTrialPeriod, boolean longSubscribeButtonText);

    void presentFullPriceOfferScreen(boolean isFreeTrialAvailable, boolean isDualOptionPaywall);

    void presentLanguagesActivity();

    void presentNormalCloseButtons();

    void presentOfferTimer(long expiresMillis);

    void presentPaywallOptionsModal();

    void presentPriceAndDurationText(int trialPeriod, String price, OfferDuration offerDuration);

    void presentPrivacyPolicy();

    void presentRepeatTap();

    void presentSpecialOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, OfferDuration longOfferDuration, String longOfferPrice, String longOfferBasePrice, String longOfferPricePerMonth);

    void presentSpecialOfferScreen();

    void presentSubscribeButton();

    void presentSuccessScreen(String successVideoUrl);

    void presentTermsAndConditions();

    void setActivityResult(int result);
}
