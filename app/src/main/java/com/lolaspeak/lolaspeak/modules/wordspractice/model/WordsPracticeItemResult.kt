package com.lolaspeak.lolaspeak.modules.wordspractice.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* compiled from: WordsPracticeItemResult.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "", "itemId", "", "wordId", "isCorrect", "", "<init>", "(IIZ)V", "getItemId", "()I", "getWordId", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeItemResult {
    private final boolean isCorrect;
    private final int itemId;
    private final int wordId;

    public static /* synthetic */ WordsPracticeItemResult copy$default(WordsPracticeItemResult wordsPracticeItemResult, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = wordsPracticeItemResult.itemId;
        }
        if ((i3 & 2) != 0) {
            i2 = wordsPracticeItemResult.wordId;
        }
        if ((i3 & 4) != 0) {
            z = wordsPracticeItemResult.isCorrect;
        }
        return wordsPracticeItemResult.copy(i, i2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getItemId() {
        return this.itemId;
    }

    /* renamed from: component2, reason: from getter */
    public final int getWordId() {
        return this.wordId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsCorrect() {
        return this.isCorrect;
    }

    public final WordsPracticeItemResult copy(int itemId, int wordId, boolean isCorrect) {
        return new WordsPracticeItemResult(itemId, wordId, isCorrect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeItemResult)) {
            return false;
        }
        WordsPracticeItemResult wordsPracticeItemResult = (WordsPracticeItemResult) other;
        return this.itemId == wordsPracticeItemResult.itemId && this.wordId == wordsPracticeItemResult.wordId && this.isCorrect == wordsPracticeItemResult.isCorrect;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.itemId) * 31) + Integer.hashCode(this.wordId)) * 31) + Boolean.hashCode(this.isCorrect);
    }

    public String toString() {
        return "WordsPracticeItemResult(itemId=" + this.itemId + ", wordId=" + this.wordId + ", isCorrect=" + this.isCorrect + ")";
    }

    public WordsPracticeItemResult(int i, int i2, boolean z) {
        this.itemId = i;
        this.wordId = i2;
        this.isCorrect = z;
    }

    public final int getItemId() {
        return this.itemId;
    }

    public final int getWordId() {
        return this.wordId;
    }

    public final boolean isCorrect() {
        return this.isCorrect;
    }
}
