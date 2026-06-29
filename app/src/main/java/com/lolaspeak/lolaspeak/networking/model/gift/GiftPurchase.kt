package com.lolaspeak.lolaspeak.networking.model.gift;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchase.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPurchase;", "", "code", "", "totalMonths", "", "activated", "", "<init>", "(Ljava/lang/String;IZ)V", "getCode", "()Ljava/lang/String;", "getTotalMonths", "()I", "getActivated", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GiftPurchase {
    private final boolean activated;
    private final String code;

    @SerializedName("total_month")
    private final int totalMonths;

    public static /* synthetic */ GiftPurchase copy$default(GiftPurchase giftPurchase, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = giftPurchase.code;
        }
        if ((i2 & 2) != 0) {
            i = giftPurchase.totalMonths;
        }
        if ((i2 & 4) != 0) {
            z = giftPurchase.activated;
        }
        return giftPurchase.copy(str, i, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalMonths() {
        return this.totalMonths;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getActivated() {
        return this.activated;
    }

    public final GiftPurchase copy(String code, int totalMonths, boolean activated) {
        Intrinsics.checkNotNullParameter(code, "code");
        return new GiftPurchase(code, totalMonths, activated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftPurchase)) {
            return false;
        }
        GiftPurchase giftPurchase = (GiftPurchase) other;
        return Intrinsics.areEqual(this.code, giftPurchase.code) && this.totalMonths == giftPurchase.totalMonths && this.activated == giftPurchase.activated;
    }

    public int hashCode() {
        return (((this.code.hashCode() * 31) + Integer.hashCode(this.totalMonths)) * 31) + Boolean.hashCode(this.activated);
    }

    public String toString() {
        return "GiftPurchase(code=" + this.code + ", totalMonths=" + this.totalMonths + ", activated=" + this.activated + ")";
    }

    public GiftPurchase(String code, int i, boolean z) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.code = code;
        this.totalMonths = i;
        this.activated = z;
    }

    public final String getCode() {
        return this.code;
    }

    public final int getTotalMonths() {
        return this.totalMonths;
    }

    public final boolean getActivated() {
        return this.activated;
    }
}
