package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingPhraseProgress.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhraseProgress;", "", "id", "", "phraseId", "quality", "recognizedText", "", "<init>", "(IIILjava/lang/String;)V", "getId", "()I", "getPhraseId", "getQuality", "getRecognizedText", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingPhraseProgress {
    private final int id;

    @SerializedName("phrase_id")
    private final int phraseId;
    private final int quality;

    @SerializedName("recognized_text")
    private final String recognizedText;

    public static /* synthetic */ GrammarSpeakingPhraseProgress copy$default(GrammarSpeakingPhraseProgress grammarSpeakingPhraseProgress, int i, int i2, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = grammarSpeakingPhraseProgress.id;
        }
        if ((i4 & 2) != 0) {
            i2 = grammarSpeakingPhraseProgress.phraseId;
        }
        if ((i4 & 4) != 0) {
            i3 = grammarSpeakingPhraseProgress.quality;
        }
        if ((i4 & 8) != 0) {
            str = grammarSpeakingPhraseProgress.recognizedText;
        }
        return grammarSpeakingPhraseProgress.copy(i, i2, i3, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final int getPhraseId() {
        return this.phraseId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getQuality() {
        return this.quality;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRecognizedText() {
        return this.recognizedText;
    }

    public final GrammarSpeakingPhraseProgress copy(int id, int phraseId, int quality, String recognizedText) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        return new GrammarSpeakingPhraseProgress(id, phraseId, quality, recognizedText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingPhraseProgress)) {
            return false;
        }
        GrammarSpeakingPhraseProgress grammarSpeakingPhraseProgress = (GrammarSpeakingPhraseProgress) other;
        return this.id == grammarSpeakingPhraseProgress.id && this.phraseId == grammarSpeakingPhraseProgress.phraseId && this.quality == grammarSpeakingPhraseProgress.quality && Intrinsics.areEqual(this.recognizedText, grammarSpeakingPhraseProgress.recognizedText);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.phraseId)) * 31) + Integer.hashCode(this.quality)) * 31) + this.recognizedText.hashCode();
    }

    public String toString() {
        return "GrammarSpeakingPhraseProgress(id=" + this.id + ", phraseId=" + this.phraseId + ", quality=" + this.quality + ", recognizedText=" + this.recognizedText + ")";
    }

    public GrammarSpeakingPhraseProgress(int i, int i2, int i3, String recognizedText) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        this.id = i;
        this.phraseId = i2;
        this.quality = i3;
        this.recognizedText = recognizedText;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPhraseId() {
        return this.phraseId;
    }

    public final int getQuality() {
        return this.quality;
    }

    public final String getRecognizedText() {
        return this.recognizedText;
    }
}
