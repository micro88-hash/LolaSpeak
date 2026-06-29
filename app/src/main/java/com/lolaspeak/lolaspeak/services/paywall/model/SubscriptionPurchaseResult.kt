package com.lolaspeak.lolaspeak.services.paywall.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* compiled from: SubscriptionPurchaseResult.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/SubscriptionPurchaseResult;", "", "success", "", "userCancelled", "<init>", "(ZZ)V", "getSuccess", "()Z", "getUserCancelled", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SubscriptionPurchaseResult {
    private final boolean success;
    private final boolean userCancelled;

    public static /* synthetic */ SubscriptionPurchaseResult copy$default(SubscriptionPurchaseResult subscriptionPurchaseResult, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = subscriptionPurchaseResult.success;
        }
        if ((i & 2) != 0) {
            z2 = subscriptionPurchaseResult.userCancelled;
        }
        return subscriptionPurchaseResult.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getUserCancelled() {
        return this.userCancelled;
    }

    public final SubscriptionPurchaseResult copy(boolean success, boolean userCancelled) {
        return new SubscriptionPurchaseResult(success, userCancelled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionPurchaseResult)) {
            return false;
        }
        SubscriptionPurchaseResult subscriptionPurchaseResult = (SubscriptionPurchaseResult) other;
        return this.success == subscriptionPurchaseResult.success && this.userCancelled == subscriptionPurchaseResult.userCancelled;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.success) * 31) + Boolean.hashCode(this.userCancelled);
    }

    public String toString() {
        return "SubscriptionPurchaseResult(success=" + this.success + ", userCancelled=" + this.userCancelled + ")";
    }

    public SubscriptionPurchaseResult(boolean z, boolean z2) {
        this.success = z;
        this.userCancelled = z2;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final boolean getUserCancelled() {
        return this.userCancelled;
    }
}
