package com.lolaspeak.lolaspeak.services.pronunciation.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationResponse.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/pronunciation/model/PronunciationResponse;", "", "fluency", "", "intonation", "charsPerSecond", "pred", "", "result", "", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationResult;", "charLevelsProbs", "<init>", "(FFFLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getFluency", "()F", "getIntonation", "getCharsPerSecond", "getPred", "()Ljava/lang/String;", "getResult", "()Ljava/util/List;", "getCharLevelsProbs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationResponse {

    @SerializedName("char_levels_probs")
    private final List<Float> charLevelsProbs;

    @SerializedName("chars_per_second")
    private final float charsPerSecond;
    private final float fluency;
    private final float intonation;
    private final String pred;
    private final List<PronunciationResult> result;

    public static /* synthetic */ PronunciationResponse copy$default(PronunciationResponse pronunciationResponse, float f, float f2, float f3, String str, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = pronunciationResponse.fluency;
        }
        if ((i & 2) != 0) {
            f2 = pronunciationResponse.intonation;
        }
        if ((i & 4) != 0) {
            f3 = pronunciationResponse.charsPerSecond;
        }
        if ((i & 8) != 0) {
            str = pronunciationResponse.pred;
        }
        if ((i & 16) != 0) {
            list = pronunciationResponse.result;
        }
        if ((i & 32) != 0) {
            list2 = pronunciationResponse.charLevelsProbs;
        }
        List list3 = list;
        List list4 = list2;
        return pronunciationResponse.copy(f, f2, f3, str, list3, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final float getFluency() {
        return this.fluency;
    }

    /* renamed from: component2, reason: from getter */
    public final float getIntonation() {
        return this.intonation;
    }

    /* renamed from: component3, reason: from getter */
    public final float getCharsPerSecond() {
        return this.charsPerSecond;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPred() {
        return this.pred;
    }

    public final List<PronunciationResult> component5() {
        return this.result;
    }

    public final List<Float> component6() {
        return this.charLevelsProbs;
    }

    public final PronunciationResponse copy(float fluency, float intonation, float charsPerSecond, String pred, List<PronunciationResult> result, List<Float> charLevelsProbs) {
        Intrinsics.checkNotNullParameter(pred, "pred");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(charLevelsProbs, "charLevelsProbs");
        return new PronunciationResponse(fluency, intonation, charsPerSecond, pred, result, charLevelsProbs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationResponse)) {
            return false;
        }
        PronunciationResponse pronunciationResponse = (PronunciationResponse) other;
        return Float.compare(this.fluency, pronunciationResponse.fluency) == 0 && Float.compare(this.intonation, pronunciationResponse.intonation) == 0 && Float.compare(this.charsPerSecond, pronunciationResponse.charsPerSecond) == 0 && Intrinsics.areEqual(this.pred, pronunciationResponse.pred) && Intrinsics.areEqual(this.result, pronunciationResponse.result) && Intrinsics.areEqual(this.charLevelsProbs, pronunciationResponse.charLevelsProbs);
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.fluency) * 31) + Float.hashCode(this.intonation)) * 31) + Float.hashCode(this.charsPerSecond)) * 31) + this.pred.hashCode()) * 31) + this.result.hashCode()) * 31) + this.charLevelsProbs.hashCode();
    }

    public String toString() {
        return "PronunciationResponse(fluency=" + this.fluency + ", intonation=" + this.intonation + ", charsPerSecond=" + this.charsPerSecond + ", pred=" + this.pred + ", result=" + this.result + ", charLevelsProbs=" + this.charLevelsProbs + ")";
    }

    public PronunciationResponse(float f, float f2, float f3, String pred, List<PronunciationResult> result, List<Float> charLevelsProbs) {
        Intrinsics.checkNotNullParameter(pred, "pred");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(charLevelsProbs, "charLevelsProbs");
        this.fluency = f;
        this.intonation = f2;
        this.charsPerSecond = f3;
        this.pred = pred;
        this.result = result;
        this.charLevelsProbs = charLevelsProbs;
    }

    public final float getFluency() {
        return this.fluency;
    }

    public final float getIntonation() {
        return this.intonation;
    }

    public final float getCharsPerSecond() {
        return this.charsPerSecond;
    }

    public final String getPred() {
        return this.pred;
    }

    public final List<PronunciationResult> getResult() {
        return this.result;
    }

    public final List<Float> getCharLevelsProbs() {
        return this.charLevelsProbs;
    }
}
