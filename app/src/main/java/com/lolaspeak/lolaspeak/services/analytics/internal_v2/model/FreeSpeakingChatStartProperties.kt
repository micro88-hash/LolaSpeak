package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingChatStartProperties.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/FreeSpeakingChatStartProperties;", "", "id", "", "practiceSessionId", "", "fromJourney", "", "<init>", "(ILjava/lang/String;Z)V", "getId", "()I", "getPracticeSessionId", "()Ljava/lang/String;", "getFromJourney", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingChatStartProperties {

    @SerializedName("from_journey")
    private final boolean fromJourney;
    private final int id;

    @SerializedName("practice_session_id")
    private final String practiceSessionId;

    public static /* synthetic */ FreeSpeakingChatStartProperties copy$default(FreeSpeakingChatStartProperties freeSpeakingChatStartProperties, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = freeSpeakingChatStartProperties.id;
        }
        if ((i2 & 2) != 0) {
            str = freeSpeakingChatStartProperties.practiceSessionId;
        }
        if ((i2 & 4) != 0) {
            z = freeSpeakingChatStartProperties.fromJourney;
        }
        return freeSpeakingChatStartProperties.copy(i, str, z);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getFromJourney() {
        return this.fromJourney;
    }

    public final FreeSpeakingChatStartProperties copy(int id, String practiceSessionId, boolean fromJourney) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        return new FreeSpeakingChatStartProperties(id, practiceSessionId, fromJourney);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingChatStartProperties)) {
            return false;
        }
        FreeSpeakingChatStartProperties freeSpeakingChatStartProperties = (FreeSpeakingChatStartProperties) other;
        return this.id == freeSpeakingChatStartProperties.id && Intrinsics.areEqual(this.practiceSessionId, freeSpeakingChatStartProperties.practiceSessionId) && this.fromJourney == freeSpeakingChatStartProperties.fromJourney;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.practiceSessionId.hashCode()) * 31) + Boolean.hashCode(this.fromJourney);
    }

    public String toString() {
        return "FreeSpeakingChatStartProperties(id=" + this.id + ", practiceSessionId=" + this.practiceSessionId + ", fromJourney=" + this.fromJourney + ")";
    }

    public FreeSpeakingChatStartProperties(int i, String practiceSessionId, boolean z) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        this.id = i;
        this.practiceSessionId = practiceSessionId;
        this.fromJourney = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final boolean getFromJourney() {
        return this.fromJourney;
    }
}
