package com.lolaspeak.lolaspeak.networking.model.leaderboard;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.rrweb.RRWebSpanEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardResponse.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResponse;", "", "end_timestamp", "", "assigned", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardData;", "<init>", "(JZLcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardData;)V", "getEndTimestamp", "()J", "getAssigned", "()Z", "getData", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardData;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardResponse {
    private final boolean assigned;
    private final LeaderboardData data;

    @SerializedName("end_timestamp")
    private final long endTimestamp;

    public static /* synthetic */ LeaderboardResponse copy$default(LeaderboardResponse leaderboardResponse, long j, boolean z, LeaderboardData leaderboardData, int i, Object obj) {
        if ((i & 1) != 0) {
            j = leaderboardResponse.endTimestamp;
        }
        if ((i & 2) != 0) {
            z = leaderboardResponse.assigned;
        }
        if ((i & 4) != 0) {
            leaderboardData = leaderboardResponse.data;
        }
        return leaderboardResponse.copy(j, z, leaderboardData);
    }

    /* renamed from: component1, reason: from getter */
    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAssigned() {
        return this.assigned;
    }

    /* renamed from: component3, reason: from getter */
    public final LeaderboardData getData() {
        return this.data;
    }

    public final LeaderboardResponse copy(long endTimestamp, boolean assigned, LeaderboardData data) {
        return new LeaderboardResponse(endTimestamp, assigned, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardResponse)) {
            return false;
        }
        LeaderboardResponse leaderboardResponse = (LeaderboardResponse) other;
        return this.endTimestamp == leaderboardResponse.endTimestamp && this.assigned == leaderboardResponse.assigned && Intrinsics.areEqual(this.data, leaderboardResponse.data);
    }

    public int hashCode() {
        int hashCode = ((Long.hashCode(this.endTimestamp) * 31) + Boolean.hashCode(this.assigned)) * 31;
        LeaderboardData leaderboardData = this.data;
        return hashCode + (leaderboardData == null ? 0 : leaderboardData.hashCode());
    }

    public String toString() {
        return "LeaderboardResponse(endTimestamp=" + this.endTimestamp + ", assigned=" + this.assigned + ", data=" + this.data + ")";
    }

    public LeaderboardResponse(long j, boolean z, LeaderboardData leaderboardData) {
        this.endTimestamp = j;
        this.assigned = z;
        this.data = leaderboardData;
    }

    public final long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final boolean getAssigned() {
        return this.assigned;
    }

    public final LeaderboardData getData() {
        return this.data;
    }
}
