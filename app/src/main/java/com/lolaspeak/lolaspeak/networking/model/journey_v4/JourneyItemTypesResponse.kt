package com.lolaspeak.lolaspeak.networking.model.journey_v4;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyItemTypesResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypesResponse;", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypeData;", "minAvailableItemTypes", "", "<init>", "(Ljava/util/List;I)V", "getData", "()Ljava/util/List;", "getMinAvailableItemTypes", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class JourneyItemTypesResponse {
    private final List<JourneyItemTypeData> data;

    @SerializedName("min_available_item_types")
    private final int minAvailableItemTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JourneyItemTypesResponse copy$default(JourneyItemTypesResponse journeyItemTypesResponse, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = journeyItemTypesResponse.data;
        }
        if ((i2 & 2) != 0) {
            i = journeyItemTypesResponse.minAvailableItemTypes;
        }
        return journeyItemTypesResponse.copy(list, i);
    }

    public final List<JourneyItemTypeData> component1() {
        return this.data;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMinAvailableItemTypes() {
        return this.minAvailableItemTypes;
    }

    public final JourneyItemTypesResponse copy(List<JourneyItemTypeData> data, int minAvailableItemTypes) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new JourneyItemTypesResponse(data, minAvailableItemTypes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JourneyItemTypesResponse)) {
            return false;
        }
        JourneyItemTypesResponse journeyItemTypesResponse = (JourneyItemTypesResponse) other;
        return Intrinsics.areEqual(this.data, journeyItemTypesResponse.data) && this.minAvailableItemTypes == journeyItemTypesResponse.minAvailableItemTypes;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + Integer.hashCode(this.minAvailableItemTypes);
    }

    public String toString() {
        return "JourneyItemTypesResponse(data=" + this.data + ", minAvailableItemTypes=" + this.minAvailableItemTypes + ")";
    }

    public JourneyItemTypesResponse(List<JourneyItemTypeData> data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.minAvailableItemTypes = i;
    }

    public final List<JourneyItemTypeData> getData() {
        return this.data;
    }

    public final int getMinAvailableItemTypes() {
        return this.minAvailableItemTypes;
    }
}
