package com.lolaspeak.lolaspeak.modules.main.presenter;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: MainPresenterInput.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0003H&J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0014H&J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\bH&J\b\u0010\u001e\u001a\u00020\u0003H&J(\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H&J\b\u0010'\u001a\u00020\u0003H&J\u0018\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH&J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010,\u001a\u00020\u0003H&J\b\u0010-\u001a\u00020\u0003H&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\u0010\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\bH&¨\u00062À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/presenter/MainPresenterInput;", "", "presentNavigationState", "", "state", "Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "presentAuthorizedWithLink", "email", "", "presentLanguageActivity", "presentGetStartedActivity", "presentOnboardingActivity", "presentFirstLaunchActivity", "showLoader", "hideLoader", "presentPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentWinbackOffer", "isFirstOffer", "", "presentMinimalVersionAlert", "presentNewestVersionAlert", "presentUpdate", "presentTabs", "presentLoaderTitle", "title", "showProgress", "presentLoaderMessage", "message", "hidePaywallBadge", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "", "hideGiftBadge", "showGiftBadge", "image", "text", "presentGiftForYouModal", "presentProfileStreak", "presentMainActivityRestart", "presentWordsToLearn", "presentDailyWidgetUpdate", "presentSuccessScreen", "successVideoUrl", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface MainPresenterInput {
    void hideGiftBadge();

    void hideLoader();

    void hidePaywallBadge();

    void presentAuthorizedWithLink(String email);

    void presentDailyWidgetUpdate();

    void presentFirstLaunchActivity();

    void presentGetStartedActivity();

    void presentGiftForYouModal(Source source);

    void presentLanguageActivity();

    void presentLoaderMessage(String message);

    void presentLoaderTitle(String title, boolean showProgress);

    void presentMainActivityRestart();

    void presentMinimalVersionAlert();

    void presentNavigationState(TabItemState state);

    void presentNewestVersionAlert();

    void presentOnboardingActivity();

    void presentPaywall(Source source);

    void presentProfileStreak();

    void presentSuccessScreen(String successVideoUrl);

    void presentTabs();

    void presentUpdate();

    void presentWinbackOffer(Source source, boolean isFirstOffer);

    void presentWordsToLearn();

    void showGiftBadge(String image, String text);

    void showLoader();

    void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount);
}
