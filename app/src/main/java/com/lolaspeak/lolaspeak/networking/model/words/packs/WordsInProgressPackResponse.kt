package com.lolaspeak.lolaspeak.networking.model.words.packs;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsInProgressPackResponse.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsInProgressPackResponse;", "", "inProgress", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "successTrainCount", "", "secondsNextPractice", "", "practiceAvailable", "", "<init>", "(Ljava/util/List;IJZ)V", "getInProgress", "()Ljava/util/List;", "getSuccessTrainCount", "()I", "getSecondsNextPractice", "()J", "getPracticeAvailable", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsInProgressPackResponse {

    @SerializedName("in_progress")
    private final List<WordsProgressPackItem> inProgress;

    @SerializedName("practice_available")
    private final boolean practiceAvailable;

    @SerializedName("seconds_next_practice")
    private final long secondsNextPractice;

    @SerializedName("success_train_count")
    private final int successTrainCount;

    public static /* synthetic */ WordsInProgressPackResponse copy$default(WordsInProgressPackResponse wordsInProgressPackResponse, List list, int i, long j, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = wordsInProgressPackResponse.inProgress;
        }
        if ((i2 & 2) != 0) {
            i = wordsInProgressPackResponse.successTrainCount;
        }
        if ((i2 & 4) != 0) {
            j = wordsInProgressPackResponse.secondsNextPractice;
        }
        if ((i2 & 8) != 0) {
            z = wordsInProgressPackResponse.practiceAvailable;
        }
        boolean z2 = z;
        return wordsInProgressPackResponse.copy(list, i, j, z2);
    }

    public final List<WordsProgressPackItem> component1() {
        return this.inProgress;
    }

    /* renamed from: component2, reason: from getter */
    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    /* renamed from: component3, reason: from getter */
    public final long getSecondsNextPractice() {
        return this.secondsNextPractice;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getPracticeAvailable() {
        return this.practiceAvailable;
    }

    public final WordsInProgressPackResponse copy(List<WordsProgressPackItem> inProgress, int successTrainCount, long secondsNextPractice, boolean practiceAvailable) {
        Intrinsics.checkNotNullParameter(inProgress, "inProgress");
        return new WordsInProgressPackResponse(inProgress, successTrainCount, secondsNextPractice, practiceAvailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsInProgressPackResponse)) {
            return false;
        }
        WordsInProgressPackResponse wordsInProgressPackResponse = (WordsInProgressPackResponse) other;
        return Intrinsics.areEqual(this.inProgress, wordsInProgressPackResponse.inProgress) && this.successTrainCount == wordsInProgressPackResponse.successTrainCount && this.secondsNextPractice == wordsInProgressPackResponse.secondsNextPractice && this.practiceAvailable == wordsInProgressPackResponse.practiceAvailable;
    }

    public int hashCode() {
        return (((((this.inProgress.hashCode() * 31) + Integer.hashCode(this.successTrainCount)) * 31) + Long.hashCode(this.secondsNextPractice)) * 31) + Boolean.hashCode(this.practiceAvailable);
    }

    public String toString() {
        return "WordsInProgressPackResponse(inProgress=" + this.inProgress + ", successTrainCount=" + this.successTrainCount + ", secondsNextPractice=" + this.secondsNextPractice + ", practiceAvailable=" + this.practiceAvailable + ")";
    }

    public WordsInProgressPackResponse(List<WordsProgressPackItem> inProgress, int i, long j, boolean z) {
        Intrinsics.checkNotNullParameter(inProgress, "inProgress");
        this.inProgress = inProgress;
        this.successTrainCount = i;
        this.secondsNextPractice = j;
        this.practiceAvailable = z;
    }

    public final List<WordsProgressPackItem> getInProgress() {
        return this.inProgress;
    }

    public final int getSuccessTrainCount() {
        return this.successTrainCount;
    }

    public final long getSecondsNextPractice() {
        return this.secondsNextPractice;
    }

    public final boolean getPracticeAvailable() {
        return this.practiceAvailable;
    }
}
