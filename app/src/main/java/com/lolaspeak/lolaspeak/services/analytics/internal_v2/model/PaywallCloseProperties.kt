package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaywallCloseProperties.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PaywallCloseProperties;", "", "paywallSessionId", "", "paywallTotalTimeSeconds", "", "<init>", "(Ljava/lang/String;F)V", "getPaywallSessionId", "()Ljava/lang/String;", "getPaywallTotalTimeSeconds", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PaywallCloseProperties {

    @SerializedName("paywall_session_id")
    private final String paywallSessionId;

    @SerializedName("paywall_total_time_seconds")
    private final float paywallTotalTimeSeconds;

    public static /* synthetic */ PaywallCloseProperties copy$default(PaywallCloseProperties paywallCloseProperties, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paywallCloseProperties.paywallSessionId;
        }
        if ((i & 2) != 0) {
            f = paywallCloseProperties.paywallTotalTimeSeconds;
        }
        return paywallCloseProperties.copy(str, f);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPaywallSessionId() {
        return this.paywallSessionId;
    }

    /* renamed from: component2, reason: from getter */
    public final float getPaywallTotalTimeSeconds() {
        return this.paywallTotalTimeSeconds;
    }

    public final PaywallCloseProperties copy(String paywallSessionId, float paywallTotalTimeSeconds) {
        Intrinsics.checkNotNullParameter(paywallSessionId, "paywallSessionId");
        return new PaywallCloseProperties(paywallSessionId, paywallTotalTimeSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaywallCloseProperties)) {
            return false;
        }
        PaywallCloseProperties paywallCloseProperties = (PaywallCloseProperties) other;
        return Intrinsics.areEqual(this.paywallSessionId, paywallCloseProperties.paywallSessionId) && Float.compare(this.paywallTotalTimeSeconds, paywallCloseProperties.paywallTotalTimeSeconds) == 0;
    }

    public int hashCode() {
        return (this.paywallSessionId.hashCode() * 31) + Float.hashCode(this.paywallTotalTimeSeconds);
    }

    public String toString() {
        return "PaywallCloseProperties(paywallSessionId=" + this.paywallSessionId + ", paywallTotalTimeSeconds=" + this.paywallTotalTimeSeconds + ")";
    }

    public PaywallCloseProperties(String paywallSessionId, float f) {
        Intrinsics.checkNotNullParameter(paywallSessionId, "paywallSessionId");
        this.paywallSessionId = paywallSessionId;
        this.paywallTotalTimeSeconds = f;
    }

    public final String getPaywallSessionId() {
        return this.paywallSessionId;
    }

    public final float getPaywallTotalTimeSeconds() {
        return this.paywallTotalTimeSeconds;
    }
}
