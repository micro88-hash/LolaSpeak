package com.lolaspeak.lolaspeak.modules.paywall.activity;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import kotlin.Metadata;

/* compiled from: PaywallActivityInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&JP\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0005H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0005H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J8\u0010\u001f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H&J\u0018\u0010\"\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H&J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0013H&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\b\u0010'\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u0003H&J\b\u0010)\u001a\u00020\u0003H&J\b\u0010*\u001a\u00020\u0003H&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0010H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0013H&J\b\u0010/\u001a\u00020\u0003H&J \u00100\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u000eH&J\b\u00103\u001a\u00020\u0003H&J\b\u00104\u001a\u00020\u0003H&¨\u00065À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivityInput;", "", "displayFullPriceOfferScreen", "", "isFreeTrialAvailable", "", "isDualOptionPaywall", "displaySpecialOfferScreen", "displayBestOfferScreen", "displayOfferTimer", "expiresMillis", "", "displayFullPriceOfferData", "shortOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "shortOfferPrice", "", "shortOfferPricePerMonthOrWeek", "shortOfferTrialPeriod", "", "longOfferDuration", "longOfferPrice", "longOfferPricePerMonthOrWeek", "longOfferTrialPeriod", "longSubscribeButtonText", "displayFreeTrialContinueButton", "trialPeriod", "longText", "displaySubscribeButton", "displayContinueButton", "displayNormalCloseButtons", "displaySpecialOfferData", "longOfferBasePrice", "longOfferPricePerMonth", "displayBestOfferData", "displayDiscountAnimation", "discount", "displayRepeatTap", "displayPaywallOptionsModal", "hidePaywallOptions", "displayTermsAndConditions", "displayPrivacyPolicy", "displayConfirmationAlert", "displaySuccessScreen", "successVideoUrl", "setActivityResult", "result", "closeActivity", "displayPriceAndDurationText", "price", "offerDuration", "displayFirstPaywallClosedBroadcast", "displayLanguagesActivity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PaywallActivityInput {
    void closeActivity();

    void displayBestOfferData(String longOfferPrice, String longOfferBasePrice);

    void displayBestOfferScreen();

    void displayConfirmationAlert();

    void displayContinueButton();

    void displayDiscountAnimation(int discount);

    void displayFirstPaywallClosedBroadcast();

    void displayFreeTrialContinueButton(int trialPeriod, boolean longText);

    void displayFullPriceOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, String shortOfferPricePerMonthOrWeek, int shortOfferTrialPeriod, OfferDuration longOfferDuration, String longOfferPrice, String longOfferPricePerMonthOrWeek, int longOfferTrialPeriod, boolean longSubscribeButtonText);

    void displayFullPriceOfferScreen(boolean isFreeTrialAvailable, boolean isDualOptionPaywall);

    void displayLanguagesActivity();

    void displayNormalCloseButtons();

    void displayOfferTimer(long expiresMillis);

    void displayPaywallOptionsModal();

    void displayPriceAndDurationText(int trialPeriod, String price, OfferDuration offerDuration);

    void displayPrivacyPolicy();

    void displayRepeatTap();

    void displaySpecialOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, OfferDuration longOfferDuration, String longOfferPrice, String longOfferBasePrice, String longOfferPricePerMonth);

    void displaySpecialOfferScreen();

    void displaySubscribeButton();

    void displaySuccessScreen(String successVideoUrl);

    void displayTermsAndConditions();

    void hidePaywallOptions();

    void setActivityResult(int result);
}
