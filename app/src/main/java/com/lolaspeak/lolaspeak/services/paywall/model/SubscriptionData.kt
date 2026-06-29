package com.lolaspeak.lolaspeak.services.paywall.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SubscriptionData.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionData;", "", "isSubscribed", "", "subscriptionSource", "Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource;", "<init>", "(ZLcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource;)V", "()V", "()Z", "getSubscriptionSource", "()Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionSource;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SubscriptionData {
    private final boolean isSubscribed;
    private final SubscriptionSource subscriptionSource;

    public static /* synthetic */ SubscriptionData copy$default(SubscriptionData subscriptionData, boolean z, SubscriptionSource subscriptionSource, int i, Object obj) {
        if ((i & 1) != 0) {
            z = subscriptionData.isSubscribed;
        }
        if ((i & 2) != 0) {
            subscriptionSource = subscriptionData.subscriptionSource;
        }
        return subscriptionData.copy(z, subscriptionSource);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    /* renamed from: component2, reason: from getter */
    public final SubscriptionSource getSubscriptionSource() {
        return this.subscriptionSource;
    }

    public final SubscriptionData copy(boolean isSubscribed, SubscriptionSource subscriptionSource) {
        Intrinsics.checkNotNullParameter(subscriptionSource, "subscriptionSource");
        return new SubscriptionData(isSubscribed, subscriptionSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionData)) {
            return false;
        }
        SubscriptionData subscriptionData = (SubscriptionData) other;
        return this.isSubscribed == subscriptionData.isSubscribed && this.subscriptionSource == subscriptionData.subscriptionSource;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isSubscribed) * 31) + this.subscriptionSource.hashCode();
    }

    public String toString() {
        return "SubscriptionData(isSubscribed=" + this.isSubscribed + ", subscriptionSource=" + this.subscriptionSource + ")";
    }

    public SubscriptionData(boolean z, SubscriptionSource subscriptionSource) {
        Intrinsics.checkNotNullParameter(subscriptionSource, "subscriptionSource");
        this.isSubscribed = z;
        this.subscriptionSource = subscriptionSource;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final SubscriptionSource getSubscriptionSource() {
        return this.subscriptionSource;
    }

    public SubscriptionData() {
        this(false, SubscriptionSource.UNDEFINED);
    }
}
