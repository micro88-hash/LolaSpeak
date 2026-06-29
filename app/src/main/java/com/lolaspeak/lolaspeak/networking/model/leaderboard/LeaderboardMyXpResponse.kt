package com.lolaspeak.lolaspeak.networking.model.leaderboard;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardMyXpResponse.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpResponse;", "", "assigned", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;", "<init>", "(ZLcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;)V", "getAssigned", "()Z", "getData", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardMyXpResponse {
    private final boolean assigned;
    private final LeaderboardMyXpData data;

    public static /* synthetic */ LeaderboardMyXpResponse copy$default(LeaderboardMyXpResponse leaderboardMyXpResponse, boolean z, LeaderboardMyXpData leaderboardMyXpData, int i, Object obj) {
        if ((i & 1) != 0) {
            z = leaderboardMyXpResponse.assigned;
        }
        if ((i & 2) != 0) {
            leaderboardMyXpData = leaderboardMyXpResponse.data;
        }
        return leaderboardMyXpResponse.copy(z, leaderboardMyXpData);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAssigned() {
        return this.assigned;
    }

    /* renamed from: component2, reason: from getter */
    public final LeaderboardMyXpData getData() {
        return this.data;
    }

    public final LeaderboardMyXpResponse copy(boolean assigned, LeaderboardMyXpData data) {
        return new LeaderboardMyXpResponse(assigned, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardMyXpResponse)) {
            return false;
        }
        LeaderboardMyXpResponse leaderboardMyXpResponse = (LeaderboardMyXpResponse) other;
        return this.assigned == leaderboardMyXpResponse.assigned && Intrinsics.areEqual(this.data, leaderboardMyXpResponse.data);
    }

    public int hashCode() {
        int hashCode = Boolean.hashCode(this.assigned) * 31;
        LeaderboardMyXpData leaderboardMyXpData = this.data;
        return hashCode + (leaderboardMyXpData == null ? 0 : leaderboardMyXpData.hashCode());
    }

    public String toString() {
        return "LeaderboardMyXpResponse(assigned=" + this.assigned + ", data=" + this.data + ")";
    }

    public LeaderboardMyXpResponse(boolean z, LeaderboardMyXpData leaderboardMyXpData) {
        this.assigned = z;
        this.data = leaderboardMyXpData;
    }

    public final boolean getAssigned() {
        return this.assigned;
    }

    public final LeaderboardMyXpData getData() {
        return this.data;
    }
}
