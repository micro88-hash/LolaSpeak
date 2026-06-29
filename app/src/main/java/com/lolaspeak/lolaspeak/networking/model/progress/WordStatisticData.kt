package com.lolaspeak.lolaspeak.networking.model.progress;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordStatisticData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/progress/WordStatisticData;", "", "advancedVocabulary", "Lcom/lolaspeak/lolaspeak/networking/model/progress/WordsStatisticItem;", "idioms", "phrasalVerbs", "slang", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/progress/WordsStatisticItem;Lcom/lolaspeak/lolaspeak/networking/model/progress/WordsStatisticItem;Lcom/lolaspeak/lolaspeak/networking/model/progress/WordsStatisticItem;Lcom/lolaspeak/lolaspeak/networking/model/progress/WordsStatisticItem;)V", "getAdvancedVocabulary", "()Lcom/lolaspeak/lolaspeak/networking/model/progress/WordsStatisticItem;", "getIdioms", "getPhrasalVerbs", "getSlang", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordStatisticData {

    @SerializedName("advanced_vocabulary")
    private final WordsStatisticItem advancedVocabulary;
    private final WordsStatisticItem idioms;

    @SerializedName("phrasal_verbs")
    private final WordsStatisticItem phrasalVerbs;
    private final WordsStatisticItem slang;

    public static /* synthetic */ WordStatisticData copy$default(WordStatisticData wordStatisticData, WordsStatisticItem wordsStatisticItem, WordsStatisticItem wordsStatisticItem2, WordsStatisticItem wordsStatisticItem3, WordsStatisticItem wordsStatisticItem4, int i, Object obj) {
        if ((i & 1) != 0) {
            wordsStatisticItem = wordStatisticData.advancedVocabulary;
        }
        if ((i & 2) != 0) {
            wordsStatisticItem2 = wordStatisticData.idioms;
        }
        if ((i & 4) != 0) {
            wordsStatisticItem3 = wordStatisticData.phrasalVerbs;
        }
        if ((i & 8) != 0) {
            wordsStatisticItem4 = wordStatisticData.slang;
        }
        return wordStatisticData.copy(wordsStatisticItem, wordsStatisticItem2, wordsStatisticItem3, wordsStatisticItem4);
    }

    /* renamed from: component1, reason: from getter */
    public final WordsStatisticItem getAdvancedVocabulary() {
        return this.advancedVocabulary;
    }

    /* renamed from: component2, reason: from getter */
    public final WordsStatisticItem getIdioms() {
        return this.idioms;
    }

    /* renamed from: component3, reason: from getter */
    public final WordsStatisticItem getPhrasalVerbs() {
        return this.phrasalVerbs;
    }

    /* renamed from: component4, reason: from getter */
    public final WordsStatisticItem getSlang() {
        return this.slang;
    }

    public final WordStatisticData copy(WordsStatisticItem advancedVocabulary, WordsStatisticItem idioms, WordsStatisticItem phrasalVerbs, WordsStatisticItem slang) {
        Intrinsics.checkNotNullParameter(advancedVocabulary, "advancedVocabulary");
        Intrinsics.checkNotNullParameter(idioms, "idioms");
        Intrinsics.checkNotNullParameter(phrasalVerbs, "phrasalVerbs");
        Intrinsics.checkNotNullParameter(slang, "slang");
        return new WordStatisticData(advancedVocabulary, idioms, phrasalVerbs, slang);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordStatisticData)) {
            return false;
        }
        WordStatisticData wordStatisticData = (WordStatisticData) other;
        return Intrinsics.areEqual(this.advancedVocabulary, wordStatisticData.advancedVocabulary) && Intrinsics.areEqual(this.idioms, wordStatisticData.idioms) && Intrinsics.areEqual(this.phrasalVerbs, wordStatisticData.phrasalVerbs) && Intrinsics.areEqual(this.slang, wordStatisticData.slang);
    }

    public int hashCode() {
        return (((((this.advancedVocabulary.hashCode() * 31) + this.idioms.hashCode()) * 31) + this.phrasalVerbs.hashCode()) * 31) + this.slang.hashCode();
    }

    public String toString() {
        return "WordStatisticData(advancedVocabulary=" + this.advancedVocabulary + ", idioms=" + this.idioms + ", phrasalVerbs=" + this.phrasalVerbs + ", slang=" + this.slang + ")";
    }

    public WordStatisticData(WordsStatisticItem advancedVocabulary, WordsStatisticItem idioms, WordsStatisticItem phrasalVerbs, WordsStatisticItem slang) {
        Intrinsics.checkNotNullParameter(advancedVocabulary, "advancedVocabulary");
        Intrinsics.checkNotNullParameter(idioms, "idioms");
        Intrinsics.checkNotNullParameter(phrasalVerbs, "phrasalVerbs");
        Intrinsics.checkNotNullParameter(slang, "slang");
        this.advancedVocabulary = advancedVocabulary;
        this.idioms = idioms;
        this.phrasalVerbs = phrasalVerbs;
        this.slang = slang;
    }

    public final WordsStatisticItem getAdvancedVocabulary() {
        return this.advancedVocabulary;
    }

    public final WordsStatisticItem getIdioms() {
        return this.idioms;
    }

    public final WordsStatisticItem getPhrasalVerbs() {
        return this.phrasalVerbs;
    }

    public final WordsStatisticItem getSlang() {
        return this.slang;
    }
}
