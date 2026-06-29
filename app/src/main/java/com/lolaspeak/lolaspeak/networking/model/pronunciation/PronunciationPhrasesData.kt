package com.lolaspeak.lolaspeak.networking.model.pronunciation;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationPhrasesData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrasesData;", "", "data", "", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrase;", "transcriptionElements", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getData", "()Ljava/util/List;", "getTranscriptionElements", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationPhrasesData {
    private final List<PronunciationPhrase> data;

    @SerializedName("transcription_elements")
    private final List<TranscriptionElement> transcriptionElements;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PronunciationPhrasesData copy$default(PronunciationPhrasesData pronunciationPhrasesData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pronunciationPhrasesData.data;
        }
        if ((i & 2) != 0) {
            list2 = pronunciationPhrasesData.transcriptionElements;
        }
        return pronunciationPhrasesData.copy(list, list2);
    }

    public final List<PronunciationPhrase> component1() {
        return this.data;
    }

    public final List<TranscriptionElement> component2() {
        return this.transcriptionElements;
    }

    public final PronunciationPhrasesData copy(List<PronunciationPhrase> data, List<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        return new PronunciationPhrasesData(data, transcriptionElements);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationPhrasesData)) {
            return false;
        }
        PronunciationPhrasesData pronunciationPhrasesData = (PronunciationPhrasesData) other;
        return Intrinsics.areEqual(this.data, pronunciationPhrasesData.data) && Intrinsics.areEqual(this.transcriptionElements, pronunciationPhrasesData.transcriptionElements);
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + this.transcriptionElements.hashCode();
    }

    public String toString() {
        return "PronunciationPhrasesData(data=" + this.data + ", transcriptionElements=" + this.transcriptionElements + ")";
    }

    public PronunciationPhrasesData(List<PronunciationPhrase> data, List<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        this.data = data;
        this.transcriptionElements = transcriptionElements;
    }

    public final List<PronunciationPhrase> getData() {
        return this.data;
    }

    public final List<TranscriptionElement> getTranscriptionElements() {
        return this.transcriptionElements;
    }
}
