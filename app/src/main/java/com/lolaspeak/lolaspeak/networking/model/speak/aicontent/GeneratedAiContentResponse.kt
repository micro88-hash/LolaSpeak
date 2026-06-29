package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GeneratedAiContentResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J?\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\nHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentResponse;", "", "contentType", "", "content", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContent;", "available", "", "exceededLimit", "limit", "", "<init>", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContent;ZZI)V", "getContentType", "()Ljava/lang/String;", "getContent", "()Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContent;", "getAvailable", "()Z", "getExceededLimit", "getLimit", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GeneratedAiContentResponse {
    private final boolean available;
    private final GeneratedAiContent content;

    @SerializedName("content_type")
    private final String contentType;

    @SerializedName("exceeded_limit")
    private final boolean exceededLimit;
    private final int limit;

    public static /* synthetic */ GeneratedAiContentResponse copy$default(GeneratedAiContentResponse generatedAiContentResponse, String str, GeneratedAiContent generatedAiContent, boolean z, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = generatedAiContentResponse.contentType;
        }
        if ((i2 & 2) != 0) {
            generatedAiContent = generatedAiContentResponse.content;
        }
        if ((i2 & 4) != 0) {
            z = generatedAiContentResponse.available;
        }
        if ((i2 & 8) != 0) {
            z2 = generatedAiContentResponse.exceededLimit;
        }
        if ((i2 & 16) != 0) {
            i = generatedAiContentResponse.limit;
        }
        int i3 = i;
        boolean z3 = z;
        return generatedAiContentResponse.copy(str, generatedAiContent, z3, z2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* renamed from: component2, reason: from getter */
    public final GeneratedAiContent getContent() {
        return this.content;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getExceededLimit() {
        return this.exceededLimit;
    }

    /* renamed from: component5, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    public final GeneratedAiContentResponse copy(String contentType, GeneratedAiContent content, boolean available, boolean exceededLimit, int limit) {
        return new GeneratedAiContentResponse(contentType, content, available, exceededLimit, limit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeneratedAiContentResponse)) {
            return false;
        }
        GeneratedAiContentResponse generatedAiContentResponse = (GeneratedAiContentResponse) other;
        return Intrinsics.areEqual(this.contentType, generatedAiContentResponse.contentType) && Intrinsics.areEqual(this.content, generatedAiContentResponse.content) && this.available == generatedAiContentResponse.available && this.exceededLimit == generatedAiContentResponse.exceededLimit && this.limit == generatedAiContentResponse.limit;
    }

    public int hashCode() {
        String str = this.contentType;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        GeneratedAiContent generatedAiContent = this.content;
        return ((((((hashCode + (generatedAiContent != null ? generatedAiContent.hashCode() : 0)) * 31) + Boolean.hashCode(this.available)) * 31) + Boolean.hashCode(this.exceededLimit)) * 31) + Integer.hashCode(this.limit);
    }

    public String toString() {
        return "GeneratedAiContentResponse(contentType=" + this.contentType + ", content=" + this.content + ", available=" + this.available + ", exceededLimit=" + this.exceededLimit + ", limit=" + this.limit + ")";
    }

    public GeneratedAiContentResponse(String str, GeneratedAiContent generatedAiContent, boolean z, boolean z2, int i) {
        this.contentType = str;
        this.content = generatedAiContent;
        this.available = z;
        this.exceededLimit = z2;
        this.limit = i;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final GeneratedAiContent getContent() {
        return this.content;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    public final boolean getExceededLimit() {
        return this.exceededLimit;
    }

    public final int getLimit() {
        return this.limit;
    }
}
