package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingData;", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingTopicItem;", "available", "", "<init>", "(Ljava/util/List;Z)V", "getData", "()Ljava/util/List;", "getAvailable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingData {
    private final boolean available;
    private final List<FreeSpeakingTopicItem> data;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FreeSpeakingData copy$default(FreeSpeakingData freeSpeakingData, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = freeSpeakingData.data;
        }
        if ((i & 2) != 0) {
            z = freeSpeakingData.available;
        }
        return freeSpeakingData.copy(list, z);
    }

    public final List<FreeSpeakingTopicItem> component1() {
        return this.data;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    public final FreeSpeakingData copy(List<FreeSpeakingTopicItem> data, boolean available) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new FreeSpeakingData(data, available);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingData)) {
            return false;
        }
        FreeSpeakingData freeSpeakingData = (FreeSpeakingData) other;
        return Intrinsics.areEqual(this.data, freeSpeakingData.data) && this.available == freeSpeakingData.available;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + Boolean.hashCode(this.available);
    }

    public String toString() {
        return "FreeSpeakingData(data=" + this.data + ", available=" + this.available + ")";
    }

    public FreeSpeakingData(List<FreeSpeakingTopicItem> data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.available = z;
    }

    public final List<FreeSpeakingTopicItem> getData() {
        return this.data;
    }

    public final boolean getAvailable() {
        return this.available;
    }
}
