package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingProgressRequest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressRequest;", "", "recognizedString", "", "quality", "", "<init>", "(Ljava/lang/String;I)V", "getRecognizedString", "()Ljava/lang/String;", "getQuality", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingProgressRequest {
    private final int quality;

    @SerializedName("recognized_string")
    private final String recognizedString;

    public static /* synthetic */ GrammarSpeakingProgressRequest copy$default(GrammarSpeakingProgressRequest grammarSpeakingProgressRequest, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = grammarSpeakingProgressRequest.recognizedString;
        }
        if ((i2 & 2) != 0) {
            i = grammarSpeakingProgressRequest.quality;
        }
        return grammarSpeakingProgressRequest.copy(str, i);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRecognizedString() {
        return this.recognizedString;
    }

    /* renamed from: component2, reason: from getter */
    public final int getQuality() {
        return this.quality;
    }

    public final GrammarSpeakingProgressRequest copy(String recognizedString, int quality) {
        Intrinsics.checkNotNullParameter(recognizedString, "recognizedString");
        return new GrammarSpeakingProgressRequest(recognizedString, quality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingProgressRequest)) {
            return false;
        }
        GrammarSpeakingProgressRequest grammarSpeakingProgressRequest = (GrammarSpeakingProgressRequest) other;
        return Intrinsics.areEqual(this.recognizedString, grammarSpeakingProgressRequest.recognizedString) && this.quality == grammarSpeakingProgressRequest.quality;
    }

    public int hashCode() {
        return (this.recognizedString.hashCode() * 31) + Integer.hashCode(this.quality);
    }

    public String toString() {
        return "GrammarSpeakingProgressRequest(recognizedString=" + this.recognizedString + ", quality=" + this.quality + ")";
    }

    public GrammarSpeakingProgressRequest(String recognizedString, int i) {
        Intrinsics.checkNotNullParameter(recognizedString, "recognizedString");
        this.recognizedString = recognizedString;
        this.quality = i;
    }

    public final String getRecognizedString() {
        return this.recognizedString;
    }

    public final int getQuality() {
        return this.quality;
    }
}
