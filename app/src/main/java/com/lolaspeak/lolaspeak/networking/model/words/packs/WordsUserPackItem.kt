package com.lolaspeak.lolaspeak.networking.model.words.packs;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsUserPackItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsUserPackItem;", "", "word", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsPackItemWord;", "mistakeTotal", "", "trainTotal", "completed", "", "isAvailableForPractice", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsPackItemWord;IIZZ)V", "getWord", "()Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsPackItemWord;", "getMistakeTotal", "()I", "getTrainTotal", "getCompleted", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsUserPackItem {
    private final boolean completed;

    @SerializedName("is_available_for_practice")
    private final boolean isAvailableForPractice;

    @SerializedName("mistake_total")
    private final int mistakeTotal;

    @SerializedName("train_total")
    private final int trainTotal;
    private final WordsPackItemWord word;

    public static /* synthetic */ WordsUserPackItem copy$default(WordsUserPackItem wordsUserPackItem, WordsPackItemWord wordsPackItemWord, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            wordsPackItemWord = wordsUserPackItem.word;
        }
        if ((i3 & 2) != 0) {
            i = wordsUserPackItem.mistakeTotal;
        }
        if ((i3 & 4) != 0) {
            i2 = wordsUserPackItem.trainTotal;
        }
        if ((i3 & 8) != 0) {
            z = wordsUserPackItem.completed;
        }
        if ((i3 & 16) != 0) {
            z2 = wordsUserPackItem.isAvailableForPractice;
        }
        boolean z3 = z2;
        int i4 = i2;
        return wordsUserPackItem.copy(wordsPackItemWord, i, i4, z, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final WordsPackItemWord getWord() {
        return this.word;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMistakeTotal() {
        return this.mistakeTotal;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTrainTotal() {
        return this.trainTotal;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsAvailableForPractice() {
        return this.isAvailableForPractice;
    }

    public final WordsUserPackItem copy(WordsPackItemWord word, int mistakeTotal, int trainTotal, boolean completed, boolean isAvailableForPractice) {
        Intrinsics.checkNotNullParameter(word, "word");
        return new WordsUserPackItem(word, mistakeTotal, trainTotal, completed, isAvailableForPractice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsUserPackItem)) {
            return false;
        }
        WordsUserPackItem wordsUserPackItem = (WordsUserPackItem) other;
        return Intrinsics.areEqual(this.word, wordsUserPackItem.word) && this.mistakeTotal == wordsUserPackItem.mistakeTotal && this.trainTotal == wordsUserPackItem.trainTotal && this.completed == wordsUserPackItem.completed && this.isAvailableForPractice == wordsUserPackItem.isAvailableForPractice;
    }

    public int hashCode() {
        return (((((((this.word.hashCode() * 31) + Integer.hashCode(this.mistakeTotal)) * 31) + Integer.hashCode(this.trainTotal)) * 31) + Boolean.hashCode(this.completed)) * 31) + Boolean.hashCode(this.isAvailableForPractice);
    }

    public String toString() {
        return "WordsUserPackItem(word=" + this.word + ", mistakeTotal=" + this.mistakeTotal + ", trainTotal=" + this.trainTotal + ", completed=" + this.completed + ", isAvailableForPractice=" + this.isAvailableForPractice + ")";
    }

    public WordsUserPackItem(WordsPackItemWord word, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.word = word;
        this.mistakeTotal = i;
        this.trainTotal = i2;
        this.completed = z;
        this.isAvailableForPractice = z2;
    }

    public final WordsPackItemWord getWord() {
        return this.word;
    }

    public final int getMistakeTotal() {
        return this.mistakeTotal;
    }

    public final int getTrainTotal() {
        return this.trainTotal;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final boolean isAvailableForPractice() {
        return this.isAvailableForPractice;
    }
}
