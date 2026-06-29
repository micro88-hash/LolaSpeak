package com.lolaspeak.lolaspeak.networking.model.journey;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: JourneyItemProgressRequest.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyItemProgressRequest;", "", "itemId", "", "includeTips", "", "<init>", "(IZ)V", "getItemId", "()I", "getIncludeTips", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyItemProgressRequest {

    @SerializedName("include_tips")
    private final boolean includeTips;

    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    private final int itemId;

    public static /* synthetic */ JourneyItemProgressRequest copy$default(JourneyItemProgressRequest journeyItemProgressRequest, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = journeyItemProgressRequest.itemId;
        }
        if ((i2 & 2) != 0) {
            z = journeyItemProgressRequest.includeTips;
        }
        return journeyItemProgressRequest.copy(i, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIncludeTips() {
        return this.includeTips;
    }

    public final JourneyItemProgressRequest copy(int itemId, boolean includeTips) {
        return new JourneyItemProgressRequest(itemId, includeTips);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyItemProgressRequest)) {
            return false;
        }
        JourneyItemProgressRequest journeyItemProgressRequest = (JourneyItemProgressRequest) other;
        return this.itemId == journeyItemProgressRequest.itemId && this.includeTips == journeyItemProgressRequest.includeTips;
    }

    public int hashCode() {
        return (Integer.hashCode(this.itemId) * 31) + Boolean.hashCode(this.includeTips);
    }

    public String toString() {
        return "JourneyItemProgressRequest(itemId=" + this.itemId + ", includeTips=" + this.includeTips + ")";
    }

    public JourneyItemProgressRequest(int i, boolean z) {
        this.itemId = i;
        this.includeTips = z;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final boolean getIncludeTips() {
        return this.includeTips;
    }
}
