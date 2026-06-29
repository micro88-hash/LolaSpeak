package com.lolaspeak.lolaspeak.networking.model.words.packs;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsBuiltInPackItem.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsBuiltInPackItem;", "", "id", "", "word", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsPackItemWord;", "position", "pack", "mistakeTotal", "trainTotal", "completed", "", "<init>", "(ILcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsPackItemWord;IIIIZ)V", "getId", "()I", "getWord", "()Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsPackItemWord;", "getPosition", "getPack", "getMistakeTotal", "getTrainTotal", "getCompleted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsBuiltInPackItem {
    private final boolean completed;
    private final int id;

    @SerializedName("mistake_total")
    private final int mistakeTotal;
    private final int pack;
    private final int position;

    @SerializedName("train_total")
    private final int trainTotal;
    private final WordsPackItemWord word;

    public static /* synthetic */ WordsBuiltInPackItem copy$default(WordsBuiltInPackItem wordsBuiltInPackItem, int i, WordsPackItemWord wordsPackItemWord, int i2, int i3, int i4, int i5, boolean z, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = wordsBuiltInPackItem.id;
        }
        if ((i6 & 2) != 0) {
            wordsPackItemWord = wordsBuiltInPackItem.word;
        }
        if ((i6 & 4) != 0) {
            i2 = wordsBuiltInPackItem.position;
        }
        if ((i6 & 8) != 0) {
            i3 = wordsBuiltInPackItem.pack;
        }
        if ((i6 & 16) != 0) {
            i4 = wordsBuiltInPackItem.mistakeTotal;
        }
        if ((i6 & 32) != 0) {
            i5 = wordsBuiltInPackItem.trainTotal;
        }
        if ((i6 & 64) != 0) {
            z = wordsBuiltInPackItem.completed;
        }
        int i7 = i5;
        boolean z2 = z;
        int i8 = i4;
        int i9 = i2;
        return wordsBuiltInPackItem.copy(i, wordsPackItemWord, i9, i3, i8, i7, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final WordsPackItemWord getWord() {
        return this.word;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final int getPack() {
        return this.pack;
    }

    /* renamed from: component5, reason: from getter */
    public final int getMistakeTotal() {
        return this.mistakeTotal;
    }

    /* renamed from: component6, reason: from getter */
    public final int getTrainTotal() {
        return this.trainTotal;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    public final WordsBuiltInPackItem copy(int id, WordsPackItemWord word, int position, int pack, int mistakeTotal, int trainTotal, boolean completed) {
        Intrinsics.checkNotNullParameter(word, "word");
        return new WordsBuiltInPackItem(id, word, position, pack, mistakeTotal, trainTotal, completed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsBuiltInPackItem)) {
            return false;
        }
        WordsBuiltInPackItem wordsBuiltInPackItem = (WordsBuiltInPackItem) other;
        return this.id == wordsBuiltInPackItem.id && Intrinsics.areEqual(this.word, wordsBuiltInPackItem.word) && this.position == wordsBuiltInPackItem.position && this.pack == wordsBuiltInPackItem.pack && this.mistakeTotal == wordsBuiltInPackItem.mistakeTotal && this.trainTotal == wordsBuiltInPackItem.trainTotal && this.completed == wordsBuiltInPackItem.completed;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.id) * 31) + this.word.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + Integer.hashCode(this.pack)) * 31) + Integer.hashCode(this.mistakeTotal)) * 31) + Integer.hashCode(this.trainTotal)) * 31) + Boolean.hashCode(this.completed);
    }

    public String toString() {
        return "WordsBuiltInPackItem(id=" + this.id + ", word=" + this.word + ", position=" + this.position + ", pack=" + this.pack + ", mistakeTotal=" + this.mistakeTotal + ", trainTotal=" + this.trainTotal + ", completed=" + this.completed + ")";
    }

    public WordsBuiltInPackItem(int i, WordsPackItemWord word, int i2, int i3, int i4, int i5, boolean z) {
        Intrinsics.checkNotNullParameter(word, "word");
        this.id = i;
        this.word = word;
        this.position = i2;
        this.pack = i3;
        this.mistakeTotal = i4;
        this.trainTotal = i5;
        this.completed = z;
    }

    public final int getId() {
        return this.id;
    }

    public final WordsPackItemWord getWord() {
        return this.word;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getPack() {
        return this.pack;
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
}
