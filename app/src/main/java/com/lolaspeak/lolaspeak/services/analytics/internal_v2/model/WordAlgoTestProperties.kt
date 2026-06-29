package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordAlgoTestProperties.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/WordAlgoTestProperties;", "", "model", "", "skipRate", "", "<init>", "(Ljava/lang/String;F)V", "getModel", "()Ljava/lang/String;", "getSkipRate", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class WordAlgoTestProperties {
    private final String model;

    @SerializedName("skip_rate")
    private final float skipRate;

    public static /* synthetic */ WordAlgoTestProperties copy$default(WordAlgoTestProperties wordAlgoTestProperties, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wordAlgoTestProperties.model;
        }
        if ((i & 2) != 0) {
            f = wordAlgoTestProperties.skipRate;
        }
        return wordAlgoTestProperties.copy(str, f);
    }

    /* renamed from: component1, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* renamed from: component2, reason: from getter */
    public final float getSkipRate() {
        return this.skipRate;
    }

    public final WordAlgoTestProperties copy(String model, float skipRate) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new WordAlgoTestProperties(model, skipRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WordAlgoTestProperties)) {
            return false;
        }
        WordAlgoTestProperties wordAlgoTestProperties = (WordAlgoTestProperties) other;
        return Intrinsics.areEqual(this.model, wordAlgoTestProperties.model) && Float.compare(this.skipRate, wordAlgoTestProperties.skipRate) == 0;
    }

    public int hashCode() {
        return (this.model.hashCode() * 31) + Float.hashCode(this.skipRate);
    }

    public String toString() {
        return "WordAlgoTestProperties(model=" + this.model + ", skipRate=" + this.skipRate + ")";
    }

    public WordAlgoTestProperties(String model, float f) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.skipRate = f;
    }

    public final String getModel() {
        return this.model;
    }

    public final float getSkipRate() {
        return this.skipRate;
    }
}
