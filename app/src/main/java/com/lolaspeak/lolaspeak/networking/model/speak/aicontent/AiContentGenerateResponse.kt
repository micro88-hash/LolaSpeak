package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AiContentGenerateResponse.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateResponse;", "", "ok", "", "exceededLimit", "limit", "", "<init>", "(ZZI)V", "getOk", "()Z", "getExceededLimit", "getLimit", "()I", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AiContentGenerateResponse {

    @SerializedName("exceeded_limit")
    private final boolean exceededLimit;
    private final int limit;
    private final boolean ok;

    public static /* synthetic */ AiContentGenerateResponse copy$default(AiContentGenerateResponse aiContentGenerateResponse, boolean z, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = aiContentGenerateResponse.ok;
        }
        if ((i2 & 2) != 0) {
            z2 = aiContentGenerateResponse.exceededLimit;
        }
        if ((i2 & 4) != 0) {
            i = aiContentGenerateResponse.limit;
        }
        return aiContentGenerateResponse.copy(z, z2, i);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getExceededLimit() {
        return this.exceededLimit;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    public final AiContentGenerateResponse copy(boolean ok, boolean exceededLimit, int limit) {
        return new AiContentGenerateResponse(ok, exceededLimit, limit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiContentGenerateResponse)) {
            return false;
        }
        AiContentGenerateResponse aiContentGenerateResponse = (AiContentGenerateResponse) other;
        return this.ok == aiContentGenerateResponse.ok && this.exceededLimit == aiContentGenerateResponse.exceededLimit && this.limit == aiContentGenerateResponse.limit;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.ok) * 31) + Boolean.hashCode(this.exceededLimit)) * 31) + Integer.hashCode(this.limit);
    }

    public String toString() {
        return "AiContentGenerateResponse(ok=" + this.ok + ", exceededLimit=" + this.exceededLimit + ", limit=" + this.limit + ")";
    }

    public AiContentGenerateResponse(boolean z, boolean z2, int i) {
        this.ok = z;
        this.exceededLimit = z2;
        this.limit = i;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final boolean getExceededLimit() {
        return this.exceededLimit;
    }

    public final int getLimit() {
        return this.limit;
    }
}
