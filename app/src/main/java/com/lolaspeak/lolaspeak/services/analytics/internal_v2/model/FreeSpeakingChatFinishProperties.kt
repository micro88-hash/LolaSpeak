package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingChatFinishProperties.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/FreeSpeakingChatFinishProperties;", "", "practiceSessionId", "", "quality", "", "<init>", "(Ljava/lang/String;F)V", "getPracticeSessionId", "()Ljava/lang/String;", "getQuality", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FreeSpeakingChatFinishProperties {

    @SerializedName("practice_session_id")
    private final String practiceSessionId;
    private final float quality;

    public static /* synthetic */ FreeSpeakingChatFinishProperties copy$default(FreeSpeakingChatFinishProperties freeSpeakingChatFinishProperties, String str, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = freeSpeakingChatFinishProperties.practiceSessionId;
        }
        if ((i & 2) != 0) {
            f = freeSpeakingChatFinishProperties.quality;
        }
        return freeSpeakingChatFinishProperties.copy(str, f);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    /* renamed from: component2, reason: from getter */
    public final float getQuality() {
        return this.quality;
    }

    public final FreeSpeakingChatFinishProperties copy(String practiceSessionId, float quality) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        return new FreeSpeakingChatFinishProperties(practiceSessionId, quality);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeSpeakingChatFinishProperties)) {
            return false;
        }
        FreeSpeakingChatFinishProperties freeSpeakingChatFinishProperties = (FreeSpeakingChatFinishProperties) other;
        return Intrinsics.areEqual(this.practiceSessionId, freeSpeakingChatFinishProperties.practiceSessionId) && Float.compare(this.quality, freeSpeakingChatFinishProperties.quality) == 0;
    }

    public int hashCode() {
        return (this.practiceSessionId.hashCode() * 31) + Float.hashCode(this.quality);
    }

    public String toString() {
        return "FreeSpeakingChatFinishProperties(practiceSessionId=" + this.practiceSessionId + ", quality=" + this.quality + ")";
    }

    public FreeSpeakingChatFinishProperties(String practiceSessionId, float f) {
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        this.practiceSessionId = practiceSessionId;
        this.quality = f;
    }

    public final String getPracticeSessionId() {
        return this.practiceSessionId;
    }

    public final float getQuality() {
        return this.quality;
    }
}
