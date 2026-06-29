package com.lolaspeak.lolaspeak.networking.model.words.practice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeRequest.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J8\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;", "", "wordsType", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "", "words", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;Ljava/lang/Integer;Ljava/util/List;)V", "getWordsType", "()Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "getPackId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWords", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;Ljava/lang/Integer;Ljava/util/List;)Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeRequest {

    @SerializedName("pack_id")
    private final Integer packId;
    private final List<Integer> words;

    @SerializedName("words_type")
    private final WordsCollectionKind wordsType;

    public WordsPracticeRequest() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WordsPracticeRequest copy$default(WordsPracticeRequest wordsPracticeRequest, WordsCollectionKind wordsCollectionKind, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            wordsCollectionKind = wordsPracticeRequest.wordsType;
        }
        if ((i & 2) != 0) {
            num = wordsPracticeRequest.packId;
        }
        if ((i & 4) != 0) {
            list = wordsPracticeRequest.words;
        }
        return wordsPracticeRequest.copy(wordsCollectionKind, num, list);
    }

    /* renamed from: component1, reason: from getter */
    public final WordsCollectionKind getWordsType() {
        return this.wordsType;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getPackId() {
        return this.packId;
    }

    public final List<Integer> component3() {
        return this.words;
    }

    public final WordsPracticeRequest copy(WordsCollectionKind wordsType, Integer packId, List<Integer> words) {
        return new WordsPracticeRequest(wordsType, packId, words);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeRequest)) {
            return false;
        }
        WordsPracticeRequest wordsPracticeRequest = (WordsPracticeRequest) other;
        return this.wordsType == wordsPracticeRequest.wordsType && Intrinsics.areEqual(this.packId, wordsPracticeRequest.packId) && Intrinsics.areEqual(this.words, wordsPracticeRequest.words);
    }

    public int hashCode() {
        WordsCollectionKind wordsCollectionKind = this.wordsType;
        int hashCode = (wordsCollectionKind == null ? 0 : wordsCollectionKind.hashCode()) * 31;
        Integer num = this.packId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<Integer> list = this.words;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "WordsPracticeRequest(wordsType=" + this.wordsType + ", packId=" + this.packId + ", words=" + this.words + ")";
    }

    public WordsPracticeRequest(WordsCollectionKind wordsCollectionKind, Integer num, List<Integer> list) {
        this.wordsType = wordsCollectionKind;
        this.packId = num;
        this.words = list;
    }

    public /* synthetic */ WordsPracticeRequest(WordsCollectionKind wordsCollectionKind, Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : wordsCollectionKind, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : list);
    }

    public final WordsCollectionKind getWordsType() {
        return this.wordsType;
    }

    public final Integer getPackId() {
        return this.packId;
    }

    public final List<Integer> getWords() {
        return this.words;
    }
}
