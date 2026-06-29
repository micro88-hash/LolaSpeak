package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* compiled from: GrammarSpeakingCompareResponse.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareResponse;", "", "meaning", "", "grammar", "<init>", "(ZZ)V", "getMeaning", "()Z", "getGrammar", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingCompareResponse {
    private final boolean grammar;
    private final boolean meaning;

    public static /* synthetic */ GrammarSpeakingCompareResponse copy$default(GrammarSpeakingCompareResponse grammarSpeakingCompareResponse, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = grammarSpeakingCompareResponse.meaning;
        }
        if ((i & 2) != 0) {
            z2 = grammarSpeakingCompareResponse.grammar;
        }
        return grammarSpeakingCompareResponse.copy(z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getMeaning() {
        return this.meaning;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getGrammar() {
        return this.grammar;
    }

    public final GrammarSpeakingCompareResponse copy(boolean meaning, boolean grammar) {
        return new GrammarSpeakingCompareResponse(meaning, grammar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingCompareResponse)) {
            return false;
        }
        GrammarSpeakingCompareResponse grammarSpeakingCompareResponse = (GrammarSpeakingCompareResponse) other;
        return this.meaning == grammarSpeakingCompareResponse.meaning && this.grammar == grammarSpeakingCompareResponse.grammar;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.meaning) * 31) + Boolean.hashCode(this.grammar);
    }

    public String toString() {
        return "GrammarSpeakingCompareResponse(meaning=" + this.meaning + ", grammar=" + this.grammar + ")";
    }

    public GrammarSpeakingCompareResponse(boolean z, boolean z2) {
        this.meaning = z;
        this.grammar = z2;
    }

    public final boolean getMeaning() {
        return this.meaning;
    }

    public final boolean getGrammar() {
        return this.grammar;
    }
}
