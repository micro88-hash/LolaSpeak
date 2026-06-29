package com.lolaspeak.lolaspeak.networking.model.tips;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TipsProgressRequestData.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/tips/TipsProgressRequestData;", "", "tipId", "", "completed", "", "journeyUnitId", "<init>", "(IZLjava/lang/Integer;)V", "getTipId", "()I", "getCompleted", "()Z", "getJourneyUnitId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(IZLjava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/tips/TipsProgressRequestData;", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TipsProgressRequestData {
    private final boolean completed;

    @SerializedName("journey_unit")
    private final Integer journeyUnitId;

    @SerializedName("tip")
    private final int tipId;

    public static /* synthetic */ TipsProgressRequestData copy$default(TipsProgressRequestData tipsProgressRequestData, int i, boolean z, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tipsProgressRequestData.tipId;
        }
        if ((i2 & 2) != 0) {
            z = tipsProgressRequestData.completed;
        }
        if ((i2 & 4) != 0) {
            num = tipsProgressRequestData.journeyUnitId;
        }
        return tipsProgressRequestData.copy(i, z, num);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTipId() {
        return this.tipId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }

    public final TipsProgressRequestData copy(int tipId, boolean completed, Integer journeyUnitId) {
        return new TipsProgressRequestData(tipId, completed, journeyUnitId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipsProgressRequestData)) {
            return false;
        }
        TipsProgressRequestData tipsProgressRequestData = (TipsProgressRequestData) other;
        return this.tipId == tipsProgressRequestData.tipId && this.completed == tipsProgressRequestData.completed && Intrinsics.areEqual(this.journeyUnitId, tipsProgressRequestData.journeyUnitId);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.tipId) * 31) + Boolean.hashCode(this.completed)) * 31;
        Integer num = this.journeyUnitId;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "TipsProgressRequestData(tipId=" + this.tipId + ", completed=" + this.completed + ", journeyUnitId=" + this.journeyUnitId + ")";
    }

    public TipsProgressRequestData(int i, boolean z, Integer num) {
        this.tipId = i;
        this.completed = z;
        this.journeyUnitId = num;
    }

    public final int getTipId() {
        return this.tipId;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final Integer getJourneyUnitId() {
        return this.journeyUnitId;
    }
}
