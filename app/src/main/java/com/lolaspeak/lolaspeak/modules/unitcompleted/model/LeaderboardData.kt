package com.lolaspeak.lolaspeak.modules.unitcompleted.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardLeagueItem;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/model/LeaderboardData;", "", "leaderboardEndTimestamp", "", "leaderboardLeagues", "", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardLeagueItem;", "leaderboardUsers", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "<init>", "(JLjava/util/List;Ljava/util/List;)V", "getLeaderboardEndTimestamp", "()J", "getLeaderboardLeagues", "()Ljava/util/List;", "getLeaderboardUsers", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardData {
    private final long leaderboardEndTimestamp;
    private final List<LeaderboardLeagueItem> leaderboardLeagues;
    private final List<LeaderboardUserItem> leaderboardUsers;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LeaderboardData copy$default(LeaderboardData leaderboardData, long j, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = leaderboardData.leaderboardEndTimestamp;
        }
        if ((i & 2) != 0) {
            list = leaderboardData.leaderboardLeagues;
        }
        if ((i & 4) != 0) {
            list2 = leaderboardData.leaderboardUsers;
        }
        return leaderboardData.copy(j, list, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getLeaderboardEndTimestamp() {
        return this.leaderboardEndTimestamp;
    }

    public final List<LeaderboardLeagueItem> component2() {
        return this.leaderboardLeagues;
    }

    public final List<LeaderboardUserItem> component3() {
        return this.leaderboardUsers;
    }

    public final LeaderboardData copy(long leaderboardEndTimestamp, List<LeaderboardLeagueItem> leaderboardLeagues, List<LeaderboardUserItem> leaderboardUsers) {
        Intrinsics.checkNotNullParameter(leaderboardLeagues, "leaderboardLeagues");
        Intrinsics.checkNotNullParameter(leaderboardUsers, "leaderboardUsers");
        return new LeaderboardData(leaderboardEndTimestamp, leaderboardLeagues, leaderboardUsers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardData)) {
            return false;
        }
        LeaderboardData leaderboardData = (LeaderboardData) other;
        return this.leaderboardEndTimestamp == leaderboardData.leaderboardEndTimestamp && Intrinsics.areEqual(this.leaderboardLeagues, leaderboardData.leaderboardLeagues) && Intrinsics.areEqual(this.leaderboardUsers, leaderboardData.leaderboardUsers);
    }

    public int hashCode() {
        return (((Long.hashCode(this.leaderboardEndTimestamp) * 31) + this.leaderboardLeagues.hashCode()) * 31) + this.leaderboardUsers.hashCode();
    }

    public String toString() {
        return "LeaderboardData(leaderboardEndTimestamp=" + this.leaderboardEndTimestamp + ", leaderboardLeagues=" + this.leaderboardLeagues + ", leaderboardUsers=" + this.leaderboardUsers + ")";
    }

    public LeaderboardData(long j, List<LeaderboardLeagueItem> leaderboardLeagues, List<LeaderboardUserItem> leaderboardUsers) {
        Intrinsics.checkNotNullParameter(leaderboardLeagues, "leaderboardLeagues");
        Intrinsics.checkNotNullParameter(leaderboardUsers, "leaderboardUsers");
        this.leaderboardEndTimestamp = j;
        this.leaderboardLeagues = leaderboardLeagues;
        this.leaderboardUsers = leaderboardUsers;
    }

    public final long getLeaderboardEndTimestamp() {
        return this.leaderboardEndTimestamp;
    }

    public final List<LeaderboardLeagueItem> getLeaderboardLeagues() {
        return this.leaderboardLeagues;
    }

    public final List<LeaderboardUserItem> getLeaderboardUsers() {
        return this.leaderboardUsers;
    }
}
