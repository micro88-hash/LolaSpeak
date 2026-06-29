package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsUpdateDataResponse.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUpdateDataResponse;", "", "totalCompleted", "", "totalTodayCompleted", "totalInProgress", "totalTodayInProgress", "unspeakableWordsCount", "successTrainCount", "offsets", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsOffset;", "<init>", "(IIIIIILjava/util/List;)V", "getTotalCompleted", "()I", "getTotalTodayCompleted", "getTotalInProgress", "getTotalTodayInProgress", "getUnspeakableWordsCount", "getSuccessTrainCount", "getOffsets", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsUpdateDataResponse {
    private final List<WordsOffset> offsets;

    @SerializedName("success_train_count")
    private final int successTrainCount;

    @SerializedName("total_completed")
    private final int totalCompleted;

    @SerializedName("total_in_progress")
    private final int totalInProgress;

    @SerializedName("total_today_completed")
    private final int totalTodayCompleted;

    @SerializedName("total_today_in_progress")
    private final int totalTodayInProgress;

    @SerializedName("unspeakable_words_count")
    private final int unspeakableWordsCount;

    public static /* synthetic */ WordsUpdateDataResponse copy$default(WordsUpdateDataResponse wordsUpdateDataResponse, int i, int i2, int i3, int i4, int i5, int i6, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = wordsUpdateDataResponse.totalCompleted;
        }
        if ((i7 & 2) != 0) {
            i2 = wordsUpdateDataResponse.totalTodayCompleted;
        }
        if ((i7 & 4) != 0) {
            i3 = wordsUpdateDataResponse.totalInProgress;
        }
        if ((i7 & 8) != 0) {
            i4 = wordsUpdateDataResponse.totalTodayInProgress;
        }
        if ((i7 & 16) != 0) {
            i5 = wordsUpdateDataResponse.unspeakableWordsCount;
        }
        if ((i7 & 32) != 0) {
            i6 = wordsUpdateDataResponse.successTrainCount;
        }
        if ((i7 & 64) != 0) {
            list = wordsUpdateDataResponse.offsets;
        }
        int i8 = i6;
        List list2 = list;
        int i9 = i5;
        int i10 = i3;
        return wordsUpdateDataResponse.copy(i, i2, i10, i4, i9, i8, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotalCompleted() {
        return this.totalCompleted;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalTodayCompleted() {
        return this.totalTodayCompleted;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTotalInProgress() {
        return this.totalInProgress;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalTodayInProgress() {
        return this.totalTodayInProgress;
    }

    /* renamed from: component5, reason: from getter */
    public final int getUnspeakableWordsCount() {
        return this.unspeakableWordsCount;
    }

    /* renamed from: component6, reason: from getter */
    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    public final List<WordsOffset> component7() {
        return this.offsets;
    }

    public final WordsUpdateDataResponse copy(int totalCompleted, int totalTodayCompleted, int totalInProgress, int totalTodayInProgress, int unspeakableWordsCount, int successTrainCount, List<WordsOffset> offsets) {
        Intrinsics.checkNotNullParameter(offsets, "offsets");
        return new WordsUpdateDataResponse(totalCompleted, totalTodayCompleted, totalInProgress, totalTodayInProgress, unspeakableWordsCount, successTrainCount, offsets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsUpdateDataResponse)) {
            return false;
        }
        WordsUpdateDataResponse wordsUpdateDataResponse = (WordsUpdateDataResponse) other;
        return this.totalCompleted == wordsUpdateDataResponse.totalCompleted && this.totalTodayCompleted == wordsUpdateDataResponse.totalTodayCompleted && this.totalInProgress == wordsUpdateDataResponse.totalInProgress && this.totalTodayInProgress == wordsUpdateDataResponse.totalTodayInProgress && this.unspeakableWordsCount == wordsUpdateDataResponse.unspeakableWordsCount && this.successTrainCount == wordsUpdateDataResponse.successTrainCount && Intrinsics.areEqual(this.offsets, wordsUpdateDataResponse.offsets);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.totalCompleted) * 31) + Integer.hashCode(this.totalTodayCompleted)) * 31) + Integer.hashCode(this.totalInProgress)) * 31) + Integer.hashCode(this.totalTodayInProgress)) * 31) + Integer.hashCode(this.unspeakableWordsCount)) * 31) + Integer.hashCode(this.successTrainCount)) * 31) + this.offsets.hashCode();
    }

    public String toString() {
        return "WordsUpdateDataResponse(totalCompleted=" + this.totalCompleted + ", totalTodayCompleted=" + this.totalTodayCompleted + ", totalInProgress=" + this.totalInProgress + ", totalTodayInProgress=" + this.totalTodayInProgress + ", unspeakableWordsCount=" + this.unspeakableWordsCount + ", successTrainCount=" + this.successTrainCount + ", offsets=" + this.offsets + ")";
    }

    public WordsUpdateDataResponse(int i, int i2, int i3, int i4, int i5, int i6, List<WordsOffset> offsets) {
        Intrinsics.checkNotNullParameter(offsets, "offsets");
        this.totalCompleted = i;
        this.totalTodayCompleted = i2;
        this.totalInProgress = i3;
        this.totalTodayInProgress = i4;
        this.unspeakableWordsCount = i5;
        this.successTrainCount = i6;
        this.offsets = offsets;
    }

    public final int getTotalCompleted() {
        return this.totalCompleted;
    }

    public final int getTotalTodayCompleted() {
        return this.totalTodayCompleted;
    }

    public final int getTotalInProgress() {
        return this.totalInProgress;
    }

    public final int getTotalTodayInProgress() {
        return this.totalTodayInProgress;
    }

    public final int getUnspeakableWordsCount() {
        return this.unspeakableWordsCount;
    }

    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    public final List<WordsOffset> getOffsets() {
        return this.offsets;
    }
}
