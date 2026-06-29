package com.lolaspeak.lolaspeak.services.analytics.internal_v2.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TipsOpenProperties.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J>\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/TipsOpenProperties;", "", "ids", "", "", "episodeId", "practiceSessionId", "", "fromJourney", "", "<init>", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Z)V", "getIds", "()Ljava/util/List;", "getEpisodeId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPracticeSessionId", "()Ljava/lang/String;", "getFromJourney", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/TipsOpenProperties;", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class TipsOpenProperties {

    @SerializedName("episode_id")
    private final Integer episodeId;

    @SerializedName("from_journey")
    private final boolean fromJourney;
    private final List<Integer> ids;

    @SerializedName("practice_session_id")
    private final String practiceSessionId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TipsOpenProperties copy$default(TipsOpenProperties tipsOpenProperties, List list, Integer num, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tipsOpenProperties.ids;
        }
        if ((i & 2) != 0) {
            num = tipsOpenProperties.episodeId;
        }
        if ((i & 4) != 0) {
            str = tipsOpenProperties.practiceSessionId;
        }
        if ((i & 8) != 0) {
            z = tipsOpenProperties.fromJourney;
        }
        return tipsOpenProperties.copy(list, num, str, z);
    }

    public final List<Integer> component1() {
        return this.ids;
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

    public final TipsOpenProperties copy(List<Integer> ids, Integer episodeId, String practiceSessionId, boolean fromJourney) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        return new TipsOpenProperties(ids, episodeId, practiceSessionId, fromJourney);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TipsOpenProperties)) {
            return false;
        }
        TipsOpenProperties tipsOpenProperties = (TipsOpenProperties) other;
        return Intrinsics.areEqual(this.ids, tipsOpenProperties.ids) && Intrinsics.areEqual(this.episodeId, tipsOpenProperties.episodeId) && Intrinsics.areEqual(this.practiceSessionId, tipsOpenProperties.practiceSessionId) && this.fromJourney == tipsOpenProperties.fromJourney;
    }

    public int hashCode() {
        int hashCode = this.ids.hashCode() * 31;
        Integer num = this.episodeId;
        return ((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.practiceSessionId.hashCode()) * 31) + Boolean.hashCode(this.fromJourney);
    }

    public String toString() {
        return "TipsOpenProperties(ids=" + this.ids + ", episodeId=" + this.episodeId + ", practiceSessionId=" + this.practiceSessionId + ", fromJourney=" + this.fromJourney + ")";
    }

    public TipsOpenProperties(List<Integer> ids, Integer num, String practiceSessionId, boolean z) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(practiceSessionId, "practiceSessionId");
        this.ids = ids;
        this.episodeId = num;
        this.practiceSessionId = practiceSessionId;
        this.fromJourney = z;
    }

    public final List<Integer> getIds() {
        return this.ids;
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
