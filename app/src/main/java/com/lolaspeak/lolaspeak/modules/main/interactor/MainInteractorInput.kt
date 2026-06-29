package com.lolaspeak.lolaspeak.modules.main.interactor;

import android.net.Uri;
import com.google.firebase.auth.EmailAuthProvider;
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource;
import kotlin.Metadata;

/* compiled from: MainInteractorInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0003H&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u001eH&¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/interactor/MainInteractorInput;", "", "requestNavigationState", "", "state", "Lcom/lolaspeak/lolaspeak/modules/main/model/TabItemState;", "initialize", "checkOnboardingOnNewIntent", "requestContinueWithoutUpdate", "requestAuthorizeByEmailLink", "emailLink", "Landroid/net/Uri;", "hideLoader", "successScreenVideoFinished", "requestUpdate", "trackApplicationOpenedFromNotificationEvent", "notificationText", "", "stopLoaderAnimation", "requestPaywallUpdate", "paywallBadgeTimeExpired", "requestPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "firstLoadStarted", "firstLoadCompleted", "requestProfileStreak", "requestWordsToLearn", "requestDailyWidgetUpdate", "trackWidgetAppOpenedEvent", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/WidgetAppOpenedSource;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface MainInteractorInput {
    void checkOnboardingOnNewIntent();

    void firstLoadCompleted();

    void firstLoadStarted();

    void hideLoader();

    void initialize();

    void paywallBadgeTimeExpired();

    void requestAuthorizeByEmailLink(Uri emailLink);

    void requestContinueWithoutUpdate();

    void requestDailyWidgetUpdate();

    void requestNavigationState(TabItemState state);

    void requestPaywall(Source source);

    void requestPaywallUpdate();

    void requestProfileStreak();

    void requestUpdate();

    void requestWordsToLearn();

    void stopLoaderAnimation();

    void successScreenVideoFinished();

    void trackApplicationOpenedFromNotificationEvent(String notificationText);

    void trackWidgetAppOpenedEvent(WidgetAppOpenedSource source);
}
