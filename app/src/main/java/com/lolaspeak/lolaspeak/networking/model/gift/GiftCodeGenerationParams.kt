package com.lolaspeak.lolaspeak.networking.model.gift;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftCodeGenerationParams.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;", "", "totalMonths", "", "promoId", "<init>", "(ILjava/lang/Integer;)V", "getTotalMonths", "()I", "getPromoId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ILjava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GiftCodeGenerationParams {

    @SerializedName("promo_id")
    private final Integer promoId;

    @SerializedName("total_month")
    private final int totalMonths;

    public static /* synthetic */ GiftCodeGenerationParams copy$default(GiftCodeGenerationParams giftCodeGenerationParams, int i, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = giftCodeGenerationParams.totalMonths;
        }
        if ((i2 & 2) != 0) {
            num = giftCodeGenerationParams.promoId;
        }
        return giftCodeGenerationParams.copy(i, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotalMonths() {
        return this.totalMonths;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getPromoId() {
        return this.promoId;
    }

    public final GiftCodeGenerationParams copy(int totalMonths, Integer promoId) {
        return new GiftCodeGenerationParams(totalMonths, promoId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftCodeGenerationParams)) {
            return false;
        }
        GiftCodeGenerationParams giftCodeGenerationParams = (GiftCodeGenerationParams) other;
        return this.totalMonths == giftCodeGenerationParams.totalMonths && Intrinsics.areEqual(this.promoId, giftCodeGenerationParams.promoId);
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.totalMonths) * 31;
        Integer num = this.promoId;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "GiftCodeGenerationParams(totalMonths=" + this.totalMonths + ", promoId=" + this.promoId + ")";
    }

    public GiftCodeGenerationParams(int i, Integer num) {
        this.totalMonths = i;
        this.promoId = num;
    }

    public final int getTotalMonths() {
        return this.totalMonths;
    }

    public final Integer getPromoId() {
        return this.promoId;
    }
}
