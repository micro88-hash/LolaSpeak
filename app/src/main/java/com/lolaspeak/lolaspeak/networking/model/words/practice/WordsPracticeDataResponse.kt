package com.lolaspeak.lolaspeak.networking.model.words.practice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeDataResponse.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0017J\\\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeDataResponse;", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeItem;", "repeatData", "wordsInProgressTotal", "", "wordsLearnedTotal", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "theoryId", "<init>", "(Ljava/util/List;Ljava/util/List;IILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;Ljava/lang/Integer;)V", "getData", "()Ljava/util/List;", "getRepeatData", "getWordsInProgressTotal", "()I", "getWordsLearnedTotal", "getNextPractice", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "getTheoryId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/util/List;IILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;Ljava/lang/Integer;)Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeDataResponse;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeDataResponse {
    private final List<WordsPracticeItem> data;

    @SerializedName("next_practice")
    private final GrammarNextPractice nextPractice;

    @SerializedName("repeat_data")
    private final List<WordsPracticeItem> repeatData;

    @SerializedName("theory_id")
    private final Integer theoryId;

    @SerializedName("speakable_total_in_progress")
    private final int wordsInProgressTotal;

    @SerializedName("speakable_total_completed")
    private final int wordsLearnedTotal;

    public static /* synthetic */ WordsPracticeDataResponse copy$default(WordsPracticeDataResponse wordsPracticeDataResponse, List list, List list2, int i, int i2, GrammarNextPractice grammarNextPractice, Integer num, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = wordsPracticeDataResponse.data;
        }
        if ((i3 & 2) != 0) {
            list2 = wordsPracticeDataResponse.repeatData;
        }
        if ((i3 & 4) != 0) {
            i = wordsPracticeDataResponse.wordsInProgressTotal;
        }
        if ((i3 & 8) != 0) {
            i2 = wordsPracticeDataResponse.wordsLearnedTotal;
        }
        if ((i3 & 16) != 0) {
            grammarNextPractice = wordsPracticeDataResponse.nextPractice;
        }
        if ((i3 & 32) != 0) {
            num = wordsPracticeDataResponse.theoryId;
        }
        GrammarNextPractice grammarNextPractice2 = grammarNextPractice;
        Integer num2 = num;
        return wordsPracticeDataResponse.copy(list, list2, i, i2, grammarNextPractice2, num2);
    }

    public final List<WordsPracticeItem> component1() {
        return this.data;
    }

    public final List<WordsPracticeItem> component2() {
        return this.repeatData;
    }

    /* renamed from: component3, reason: from getter */
    public final int getWordsInProgressTotal() {
        return this.wordsInProgressTotal;
    }

    /* renamed from: component4, reason: from getter */
    public final int getWordsLearnedTotal() {
        return this.wordsLearnedTotal;
    }

    /* renamed from: component5, reason: from getter */
    public final GrammarNextPractice getNextPractice() {
        return this.nextPractice;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getTheoryId() {
        return this.theoryId;
    }

    public final WordsPracticeDataResponse copy(List<WordsPracticeItem> data, List<WordsPracticeItem> repeatData, int wordsInProgressTotal, int wordsLearnedTotal, GrammarNextPractice nextPractice, Integer theoryId) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new WordsPracticeDataResponse(data, repeatData, wordsInProgressTotal, wordsLearnedTotal, nextPractice, theoryId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeDataResponse)) {
            return false;
        }
        WordsPracticeDataResponse wordsPracticeDataResponse = (WordsPracticeDataResponse) other;
        return Intrinsics.areEqual(this.data, wordsPracticeDataResponse.data) && Intrinsics.areEqual(this.repeatData, wordsPracticeDataResponse.repeatData) && this.wordsInProgressTotal == wordsPracticeDataResponse.wordsInProgressTotal && this.wordsLearnedTotal == wordsPracticeDataResponse.wordsLearnedTotal && Intrinsics.areEqual(this.nextPractice, wordsPracticeDataResponse.nextPractice) && Intrinsics.areEqual(this.theoryId, wordsPracticeDataResponse.theoryId);
    }

    public int hashCode() {
        int hashCode = this.data.hashCode() * 31;
        List<WordsPracticeItem> list = this.repeatData;
        int hashCode2 = (((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.wordsInProgressTotal)) * 31) + Integer.hashCode(this.wordsLearnedTotal)) * 31;
        GrammarNextPractice grammarNextPractice = this.nextPractice;
        int hashCode3 = (hashCode2 + (grammarNextPractice == null ? 0 : grammarNextPractice.hashCode())) * 31;
        Integer num = this.theoryId;
        return hashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "WordsPracticeDataResponse(data=" + this.data + ", repeatData=" + this.repeatData + ", wordsInProgressTotal=" + this.wordsInProgressTotal + ", wordsLearnedTotal=" + this.wordsLearnedTotal + ", nextPractice=" + this.nextPractice + ", theoryId=" + this.theoryId + ")";
    }

    public WordsPracticeDataResponse(List<WordsPracticeItem> data, List<WordsPracticeItem> list, int i, int i2, GrammarNextPractice grammarNextPractice, Integer num) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.repeatData = list;
        this.wordsInProgressTotal = i;
        this.wordsLearnedTotal = i2;
        this.nextPractice = grammarNextPractice;
        this.theoryId = num;
    }

    public final List<WordsPracticeItem> getData() {
        return this.data;
    }

    public final List<WordsPracticeItem> getRepeatData() {
        return this.repeatData;
    }

    public final int getWordsInProgressTotal() {
        return this.wordsInProgressTotal;
    }

    public final int getWordsLearnedTotal() {
        return this.wordsLearnedTotal;
    }

    public final GrammarNextPractice getNextPractice() {
        return this.nextPractice;
    }

    public final Integer getTheoryId() {
        return this.theoryId;
    }
}
