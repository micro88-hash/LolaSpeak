package com.lolaspeak.lolaspeak.networking.model.purchases;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SubscriptionInfoData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/purchases/SubscriptionInfoData;", "", "isSubscribed", "", "subscriptionSource", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getSubscriptionSource", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SubscriptionInfoData {

    @SerializedName("is_subscribed")
    private final boolean isSubscribed;

    @SerializedName("subscription_source")
    private final String subscriptionSource;

    public static /* synthetic */ SubscriptionInfoData copy$default(SubscriptionInfoData subscriptionInfoData, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = subscriptionInfoData.isSubscribed;
        }
        if ((i & 2) != 0) {
            str = subscriptionInfoData.subscriptionSource;
        }
        return subscriptionInfoData.copy(z, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSubscriptionSource() {
        return this.subscriptionSource;
    }

    public final SubscriptionInfoData copy(boolean isSubscribed, String subscriptionSource) {
        return new SubscriptionInfoData(isSubscribed, subscriptionSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionInfoData)) {
            return false;
        }
        SubscriptionInfoData subscriptionInfoData = (SubscriptionInfoData) other;
        return this.isSubscribed == subscriptionInfoData.isSubscribed && Intrinsics.areEqual(this.subscriptionSource, subscriptionInfoData.subscriptionSource);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.isSubscribed) * 31;
        String str = this.subscriptionSource;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SubscriptionInfoData(isSubscribed=" + this.isSubscribed + ", subscriptionSource=" + this.subscriptionSource + ")";
    }

    public SubscriptionInfoData(boolean z, String str) {
        this.isSubscribed = z;
        this.subscriptionSource = str;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final String getSubscriptionSource() {
        return this.subscriptionSource;
    }
}
