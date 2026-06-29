package com.lolaspeak.lolaspeak.networking.model.words.main;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import kotlin.Metadata;

/* compiled from: WordsPackProgress.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsPackProgress;", "", "total", "", "completed", "inProgress", "<init>", "(III)V", "getTotal", "()I", "getCompleted", "getInProgress", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordsPackProgress {
    private final int completed;

    @SerializedName("in_progress")
    private final int inProgress;
    private final int total;

    public static /* synthetic */ WordsPackProgress copy$default(WordsPackProgress wordsPackProgress, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = wordsPackProgress.total;
        }
        if ((i4 & 2) != 0) {
            i2 = wordsPackProgress.completed;
        }
        if ((i4 & 4) != 0) {
            i3 = wordsPackProgress.inProgress;
        }
        return wordsPackProgress.copy(i, i2, i3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCompleted() {
        return this.completed;
    }

    /* renamed from: component3, reason: from getter */
    public final int getInProgress() {
        return this.inProgress;
    }

    public final WordsPackProgress copy(int total, int completed, int inProgress) {
        return new WordsPackProgress(total, completed, inProgress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordsPackProgress)) {
            return false;
        }
        WordsPackProgress wordsPackProgress = (WordsPackProgress) other;
        return this.total == wordsPackProgress.total && this.completed == wordsPackProgress.completed && this.inProgress == wordsPackProgress.inProgress;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.total) * 31) + Integer.hashCode(this.completed)) * 31) + Integer.hashCode(this.inProgress);
    }

    public String toString() {
        return "WordsPackProgress(total=" + this.total + ", completed=" + this.completed + ", inProgress=" + this.inProgress + ")";
    }

    public WordsPackProgress(int i, int i2, int i3) {
        this.total = i;
        this.completed = i2;
        this.inProgress = i3;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getCompleted() {
        return this.completed;
    }

    public final int getInProgress() {
        return this.inProgress;
    }
}
