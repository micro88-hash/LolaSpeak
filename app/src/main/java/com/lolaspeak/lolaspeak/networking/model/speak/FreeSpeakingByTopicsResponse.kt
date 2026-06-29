package com.lolaspeak.lolaspeak.networking.model.speak;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingByTopicsResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingByTopicsResponse;", "", "freeSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingData;", "categories", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategory;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingData;Ljava/util/List;)V", "getFreeSpeaking", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingData;", "getCategories", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingByTopicsResponse {
    private final List<FreeSpeakingCategory> categories;

    @SerializedName("free_speaking")
    private final FreeSpeakingData freeSpeaking;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FreeSpeakingByTopicsResponse copy$default(FreeSpeakingByTopicsResponse freeSpeakingByTopicsResponse, FreeSpeakingData freeSpeakingData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            freeSpeakingData = freeSpeakingByTopicsResponse.freeSpeaking;
        }
        if ((i & 2) != 0) {
            list = freeSpeakingByTopicsResponse.categories;
        }
        return freeSpeakingByTopicsResponse.copy(freeSpeakingData, list);
    }

    /* renamed from: component1, reason: from getter */
    public final FreeSpeakingData getFreeSpeaking() {
        return this.freeSpeaking;
    }

    public final List<FreeSpeakingCategory> component2() {
        return this.categories;
    }

    public final FreeSpeakingByTopicsResponse copy(FreeSpeakingData freeSpeaking, List<FreeSpeakingCategory> categories) {
        Intrinsics.checkNotNullParameter(freeSpeaking, "freeSpeaking");
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new FreeSpeakingByTopicsResponse(freeSpeaking, categories);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingByTopicsResponse)) {
            return false;
        }
        FreeSpeakingByTopicsResponse freeSpeakingByTopicsResponse = (FreeSpeakingByTopicsResponse) other;
        return Intrinsics.areEqual(this.freeSpeaking, freeSpeakingByTopicsResponse.freeSpeaking) && Intrinsics.areEqual(this.categories, freeSpeakingByTopicsResponse.categories);
    }

    public int hashCode() {
        return (this.freeSpeaking.hashCode() * 31) + this.categories.hashCode();
    }

    public String toString() {
        return "FreeSpeakingByTopicsResponse(freeSpeaking=" + this.freeSpeaking + ", categories=" + this.categories + ")";
    }

    public FreeSpeakingByTopicsResponse(FreeSpeakingData freeSpeaking, List<FreeSpeakingCategory> categories) {
        Intrinsics.checkNotNullParameter(freeSpeaking, "freeSpeaking");
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.freeSpeaking = freeSpeaking;
        this.categories = categories;
    }

    public final FreeSpeakingData getFreeSpeaking() {
        return this.freeSpeaking;
    }

    public final List<FreeSpeakingCategory> getCategories() {
        return this.categories;
    }
}
