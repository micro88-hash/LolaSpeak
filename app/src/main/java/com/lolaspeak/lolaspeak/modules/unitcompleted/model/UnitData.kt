package com.lolaspeak.lolaspeak.modules.unitcompleted.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UnitData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/UnitData;", "", "unitNumber", "", "shareImageUrl", "", "<init>", "(ILjava/lang/String;)V", "getUnitNumber", "()I", "getShareImageUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UnitData {
    private final String shareImageUrl;
    private final int unitNumber;

    public static /* synthetic */ UnitData copy$default(UnitData unitData, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = unitData.unitNumber;
        }
        if ((i2 & 2) != 0) {
            str = unitData.shareImageUrl;
        }
        return unitData.copy(i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getUnitNumber() {
        return this.unitNumber;
    }

    /* renamed from: component2, reason: from getter */
    public final String getShareImageUrl() {
        return this.shareImageUrl;
    }

    public final UnitData copy(int unitNumber, String shareImageUrl) {
        Intrinsics.checkNotNullParameter(shareImageUrl, "shareImageUrl");
        return new UnitData(unitNumber, shareImageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnitData)) {
            return false;
        }
        UnitData unitData = (UnitData) other;
        return this.unitNumber == unitData.unitNumber && Intrinsics.areEqual(this.shareImageUrl, unitData.shareImageUrl);
    }

    public int hashCode() {
        return (Integer.hashCode(this.unitNumber) * 31) + this.shareImageUrl.hashCode();
    }

    public String toString() {
        return "UnitData(unitNumber=" + this.unitNumber + ", shareImageUrl=" + this.shareImageUrl + ")";
    }

    public UnitData(int i, String shareImageUrl) {
        Intrinsics.checkNotNullParameter(shareImageUrl, "shareImageUrl");
        this.unitNumber = i;
        this.shareImageUrl = shareImageUrl;
    }

    public final int getUnitNumber() {
        return this.unitNumber;
    }

    public final String getShareImageUrl() {
        return this.shareImageUrl;
    }
}
