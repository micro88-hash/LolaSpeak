package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTheoryResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarTheoryResponse;", "", "id", "", "data", "", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "<init>", "(ILjava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;)V", "getId", "()I", "getData", "()Ljava/lang/String;", "getNextPractice", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarTheoryResponse {
    private final String data;
    private final int id;

    @SerializedName("next_practice")
    private final GrammarNextPractice nextPractice;

    public static /* synthetic */ GrammarTheoryResponse copy$default(GrammarTheoryResponse grammarTheoryResponse, int i, String str, GrammarNextPractice grammarNextPractice, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = grammarTheoryResponse.id;
        }
        if ((i2 & 2) != 0) {
            str = grammarTheoryResponse.data;
        }
        if ((i2 & 4) != 0) {
            grammarNextPractice = grammarTheoryResponse.nextPractice;
        }
        return grammarTheoryResponse.copy(i, str, grammarNextPractice);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* renamed from: component3, reason: from getter */
    public final GrammarNextPractice getNextPractice() {
        return this.nextPractice;
    }

    public final GrammarTheoryResponse copy(int id, String data, GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new GrammarTheoryResponse(id, data, nextPractice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarTheoryResponse)) {
            return false;
        }
        GrammarTheoryResponse grammarTheoryResponse = (GrammarTheoryResponse) other;
        return this.id == grammarTheoryResponse.id && Intrinsics.areEqual(this.data, grammarTheoryResponse.data) && Intrinsics.areEqual(this.nextPractice, grammarTheoryResponse.nextPractice);
    }

    public int hashCode() {
        int hashCode = ((Integer.hashCode(this.id) * 31) + this.data.hashCode()) * 31;
        GrammarNextPractice grammarNextPractice = this.nextPractice;
        return hashCode + (grammarNextPractice == null ? 0 : grammarNextPractice.hashCode());
    }

    public String toString() {
        return "GrammarTheoryResponse(id=" + this.id + ", data=" + this.data + ", nextPractice=" + this.nextPractice + ")";
    }

    public GrammarTheoryResponse(int i, String data, GrammarNextPractice grammarNextPractice) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.id = i;
        this.data = data;
        this.nextPractice = grammarNextPractice;
    }

    public final int getId() {
        return this.id;
    }

    public final String getData() {
        return this.data;
    }

    public final GrammarNextPractice getNextPractice() {
        return this.nextPractice;
    }
}
