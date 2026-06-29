package com.lolaspeak.lolaspeak.modules.main.router;

import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import kotlin.Metadata;

/* compiled from: MainRouterInput.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/router/MainRouterInput;", "", "openLanguageActivity", "", "openGetStartedActivity", "openOnboardingActivity", "openFirstLaunchActivity", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openWinbackOffer", "isFirstOffer", "", "openGiftForYouModal", "openProfileStreak", "restartMainActivity", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface MainRouterInput {
    void openFirstLaunchActivity();

    void openGetStartedActivity();

    void openGiftForYouModal(Source source);

    void openGiftPurchaseScreen();

    void openLanguageActivity();

    void openOnboardingActivity();

    void openPaywall(Source source);

    void openProfileStreak();

    void openWinbackOffer(Source source, boolean isFirstOffer);

    void restartMainActivity();
}
