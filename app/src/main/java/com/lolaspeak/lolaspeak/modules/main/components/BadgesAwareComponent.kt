package com.lolaspeak.lolaspeak.modules.main.components;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import kotlin.Metadata;

/* compiled from: BadgesAwareComponent.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J(\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH&J\b\u0010\u0016\u001a\u00020\u0003H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/components/BadgesAwareComponent;", "", "showPaywallBadge", "", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "", "expirationMillis", "", "discount", "", "updatePaywallBadgeTimer", "hours", "", "minutes", "seconds", "warning", "hidePaywallBadge", "showGiftBadge", "image", "text", "hideGiftBadge", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface BadgesAwareComponent {
    void hideGiftBadge();

    void hidePaywallBadge();

    void showGiftBadge(String image, String text);

    void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount);

    void updatePaywallBadgeTimer(String hours, String minutes, String seconds, boolean warning);
}
