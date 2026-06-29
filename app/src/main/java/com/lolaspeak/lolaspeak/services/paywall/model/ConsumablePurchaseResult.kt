package com.lolaspeak.lolaspeak.services.paywall.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConsumablePurchaseResult.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/paywall/model/ConsumablePurchaseResult;", "", "success", "", "orderId", "", "userCancelled", "<init>", "(ZLjava/lang/String;Z)V", "getSuccess", "()Z", "getOrderId", "()Ljava/lang/String;", "getUserCancelled", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ConsumablePurchaseResult {
    private final String orderId;
    private final boolean success;
    private final boolean userCancelled;

    public static /* synthetic */ ConsumablePurchaseResult copy$default(ConsumablePurchaseResult consumablePurchaseResult, boolean z, String str, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = consumablePurchaseResult.success;
        }
        if ((i & 2) != 0) {
            str = consumablePurchaseResult.orderId;
        }
        if ((i & 4) != 0) {
            z2 = consumablePurchaseResult.userCancelled;
        }
        return consumablePurchaseResult.copy(z, str, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getUserCancelled() {
        return this.userCancelled;
    }

    public final ConsumablePurchaseResult copy(boolean success, String orderId, boolean userCancelled) {
        return new ConsumablePurchaseResult(success, orderId, userCancelled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsumablePurchaseResult)) {
            return false;
        }
        ConsumablePurchaseResult consumablePurchaseResult = (ConsumablePurchaseResult) other;
        return this.success == consumablePurchaseResult.success && Intrinsics.areEqual(this.orderId, consumablePurchaseResult.orderId) && this.userCancelled == consumablePurchaseResult.userCancelled;
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.success) * 31;
        String str = this.orderId;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.userCancelled);
    }

    public String toString() {
        return "ConsumablePurchaseResult(success=" + this.success + ", orderId=" + this.orderId + ", userCancelled=" + this.userCancelled + ")";
    }

    public ConsumablePurchaseResult(boolean z, String str, boolean z2) {
        this.success = z;
        this.orderId = str;
        this.userCancelled = z2;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final boolean getUserCancelled() {
        return this.userCancelled;
    }
}
