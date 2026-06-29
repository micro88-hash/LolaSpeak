package com.lolaspeak.lolaspeak.services.pronunciation.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProcessedPronunciationResult.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JM\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "", "transcription", "", "incorrectIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "correctIndices", "errorIndices", "score", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;F)V", "getTranscription", "()Ljava/lang/String;", "getIncorrectIndices", "()Ljava/util/List;", "getCorrectIndices", "getErrorIndices", "getScore", "()F", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ProcessedPronunciationResult {
    private final List<WordIndex> correctIndices;
    private final List<WordIndex> errorIndices;
    private final List<WordIndex> incorrectIndices;
    private final float score;
    private final String transcription;

    public static /* synthetic */ ProcessedPronunciationResult copy$default(ProcessedPronunciationResult processedPronunciationResult, String str, List list, List list2, List list3, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = processedPronunciationResult.transcription;
        }
        if ((i & 2) != 0) {
            list = processedPronunciationResult.incorrectIndices;
        }
        if ((i & 4) != 0) {
            list2 = processedPronunciationResult.correctIndices;
        }
        if ((i & 8) != 0) {
            list3 = processedPronunciationResult.errorIndices;
        }
        if ((i & 16) != 0) {
            f = processedPronunciationResult.score;
        }
        float f2 = f;
        List list4 = list2;
        return processedPronunciationResult.copy(str, list, list4, list3, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTranscription() {
        return this.transcription;
    }

    public final List<WordIndex> component2() {
        return this.incorrectIndices;
    }

    public final List<WordIndex> component3() {
        return this.correctIndices;
    }

    public final List<WordIndex> component4() {
        return this.errorIndices;
    }

    /* renamed from: component5, reason: from getter */
    public final float getScore() {
        return this.score;
    }

    public final ProcessedPronunciationResult copy(String transcription, List<WordIndex> incorrectIndices, List<WordIndex> correctIndices, List<WordIndex> errorIndices, float score) {
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(incorrectIndices, "incorrectIndices");
        Intrinsics.checkNotNullParameter(correctIndices, "correctIndices");
        Intrinsics.checkNotNullParameter(errorIndices, "errorIndices");
        return new ProcessedPronunciationResult(transcription, incorrectIndices, correctIndices, errorIndices, score);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessedPronunciationResult)) {
            return false;
        }
        ProcessedPronunciationResult processedPronunciationResult = (ProcessedPronunciationResult) other;
        return Intrinsics.areEqual(this.transcription, processedPronunciationResult.transcription) && Intrinsics.areEqual(this.incorrectIndices, processedPronunciationResult.incorrectIndices) && Intrinsics.areEqual(this.correctIndices, processedPronunciationResult.correctIndices) && Intrinsics.areEqual(this.errorIndices, processedPronunciationResult.errorIndices) && Float.compare(this.score, processedPronunciationResult.score) == 0;
    }

    public int hashCode() {
        return (((((((this.transcription.hashCode() * 31) + this.incorrectIndices.hashCode()) * 31) + this.correctIndices.hashCode()) * 31) + this.errorIndices.hashCode()) * 31) + Float.hashCode(this.score);
    }

    public String toString() {
        return "ProcessedPronunciationResult(transcription=" + this.transcription + ", incorrectIndices=" + this.incorrectIndices + ", correctIndices=" + this.correctIndices + ", errorIndices=" + this.errorIndices + ", score=" + this.score + ")";
    }

    public ProcessedPronunciationResult(String transcription, List<WordIndex> incorrectIndices, List<WordIndex> correctIndices, List<WordIndex> errorIndices, float f) {
        Intrinsics.checkNotNullParameter(transcription, "transcription");
        Intrinsics.checkNotNullParameter(incorrectIndices, "incorrectIndices");
        Intrinsics.checkNotNullParameter(correctIndices, "correctIndices");
        Intrinsics.checkNotNullParameter(errorIndices, "errorIndices");
        this.transcription = transcription;
        this.incorrectIndices = incorrectIndices;
        this.correctIndices = correctIndices;
        this.errorIndices = errorIndices;
        this.score = f;
    }

    public final String getTranscription() {
        return this.transcription;
    }

    public final List<WordIndex> getIncorrectIndices() {
        return this.incorrectIndices;
    }

    public final List<WordIndex> getCorrectIndices() {
        return this.correctIndices;
    }

    public final List<WordIndex> getErrorIndices() {
        return this.errorIndices;
    }

    public final float getScore() {
        return this.score;
    }
}
