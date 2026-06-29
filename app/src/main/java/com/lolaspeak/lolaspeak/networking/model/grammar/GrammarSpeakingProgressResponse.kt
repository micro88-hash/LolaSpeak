package com.lolaspeak.lolaspeak.networking.model.grammar;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingProgressResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressResponse;", "", "completed", "", "nextAnswer", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "nextPhrases", "", "<init>", "(ZLcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;Ljava/util/List;)V", "getCompleted", "()Z", "getNextAnswer", "()Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "getNextPhrases", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GrammarSpeakingProgressResponse {
    private final boolean completed;

    @SerializedName("next_answer")
    private final GrammarSpeakingPhrase nextAnswer;

    @SerializedName("next_phrases")
    private final List<GrammarSpeakingPhrase> nextPhrases;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GrammarSpeakingProgressResponse copy$default(GrammarSpeakingProgressResponse grammarSpeakingProgressResponse, boolean z, GrammarSpeakingPhrase grammarSpeakingPhrase, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = grammarSpeakingProgressResponse.completed;
        }
        if ((i & 2) != 0) {
            grammarSpeakingPhrase = grammarSpeakingProgressResponse.nextAnswer;
        }
        if ((i & 4) != 0) {
            list = grammarSpeakingProgressResponse.nextPhrases;
        }
        return grammarSpeakingProgressResponse.copy(z, grammarSpeakingPhrase, list);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* renamed from: component2, reason: from getter */
    public final GrammarSpeakingPhrase getNextAnswer() {
        return this.nextAnswer;
    }

    public final List<GrammarSpeakingPhrase> component3() {
        return this.nextPhrases;
    }

    public final GrammarSpeakingProgressResponse copy(boolean completed, GrammarSpeakingPhrase nextAnswer, List<GrammarSpeakingPhrase> nextPhrases) {
        Intrinsics.checkNotNullParameter(nextPhrases, "nextPhrases");
        return new GrammarSpeakingProgressResponse(completed, nextAnswer, nextPhrases);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrammarSpeakingProgressResponse)) {
            return false;
        }
        GrammarSpeakingProgressResponse grammarSpeakingProgressResponse = (GrammarSpeakingProgressResponse) other;
        return this.completed == grammarSpeakingProgressResponse.completed && Intrinsics.areEqual(this.nextAnswer, grammarSpeakingProgressResponse.nextAnswer) && Intrinsics.areEqual(this.nextPhrases, grammarSpeakingProgressResponse.nextPhrases);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.completed) * 31;
        GrammarSpeakingPhrase grammarSpeakingPhrase = this.nextAnswer;
        return ((hashCode + (grammarSpeakingPhrase == null ? 0 : grammarSpeakingPhrase.hashCode())) * 31) + this.nextPhrases.hashCode();
    }

    public String toString() {
        return "GrammarSpeakingProgressResponse(completed=" + this.completed + ", nextAnswer=" + this.nextAnswer + ", nextPhrases=" + this.nextPhrases + ")";
    }

    public GrammarSpeakingProgressResponse(boolean z, GrammarSpeakingPhrase grammarSpeakingPhrase, List<GrammarSpeakingPhrase> nextPhrases) {
        Intrinsics.checkNotNullParameter(nextPhrases, "nextPhrases");
        this.completed = z;
        this.nextAnswer = grammarSpeakingPhrase;
        this.nextPhrases = nextPhrases;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final GrammarSpeakingPhrase getNextAnswer() {
        return this.nextAnswer;
    }

    public final List<GrammarSpeakingPhrase> getNextPhrases() {
        return this.nextPhrases;
    }
}
