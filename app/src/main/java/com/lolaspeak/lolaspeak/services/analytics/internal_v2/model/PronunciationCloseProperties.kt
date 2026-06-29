package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationCloseProperties.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PronunciationCloseProperties;", "", "practiceSessionId", "", "completionRate", "", "quality", "<init>", "(Ljava/lang/String;FLjava/lang/Float;)V", "getPracticeSessionId", "()Ljava/lang/String;", "getCompletionRate", "()F", "getQuality", "()Ljava/lang/Float;", "Ljava/lang/Float;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;FLjava/lang/Float;)Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PronunciationCloseProperties;", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationCloseProperties {

    @SerializedName("completion_rate")
    private final float completionRate;

    @SerializedName("practice_session_id")
    private final String practiceSessionId;
    private final Float quality;

    public static /* synthetic */ PronunciationCloseProperties copy$default(PronunciationCloseProperties pronunciationCloseProperties, String str, float f, Float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pronunciationCloseProperties.practiceSessionId;
        }
        if ((i & 2) != 0) {
            f = pronunciationCloseProperties.completionRate;
        }
        if ((i & 4) != 0) {
            f2 = pronunciationCloseProperties.quality;
        }
        return pronunciationCloseProperties.copy(str, f, f2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    /* renamed from: component2, reason: from getter */
    public final float getCompletionRate() {
        return this.completionRate;
    }

    /* renamed from: component3, reason: from getter */
    public final Float getQuality() {
        return this.quality;
    }

    public final PronunciationCloseProperties copy(String practiceSessionId, float completionRate, Float quality) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        return new PronunciationCloseProperties(practiceSessionId, completionRate, quality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationCloseProperties)) {
            return false;
        }
        PronunciationCloseProperties pronunciationCloseProperties = (PronunciationCloseProperties) other;
        return Intrinsics.areEqual(this.practiceSessionId, pronunciationCloseProperties.practiceSessionId) && Float.compare(this.completionRate, pronunciationCloseProperties.completionRate) == 0 && Intrinsics.areEqual((Object) this.quality, (Object) pronunciationCloseProperties.quality);
    }

    public int hashCode() {
        int hashCode = ((this.practiceSessionId.hashCode() * 31) + Float.hashCode(this.completionRate)) * 31;
        Float f = this.quality;
        return hashCode + (f == null ? 0 : f.hashCode());
    }

    public String toString() {
        return "PronunciationCloseProperties(practiceSessionId=" + this.practiceSessionId + ", completionRate=" + this.completionRate + ", quality=" + this.quality + ")";
    }

    public PronunciationCloseProperties(String practiceSessionId, float f, Float f2) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        this.practiceSessionId = practiceSessionId;
        this.completionRate = f;
        this.quality = f2;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final float getCompletionRate() {
        return this.completionRate;
    }

    public final Float getQuality() {
        return this.quality;
    }
}
