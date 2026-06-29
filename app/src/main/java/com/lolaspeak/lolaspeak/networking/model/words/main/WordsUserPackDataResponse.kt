package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: WordsUserPackDataResponse.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataResponse;", "", "ok", "", "categoryId", "", "<init>", "(ZI)V", "getOk", "()Z", "getCategoryId", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsUserPackDataResponse {

    @SerializedName("category_id")
    private final int categoryId;
    private final boolean ok;

    public static /* synthetic */ WordsUserPackDataResponse copy$default(WordsUserPackDataResponse wordsUserPackDataResponse, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = wordsUserPackDataResponse.ok;
        }
        if ((i2 & 2) != 0) {
            i = wordsUserPackDataResponse.categoryId;
        }
        return wordsUserPackDataResponse.copy(z, i);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getOk() {
        return this.ok;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCategoryId() {
        return this.categoryId;
    }

    public final WordsUserPackDataResponse copy(boolean ok, int categoryId) {
        return new WordsUserPackDataResponse(ok, categoryId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsUserPackDataResponse)) {
            return false;
        }
        WordsUserPackDataResponse wordsUserPackDataResponse = (WordsUserPackDataResponse) other;
        return this.ok == wordsUserPackDataResponse.ok && this.categoryId == wordsUserPackDataResponse.categoryId;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.ok) * 31) + Integer.hashCode(this.categoryId);
    }

    public String toString() {
        return "WordsUserPackDataResponse(ok=" + this.ok + ", categoryId=" + this.categoryId + ")";
    }

    public WordsUserPackDataResponse(boolean z, int i) {
        this.ok = z;
        this.categoryId = i;
    }

    public final boolean getOk() {
        return this.ok;
    }

    public final int getCategoryId() {
        return this.categoryId;
    }
}
