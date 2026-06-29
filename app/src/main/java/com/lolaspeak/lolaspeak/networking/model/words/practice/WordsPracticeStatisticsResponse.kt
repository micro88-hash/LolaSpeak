package com.lolaspeak.lolaspeak.networking.model.words.practice;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem;
import io.sentry.profilemeasurements.ProfileMeasurement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeStatisticsResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003Je\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0006HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006("}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeStatisticsResponse;", "", "completed", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "totalCompleted", "", "inProgress", "totalInProgress", "percent", "successTrainCount", "wordsInProgressTotal", "wordsLearnedTotal", "<init>", "(Ljava/util/List;ILjava/util/List;IIIII)V", "getCompleted", "()Ljava/util/List;", "getTotalCompleted", "()I", "getInProgress", "getTotalInProgress", "getPercent", "getSuccessTrainCount", "getWordsInProgressTotal", "getWordsLearnedTotal", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPracticeStatisticsResponse {
    private final List<WordsProgressPackItem> completed;

    @SerializedName("in_progress")
    private final List<WordsProgressPackItem> inProgress;
    private final int percent;

    @SerializedName("success_train_count")
    private final int successTrainCount;

    @SerializedName("total_completed")
    private final int totalCompleted;

    @SerializedName("total_in_progress")
    private final int totalInProgress;

    @SerializedName("speakable_total_in_progress")
    private final int wordsInProgressTotal;

    @SerializedName("speakable_total_completed")
    private final int wordsLearnedTotal;

    public static /* synthetic */ WordsPracticeStatisticsResponse copy$default(WordsPracticeStatisticsResponse wordsPracticeStatisticsResponse, List list, int i, List list2, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = wordsPracticeStatisticsResponse.completed;
        }
        if ((i7 & 2) != 0) {
            i = wordsPracticeStatisticsResponse.totalCompleted;
        }
        if ((i7 & 4) != 0) {
            list2 = wordsPracticeStatisticsResponse.inProgress;
        }
        if ((i7 & 8) != 0) {
            i2 = wordsPracticeStatisticsResponse.totalInProgress;
        }
        if ((i7 & 16) != 0) {
            i3 = wordsPracticeStatisticsResponse.percent;
        }
        if ((i7 & 32) != 0) {
            i4 = wordsPracticeStatisticsResponse.successTrainCount;
        }
        if ((i7 & 64) != 0) {
            i5 = wordsPracticeStatisticsResponse.wordsInProgressTotal;
        }
        if ((i7 & 128) != 0) {
            i6 = wordsPracticeStatisticsResponse.wordsLearnedTotal;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = i3;
        int i11 = i4;
        return wordsPracticeStatisticsResponse.copy(list, i, list2, i2, i10, i11, i8, i9);
    }

    public final List<WordsProgressPackItem> component1() {
        return this.completed;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTotalCompleted() {
        return this.totalCompleted;
    }

    public final List<WordsProgressPackItem> component3() {
        return this.inProgress;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalInProgress() {
        return this.totalInProgress;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPercent() {
        return this.percent;
    }

    /* renamed from: component6, reason: from getter */
    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    /* renamed from: component7, reason: from getter */
    public final int getWordsInProgressTotal() {
        return this.wordsInProgressTotal;
    }

    /* renamed from: component8, reason: from getter */
    public final int getWordsLearnedTotal() {
        return this.wordsLearnedTotal;
    }

    public final WordsPracticeStatisticsResponse copy(List<WordsProgressPackItem> completed, int totalCompleted, List<WordsProgressPackItem> inProgress, int totalInProgress, int percent, int successTrainCount, int wordsInProgressTotal, int wordsLearnedTotal) {
        Intrinsics.checkNotNullParameter(completed, "completed");
        Intrinsics.checkNotNullParameter(inProgress, "inProgress");
        return new WordsPracticeStatisticsResponse(completed, totalCompleted, inProgress, totalInProgress, percent, successTrainCount, wordsInProgressTotal, wordsLearnedTotal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPracticeStatisticsResponse)) {
            return false;
        }
        WordsPracticeStatisticsResponse wordsPracticeStatisticsResponse = (WordsPracticeStatisticsResponse) other;
        return Intrinsics.areEqual(this.completed, wordsPracticeStatisticsResponse.completed) && this.totalCompleted == wordsPracticeStatisticsResponse.totalCompleted && Intrinsics.areEqual(this.inProgress, wordsPracticeStatisticsResponse.inProgress) && this.totalInProgress == wordsPracticeStatisticsResponse.totalInProgress && this.percent == wordsPracticeStatisticsResponse.percent && this.successTrainCount == wordsPracticeStatisticsResponse.successTrainCount && this.wordsInProgressTotal == wordsPracticeStatisticsResponse.wordsInProgressTotal && this.wordsLearnedTotal == wordsPracticeStatisticsResponse.wordsLearnedTotal;
    }

    public int hashCode() {
        return (((((((((((((this.completed.hashCode() * 31) + Integer.hashCode(this.totalCompleted)) * 31) + this.inProgress.hashCode()) * 31) + Integer.hashCode(this.totalInProgress)) * 31) + Integer.hashCode(this.percent)) * 31) + Integer.hashCode(this.successTrainCount)) * 31) + Integer.hashCode(this.wordsInProgressTotal)) * 31) + Integer.hashCode(this.wordsLearnedTotal);
    }

    public String toString() {
        return "WordsPracticeStatisticsResponse(completed=" + this.completed + ", totalCompleted=" + this.totalCompleted + ", inProgress=" + this.inProgress + ", totalInProgress=" + this.totalInProgress + ", percent=" + this.percent + ", successTrainCount=" + this.successTrainCount + ", wordsInProgressTotal=" + this.wordsInProgressTotal + ", wordsLearnedTotal=" + this.wordsLearnedTotal + ")";
    }

    public WordsPracticeStatisticsResponse(List<WordsProgressPackItem> completed, int i, List<WordsProgressPackItem> inProgress, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(completed, "completed");
        Intrinsics.checkNotNullParameter(inProgress, "inProgress");
        this.completed = completed;
        this.totalCompleted = i;
        this.inProgress = inProgress;
        this.totalInProgress = i2;
        this.percent = i3;
        this.successTrainCount = i4;
        this.wordsInProgressTotal = i5;
        this.wordsLearnedTotal = i6;
    }

    public final List<WordsProgressPackItem> getCompleted() {
        return this.completed;
    }

    public final int getTotalCompleted() {
        return this.totalCompleted;
    }

    public final List<WordsProgressPackItem> getInProgress() {
        return this.inProgress;
    }

    public final int getTotalInProgress() {
        return this.totalInProgress;
    }

    public final int getPercent() {
        return this.percent;
    }

    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    public final int getWordsInProgressTotal() {
        return this.wordsInProgressTotal;
    }

    public final int getWordsLearnedTotal() {
        return this.wordsLearnedTotal;
    }
}
