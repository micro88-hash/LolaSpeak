package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeStartProperties.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EpisodeStartProperties;", "", "id", "", "mode", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EpisodeStartMode;", "practiceSessionId", "", "fromJourney", "", "<init>", "(ILcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EpisodeStartMode;Ljava/lang/String;Z)V", "getId", "()I", "getMode", "()Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/EpisodeStartMode;", "getPracticeSessionId", "()Ljava/lang/String;", "getFromJourney", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EpisodeStartProperties {

    @SerializedName("from_journey")
    private final boolean fromJourney;
    private final int id;
    private final EpisodeStartMode mode;

    @SerializedName("practice_session_id")
    private final String practiceSessionId;

    public static /* synthetic */ EpisodeStartProperties copy$default(EpisodeStartProperties episodeStartProperties, int i, EpisodeStartMode episodeStartMode, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = episodeStartProperties.id;
        }
        if ((i2 & 2) != 0) {
            episodeStartMode = episodeStartProperties.mode;
        }
        if ((i2 & 4) != 0) {
            str = episodeStartProperties.practiceSessionId;
        }
        if ((i2 & 8) != 0) {
            z = episodeStartProperties.fromJourney;
        }
        return episodeStartProperties.copy(i, episodeStartMode, str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final EpisodeStartMode getMode() {
        return this.mode;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getFromJourney() {
        return this.fromJourney;
    }

    public final EpisodeStartProperties copy(int id, EpisodeStartMode mode, String practiceSessionId, boolean fromJourney) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        return new EpisodeStartProperties(id, mode, practiceSessionId, fromJourney);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EpisodeStartProperties)) {
            return false;
        }
        EpisodeStartProperties episodeStartProperties = (EpisodeStartProperties) other;
        return this.id == episodeStartProperties.id && this.mode == episodeStartProperties.mode && Intrinsics.areEqual(this.practiceSessionId, episodeStartProperties.practiceSessionId) && this.fromJourney == episodeStartProperties.fromJourney;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.mode.hashCode()) * 31) + this.practiceSessionId.hashCode()) * 31) + Boolean.hashCode(this.fromJourney);
    }

    public String toString() {
        return "EpisodeStartProperties(id=" + this.id + ", mode=" + this.mode + ", practiceSessionId=" + this.practiceSessionId + ", fromJourney=" + this.fromJourney + ")";
    }

    public EpisodeStartProperties(int i, EpisodeStartMode mode, String practiceSessionId, boolean z) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        this.id = i;
        this.mode = mode;
        this.practiceSessionId = practiceSessionId;
        this.fromJourney = z;
    }

    public final int getId() {
        return this.id;
    }

    public final EpisodeStartMode getMode() {
        return this.mode;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final boolean getFromJourney() {
        return this.fromJourney;
    }
}
