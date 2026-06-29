package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChatStartProperties.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/ChatStartProperties;", "", "id", "", "practiceSessionId", "", "level", "fromJourney", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Z)V", "getId", "()I", "getPracticeSessionId", "()Ljava/lang/String;", "getLevel", "getFromJourney", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ChatStartProperties {

    @SerializedName("from_journey")
    private final boolean fromJourney;
    private final int id;
    private final String level;

    @SerializedName("practice_session_id")
    private final String practiceSessionId;

    public static /* synthetic */ ChatStartProperties copy$default(ChatStartProperties chatStartProperties, int i, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = chatStartProperties.id;
        }
        if ((i2 & 2) != 0) {
            str = chatStartProperties.practiceSessionId;
        }
        if ((i2 & 4) != 0) {
            str2 = chatStartProperties.level;
        }
        if ((i2 & 8) != 0) {
            z = chatStartProperties.fromJourney;
        }
        return chatStartProperties.copy(i, str, str2, z);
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
    public final String getLevel() {
        return this.level;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getFromJourney() {
        return this.fromJourney;
    }

    public final ChatStartProperties copy(int id, String practiceSessionId, String level, boolean fromJourney) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        Intrinsics.checkNotNullParameter(level, "level");
        return new ChatStartProperties(id, practiceSessionId, level, fromJourney);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatStartProperties)) {
            return false;
        }
        ChatStartProperties chatStartProperties = (ChatStartProperties) other;
        return this.id == chatStartProperties.id && Intrinsics.areEqual(this.practiceSessionId, chatStartProperties.practiceSessionId) && Intrinsics.areEqual(this.level, chatStartProperties.level) && this.fromJourney == chatStartProperties.fromJourney;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.id) * 31) + this.practiceSessionId.hashCode()) * 31) + this.level.hashCode()) * 31) + Boolean.hashCode(this.fromJourney);
    }

    public String toString() {
        return "ChatStartProperties(id=" + this.id + ", practiceSessionId=" + this.practiceSessionId + ", level=" + this.level + ", fromJourney=" + this.fromJourney + ")";
    }

    public ChatStartProperties(int i, String practiceSessionId, String level, boolean z) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        Intrinsics.checkNotNullParameter(level, "level");
        this.id = i;
        this.practiceSessionId = practiceSessionId;
        this.level = level;
        this.fromJourney = z;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final String getLevel() {
        return this.level;
    }

    public final boolean getFromJourney() {
        return this.fromJourney;
    }
}
