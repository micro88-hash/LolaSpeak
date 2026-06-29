package com.lolaspeak.lolaspeak.modules.main.activity;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: MainActivityInput.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\bH&J\b\u0010\u001e\u001a\u00020\u0003H&J(\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H&J\b\u0010'\u001a\u00020\u0003H&J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010-\u001a\u00020\u0003H&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\b\u00100\u001a\u00020\u0003H&J\b\u00101\u001a\u00020\u0003H&J\b\u00102\u001a\u00020\u0003H&J\b\u00103\u001a\u00020\u0003H&J\u0010\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\bH&¨\u00066À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/activity/MainActivityInput;", "", "displayNavigationState", "", "state", "Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "displayAuthorizedWithLink", "email", "", "displayLanguageActivity", "displayGetStartedActivity", "displayOnboardingActivity", "displayFirstLaunchActivity", "showLoader", "hideLoader", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayWinbackOffer", "isFirstOffer", "", "showMinimalVersionAlert", "showNewestVersionAlert", "openGooglePlayUpdatePage", "displayTabs", "displayLoaderTitle", "title", "showProgress", "displayLoaderMessage", "message", "hidePaywallBadge", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "", "hideGiftBadge", "showGiftBadge", "image", "text", "paywallRequestedFromChildFragment", "displayGiftForYouModal", "giftPurchaseRequestedFromChildFragment", "firstLoadStarted", "firstLoadCompleted", "displayProfileStreak", "displayMainActivityRestart", "displayWordsToLearn", "displayDailyWidgetUpdate", "displaySuccessScreen", "successVideoUrl", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface MainActivityInput {
    void displayAuthorizedWithLink(String email);

    void displayDailyWidgetUpdate();

    void displayFirstLaunchActivity();

    void displayGetStartedActivity();

    void displayGiftForYouModal(Source source);

    void displayLanguageActivity();

    void displayLoaderMessage(String message);

    void displayLoaderTitle(String title, boolean showProgress);

    void displayMainActivityRestart();

    void displayNavigationState(TabItemState state);

    void displayOnboardingActivity();

    void displayPaywall(Source source);

    void displayProfileStreak();

    void displaySuccessScreen(String successVideoUrl);

    void displayTabs();

    void displayWinbackOffer(Source source, boolean isFirstOffer);

    void displayWordsToLearn();

    void firstLoadCompleted();

    void firstLoadStarted();

    void giftPurchaseRequestedFromChildFragment();

    void hideGiftBadge();

    void hideLoader();

    void hidePaywallBadge();

    void openGooglePlayUpdatePage();

    void paywallRequestedFromChildFragment(Source source);

    void showGiftBadge(String image, String text);

    void showLoader();

    void showMinimalVersionAlert();

    void showNewestVersionAlert();

    void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount);
}
