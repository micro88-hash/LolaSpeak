package com.lolaspeak.lolaspeak.networking.model.progress;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: WordsStatisticItem.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/progress/WordsStatisticItem;", "", "amount", "", "totalAmount", "<init>", "(II)V", "getAmount", "()I", "getTotalAmount", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsStatisticItem {
    private final int amount;

    @SerializedName("total_amount")
    private final int totalAmount;

    public static /* synthetic */ WordsStatisticItem copy$default(WordsStatisticItem wordsStatisticItem, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = wordsStatisticItem.amount;
        }
        if ((i3 & 2) != 0) {
            i2 = wordsStatisticItem.totalAmount;
        }
        return wordsStatisticItem.copy(i, i2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalAmount() {
        return this.totalAmount;
    }

    public final WordsStatisticItem copy(int amount, int totalAmount) {
        return new WordsStatisticItem(amount, totalAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsStatisticItem)) {
            return false;
        }
        WordsStatisticItem wordsStatisticItem = (WordsStatisticItem) other;
        return this.amount == wordsStatisticItem.amount && this.totalAmount == wordsStatisticItem.totalAmount;
    }

    public int hashCode() {
        return (Integer.hashCode(this.amount) * 31) + Integer.hashCode(this.totalAmount);
    }

    public String toString() {
        return "WordsStatisticItem(amount=" + this.amount + ", totalAmount=" + this.totalAmount + ")";
    }

    public WordsStatisticItem(int i, int i2) {
        this.amount = i;
        this.totalAmount = i2;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final int getTotalAmount() {
        return this.totalAmount;
    }
}
