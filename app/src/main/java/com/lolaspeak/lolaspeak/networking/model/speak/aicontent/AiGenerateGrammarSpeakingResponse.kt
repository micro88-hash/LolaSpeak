package com.lolaspeak.lolaspeak.networking.model.speak.aicontent;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiGenerateGrammarSpeakingResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiGenerateGrammarSpeakingResponse;", "", "available", "", "exceededLimit", "limit", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "<init>", "(ZZILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;)V", "getAvailable", "()Z", "getExceededLimit", "getLimit", "()I", "getData", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AiGenerateGrammarSpeakingResponse {
    private final boolean available;
    private final GrammarNextPractice data;

    @SerializedName("exceeded_limit")
    private final boolean exceededLimit;
    private final int limit;

    public static /* synthetic */ AiGenerateGrammarSpeakingResponse copy$default(AiGenerateGrammarSpeakingResponse aiGenerateGrammarSpeakingResponse, boolean z, boolean z2, int i, GrammarNextPractice grammarNextPractice, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = aiGenerateGrammarSpeakingResponse.available;
        }
        if ((i2 & 2) != 0) {
            z2 = aiGenerateGrammarSpeakingResponse.exceededLimit;
        }
        if ((i2 & 4) != 0) {
            i = aiGenerateGrammarSpeakingResponse.limit;
        }
        if ((i2 & 8) != 0) {
            grammarNextPractice = aiGenerateGrammarSpeakingResponse.data;
        }
        return aiGenerateGrammarSpeakingResponse.copy(z, z2, i, grammarNextPractice);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getExceededLimit() {
        return this.exceededLimit;
    }

    /* renamed from: component3, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    /* renamed from: component4, reason: from getter */
    public final GrammarNextPractice getData() {
        return this.data;
    }

    public final AiGenerateGrammarSpeakingResponse copy(boolean available, boolean exceededLimit, int limit, GrammarNextPractice data) {
        return new AiGenerateGrammarSpeakingResponse(available, exceededLimit, limit, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiGenerateGrammarSpeakingResponse)) {
            return false;
        }
        AiGenerateGrammarSpeakingResponse aiGenerateGrammarSpeakingResponse = (AiGenerateGrammarSpeakingResponse) other;
        return this.available == aiGenerateGrammarSpeakingResponse.available && this.exceededLimit == aiGenerateGrammarSpeakingResponse.exceededLimit && this.limit == aiGenerateGrammarSpeakingResponse.limit && Intrinsics.areEqual(this.data, aiGenerateGrammarSpeakingResponse.data);
    }

    public int hashCode() {
        int hashCode = ((((Boolean.hashCode(this.available) * 31) + Boolean.hashCode(this.exceededLimit)) * 31) + Integer.hashCode(this.limit)) * 31;
        GrammarNextPractice grammarNextPractice = this.data;
        return hashCode + (grammarNextPractice == null ? 0 : grammarNextPractice.hashCode());
    }

    public String toString() {
        return "AiGenerateGrammarSpeakingResponse(available=" + this.available + ", exceededLimit=" + this.exceededLimit + ", limit=" + this.limit + ", data=" + this.data + ")";
    }

    public AiGenerateGrammarSpeakingResponse(boolean z, boolean z2, int i, GrammarNextPractice grammarNextPractice) {
        this.available = z;
        this.exceededLimit = z2;
        this.limit = i;
        this.data = grammarNextPractice;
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

    public final GrammarNextPractice getData() {
        return this.data;
    }
}
