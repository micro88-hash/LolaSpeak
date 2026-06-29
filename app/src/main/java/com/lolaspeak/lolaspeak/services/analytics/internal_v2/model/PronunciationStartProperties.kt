package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationStartProperties.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J:\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PronunciationStartProperties;", "", "phrasePackId", "", "episodeId", "practiceSessionId", "", "fromJourney", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)V", "getPhrasePackId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEpisodeId", "getPracticeSessionId", "()Ljava/lang/String;", "getFromJourney", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/PronunciationStartProperties;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PronunciationStartProperties {

    @SerializedName("episode_id")
    private final Integer episodeId;

    @SerializedName("from_journey")
    private final boolean fromJourney;

    @SerializedName("phrase_pack_id")
    private final Integer phrasePackId;

    @SerializedName("practice_session_id")
    private final String practiceSessionId;

    public static /* synthetic */ PronunciationStartProperties copy$default(PronunciationStartProperties pronunciationStartProperties, Integer num, Integer num2, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            num = pronunciationStartProperties.phrasePackId;
        }
        if ((i & 2) != 0) {
            num2 = pronunciationStartProperties.episodeId;
        }
        if ((i & 4) != 0) {
            str = pronunciationStartProperties.practiceSessionId;
        }
        if ((i & 8) != 0) {
            z = pronunciationStartProperties.fromJourney;
        }
        return pronunciationStartProperties.copy(num, num2, str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getPhrasePackId() {
        return this.phrasePackId;
    }

    /* renamed from: component2, reason: from getter */
    public final Integer getEpisodeId() {
        return this.episodeId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getFromJourney() {
        return this.fromJourney;
    }

    public final PronunciationStartProperties copy(Integer phrasePackId, Integer episodeId, String practiceSessionId, boolean fromJourney) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        return new PronunciationStartProperties(phrasePackId, episodeId, practiceSessionId, fromJourney);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PronunciationStartProperties)) {
            return false;
        }
        PronunciationStartProperties pronunciationStartProperties = (PronunciationStartProperties) other;
        return Intrinsics.areEqual(this.phrasePackId, pronunciationStartProperties.phrasePackId) && Intrinsics.areEqual(this.episodeId, pronunciationStartProperties.episodeId) && Intrinsics.areEqual(this.practiceSessionId, pronunciationStartProperties.practiceSessionId) && this.fromJourney == pronunciationStartProperties.fromJourney;
    }

    public int hashCode() {
        Integer num = this.phrasePackId;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.episodeId;
        return ((((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + this.practiceSessionId.hashCode()) * 31) + Boolean.hashCode(this.fromJourney);
    }

    public String toString() {
        return "PronunciationStartProperties(phrasePackId=" + this.phrasePackId + ", episodeId=" + this.episodeId + ", practiceSessionId=" + this.practiceSessionId + ", fromJourney=" + this.fromJourney + ")";
    }

    public PronunciationStartProperties(Integer num, Integer num2, String practiceSessionId, boolean z) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        this.phrasePackId = num;
        this.episodeId = num2;
        this.practiceSessionId = practiceSessionId;
        this.fromJourney = z;
    }

    public final Integer getPhrasePackId() {
        return this.phrasePackId;
    }

    public final Integer getEpisodeId() {
        return this.episodeId;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final boolean getFromJourney() {
        return this.fromJourney;
    }
}
