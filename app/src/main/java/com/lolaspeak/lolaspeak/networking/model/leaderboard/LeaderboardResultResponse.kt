package com.lolaspeak.lolaspeak.networking.model.leaderboard;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardResultResponse.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultResponse;", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultData;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultData;)V", "getData", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultData;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardResultResponse {
    private final LeaderboardResultData data;

    public static /* synthetic */ LeaderboardResultResponse copy$default(LeaderboardResultResponse leaderboardResultResponse, LeaderboardResultData leaderboardResultData, int i, Object obj) {
        if ((i & 1) != 0) {
            leaderboardResultData = leaderboardResultResponse.data;
        }
        return leaderboardResultResponse.copy(leaderboardResultData);
    }

    /* renamed from: component1, reason: from getter */
    public final LeaderboardResultData getData() {
        return this.data;
    }

    public final LeaderboardResultResponse copy(LeaderboardResultData data) {
        return new LeaderboardResultResponse(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LeaderboardResultResponse) && Intrinsics.areEqual(this.data, ((LeaderboardResultResponse) other).data);
    }

    public int hashCode() {
        LeaderboardResultData leaderboardResultData = this.data;
        if (leaderboardResultData == null) {
            return 0;
        }
        return leaderboardResultData.hashCode();
    }

    public String toString() {
        return "LeaderboardResultResponse(data=" + this.data + ")";
    }

    public LeaderboardResultResponse(LeaderboardResultData leaderboardResultData) {
        this.data = leaderboardResultData;
    }

    public final LeaderboardResultData getData() {
        return this.data;
    }
}
