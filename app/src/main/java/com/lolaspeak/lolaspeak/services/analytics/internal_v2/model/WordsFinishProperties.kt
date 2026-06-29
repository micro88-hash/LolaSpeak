package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsFinishProperties.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordsFinishProperties;", "", "practiceSessionId", "", "quality", "", "wordsLearnedIds", "", "", "<init>", "(Ljava/lang/String;FLjava/util/List;)V", "getPracticeSessionId", "()Ljava/lang/String;", "getQuality", "()F", "getWordsLearnedIds", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsFinishProperties {

    @SerializedName("practice_session_id")
    private final String practiceSessionId;
    private final float quality;

    @SerializedName("words_learned_ids")
    private final List<Integer> wordsLearnedIds;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WordsFinishProperties copy$default(WordsFinishProperties wordsFinishProperties, String str, float f, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wordsFinishProperties.practiceSessionId;
        }
        if ((i & 2) != 0) {
            f = wordsFinishProperties.quality;
        }
        if ((i & 4) != 0) {
            list = wordsFinishProperties.wordsLearnedIds;
        }
        return wordsFinishProperties.copy(str, f, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    /* renamed from: component2, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    public final List<Integer> component3() {
        return this.wordsLearnedIds;
    }

    public final WordsFinishProperties copy(String practiceSessionId, float quality, List<Integer> wordsLearnedIds) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        Intrinsics.checkNotNullParameter(wordsLearnedIds, "wordsLearnedIds");
        return new WordsFinishProperties(practiceSessionId, quality, wordsLearnedIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsFinishProperties)) {
            return false;
        }
        WordsFinishProperties wordsFinishProperties = (WordsFinishProperties) other;
        return Intrinsics.areEqual(this.practiceSessionId, wordsFinishProperties.practiceSessionId) && Float.compare(this.quality, wordsFinishProperties.quality) == 0 && Intrinsics.areEqual(this.wordsLearnedIds, wordsFinishProperties.wordsLearnedIds);
    }

    public int hashCode() {
        return (((this.practiceSessionId.hashCode() * 31) + Float.hashCode(this.quality)) * 31) + this.wordsLearnedIds.hashCode();
    }

    public String toString() {
        return "WordsFinishProperties(practiceSessionId=" + this.practiceSessionId + ", quality=" + this.quality + ", wordsLearnedIds=" + this.wordsLearnedIds + ")";
    }

    public WordsFinishProperties(String practiceSessionId, float f, List<Integer> wordsLearnedIds) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        Intrinsics.checkNotNullParameter(wordsLearnedIds, "wordsLearnedIds");
        this.practiceSessionId = practiceSessionId;
        this.quality = f;
        this.wordsLearnedIds = wordsLearnedIds;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final float getQuality() {
        return this.quality;
    }

    public final List<Integer> getWordsLearnedIds() {
        return this.wordsLearnedIds;
    }
}
