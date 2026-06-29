package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiSearchHistoryResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiSearchHistoryResponse;", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentResponse;", "totalItems", "", "totalPage", "currentPage", "perPage", "<init>", "(Ljava/util/List;IIII)V", "getData", "()Ljava/util/List;", "getTotalItems", "()I", "getTotalPage", "getCurrentPage", "getPerPage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AiSearchHistoryResponse {

    @SerializedName("current_page")
    private final int currentPage;
    private final List<GeneratedAiContentResponse> data;

    @SerializedName("per_page")
    private final int perPage;

    @SerializedName("total_items")
    private final int totalItems;

    @SerializedName("total_page")
    private final int totalPage;

    public static /* synthetic */ AiSearchHistoryResponse copy$default(AiSearchHistoryResponse aiSearchHistoryResponse, List list, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = aiSearchHistoryResponse.data;
        }
        if ((i5 & 2) != 0) {
            i = aiSearchHistoryResponse.totalItems;
        }
        if ((i5 & 4) != 0) {
            i2 = aiSearchHistoryResponse.totalPage;
        }
        if ((i5 & 8) != 0) {
            i3 = aiSearchHistoryResponse.currentPage;
        }
        if ((i5 & 16) != 0) {
            i4 = aiSearchHistoryResponse.perPage;
        }
        int i6 = i4;
        int i7 = i2;
        return aiSearchHistoryResponse.copy(list, i, i7, i3, i6);
    }

    public final List<GeneratedAiContentResponse> component1() {
        return this.data;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalItems() {
        return this.totalItems;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalPage() {
        return this.totalPage;
    }

    /* renamed from: component4, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPerPage() {
        return this.perPage;
    }

    public final AiSearchHistoryResponse copy(List<GeneratedAiContentResponse> data, int totalItems, int totalPage, int currentPage, int perPage) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new AiSearchHistoryResponse(data, totalItems, totalPage, currentPage, perPage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiSearchHistoryResponse)) {
            return false;
        }
        AiSearchHistoryResponse aiSearchHistoryResponse = (AiSearchHistoryResponse) other;
        return Intrinsics.areEqual(this.data, aiSearchHistoryResponse.data) && this.totalItems == aiSearchHistoryResponse.totalItems && this.totalPage == aiSearchHistoryResponse.totalPage && this.currentPage == aiSearchHistoryResponse.currentPage && this.perPage == aiSearchHistoryResponse.perPage;
    }

    public int hashCode() {
        return (((((((this.data.hashCode() * 31) + Integer.hashCode(this.totalItems)) * 31) + Integer.hashCode(this.totalPage)) * 31) + Integer.hashCode(this.currentPage)) * 31) + Integer.hashCode(this.perPage);
    }

    public String toString() {
        return "AiSearchHistoryResponse(data=" + this.data + ", totalItems=" + this.totalItems + ", totalPage=" + this.totalPage + ", currentPage=" + this.currentPage + ", perPage=" + this.perPage + ")";
    }

    public AiSearchHistoryResponse(List<GeneratedAiContentResponse> data, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.totalItems = i;
        this.totalPage = i2;
        this.currentPage = i3;
        this.perPage = i4;
    }

    public final List<GeneratedAiContentResponse> getData() {
        return this.data;
    }

    public final int getTotalItems() {
        return this.totalItems;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final int getPerPage() {
        return this.perPage;
    }
}
