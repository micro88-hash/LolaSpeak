package com.lolaspeak.lolaspeak.networking.model.leaderboard;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardData;", "", "leagues", "", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;", "users", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUser;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getLeagues", "()Ljava/util/List;", "getUsers", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardData {
    private final List<LeaderboardLeague> leagues;
    private final List<LeaderboardUser> users;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LeaderboardData copy$default(LeaderboardData leaderboardData, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = leaderboardData.leagues;
        }
        if ((i & 2) != 0) {
            list2 = leaderboardData.users;
        }
        return leaderboardData.copy(list, list2);
    }

    public final List<LeaderboardLeague> component1() {
        return this.leagues;
    }

    public final List<LeaderboardUser> component2() {
        return this.users;
    }

    public final LeaderboardData copy(List<LeaderboardLeague> leagues, List<LeaderboardUser> users) {
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(users, "users");
        return new LeaderboardData(leagues, users);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardData)) {
            return false;
        }
        LeaderboardData leaderboardData = (LeaderboardData) other;
        return Intrinsics.areEqual(this.leagues, leaderboardData.leagues) && Intrinsics.areEqual(this.users, leaderboardData.users);
    }

    public int hashCode() {
        return (this.leagues.hashCode() * 31) + this.users.hashCode();
    }

    public String toString() {
        return "LeaderboardData(leagues=" + this.leagues + ", users=" + this.users + ")";
    }

    public LeaderboardData(List<LeaderboardLeague> leagues, List<LeaderboardUser> users) {
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(users, "users");
        this.leagues = leagues;
        this.users = users;
    }

    public final List<LeaderboardLeague> getLeagues() {
        return this.leagues;
    }

    public final List<LeaderboardUser> getUsers() {
        return this.users;
    }
}
