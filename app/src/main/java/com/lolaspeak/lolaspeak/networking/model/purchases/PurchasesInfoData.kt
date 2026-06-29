package com.lolaspeak.lolaspeak.networking.model.purchases;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PurchasesInfoData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ:\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/purchases/PurchasesInfoData;", "", "isSubscribed", "", "isAbleToGetDiscountAfterTrial", "discountExpirationDate", "", "winBackDiscountExpirationDate", "<init>", "(ZZLjava/lang/Long;Ljava/lang/Long;)V", "()Z", "getDiscountExpirationDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWinBackDiscountExpirationDate", "component1", "component2", "component3", "component4", "copy", "(ZZLjava/lang/Long;Ljava/lang/Long;)Lcom/lolaspeak/lolaspeak/networking/model/purchases/PurchasesInfoData;", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PurchasesInfoData {

    @SerializedName("discount_expiration_date")
    private final Long discountExpirationDate;

    @SerializedName("is_able_to_get_discount_after_trial")
    private final boolean isAbleToGetDiscountAfterTrial;

    @SerializedName("is_subscribed")
    private final boolean isSubscribed;

    @SerializedName("winback_discount_expiration_date")
    private final Long winBackDiscountExpirationDate;

    public static /* synthetic */ PurchasesInfoData copy$default(PurchasesInfoData purchasesInfoData, boolean z, boolean z2, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = purchasesInfoData.isSubscribed;
        }
        if ((i & 2) != 0) {
            z2 = purchasesInfoData.isAbleToGetDiscountAfterTrial;
        }
        if ((i & 4) != 0) {
            l = purchasesInfoData.discountExpirationDate;
        }
        if ((i & 8) != 0) {
            l2 = purchasesInfoData.winBackDiscountExpirationDate;
        }
        return purchasesInfoData.copy(z, z2, l, l2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsSubscribed() {
        return this.isSubscribed;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsAbleToGetDiscountAfterTrial() {
        return this.isAbleToGetDiscountAfterTrial;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getDiscountExpirationDate() {
        return this.discountExpirationDate;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getWinBackDiscountExpirationDate() {
        return this.winBackDiscountExpirationDate;
    }

    public final PurchasesInfoData copy(boolean isSubscribed, boolean isAbleToGetDiscountAfterTrial, Long discountExpirationDate, Long winBackDiscountExpirationDate) {
        return new PurchasesInfoData(isSubscribed, isAbleToGetDiscountAfterTrial, discountExpirationDate, winBackDiscountExpirationDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchasesInfoData)) {
            return false;
        }
        PurchasesInfoData purchasesInfoData = (PurchasesInfoData) other;
        return this.isSubscribed == purchasesInfoData.isSubscribed && this.isAbleToGetDiscountAfterTrial == purchasesInfoData.isAbleToGetDiscountAfterTrial && Intrinsics.areEqual(this.discountExpirationDate, purchasesInfoData.discountExpirationDate) && Intrinsics.areEqual(this.winBackDiscountExpirationDate, purchasesInfoData.winBackDiscountExpirationDate);
    }

    public int hashCode() {
        int hashCode = ((Boolean.hashCode(this.isSubscribed) * 31) + Boolean.hashCode(this.isAbleToGetDiscountAfterTrial)) * 31;
        Long l = this.discountExpirationDate;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.winBackDiscountExpirationDate;
        return hashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "PurchasesInfoData(isSubscribed=" + this.isSubscribed + ", isAbleToGetDiscountAfterTrial=" + this.isAbleToGetDiscountAfterTrial + ", discountExpirationDate=" + this.discountExpirationDate + ", winBackDiscountExpirationDate=" + this.winBackDiscountExpirationDate + ")";
    }

    public PurchasesInfoData(boolean z, boolean z2, Long l, Long l2) {
        this.isSubscribed = z;
        this.isAbleToGetDiscountAfterTrial = z2;
        this.discountExpirationDate = l;
        this.winBackDiscountExpirationDate = l2;
    }

    public final boolean isSubscribed() {
        return this.isSubscribed;
    }

    public final boolean isAbleToGetDiscountAfterTrial() {
        return this.isAbleToGetDiscountAfterTrial;
    }

    public final Long getDiscountExpirationDate() {
        return this.discountExpirationDate;
    }

    public final Long getWinBackDiscountExpirationDate() {
        return this.winBackDiscountExpirationDate;
    }
}
