package com.lolaspeak.lolaspeak.networking.model.leaderboard;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardMyXpData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpData;", "", "league", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;", "zone", "", "userXp", "", "userPosition", "avatar", "username", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getLeague", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;", "getZone", "()Ljava/lang/String;", "getUserXp", "()I", "getUserPosition", "getAvatar", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardMyXpData {
    private final String avatar;
    private final LeaderboardLeague league;

    @SerializedName("user_position")
    private final int userPosition;

    @SerializedName("user_xp")
    private final int userXp;
    private final String username;
    private final String zone;

    public static /* synthetic */ LeaderboardMyXpData copy$default(LeaderboardMyXpData leaderboardMyXpData, LeaderboardLeague leaderboardLeague, String str, int i, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            leaderboardLeague = leaderboardMyXpData.league;
        }
        if ((i3 & 2) != 0) {
            str = leaderboardMyXpData.zone;
        }
        if ((i3 & 4) != 0) {
            i = leaderboardMyXpData.userXp;
        }
        if ((i3 & 8) != 0) {
            i2 = leaderboardMyXpData.userPosition;
        }
        if ((i3 & 16) != 0) {
            str2 = leaderboardMyXpData.avatar;
        }
        if ((i3 & 32) != 0) {
            str3 = leaderboardMyXpData.username;
        }
        String str4 = str2;
        String str5 = str3;
        return leaderboardMyXpData.copy(leaderboardLeague, str, i, i2, str4, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final LeaderboardLeague getLeague() {
        return this.league;
    }

    /* renamed from: component2, reason: from getter */
    public final String getZone() {
        return this.zone;
    }

    /* renamed from: component3, reason: from getter */
    public final int getUserXp() {
        return this.userXp;
    }

    /* renamed from: component4, reason: from getter */
    public final int getUserPosition() {
        return this.userPosition;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* renamed from: component6, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    public final LeaderboardMyXpData copy(LeaderboardLeague league, String zone, int userXp, int userPosition, String avatar, String username) {
        Intrinsics.checkNotNullParameter(league, "league");
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new LeaderboardMyXpData(league, zone, userXp, userPosition, avatar, username);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardMyXpData)) {
            return false;
        }
        LeaderboardMyXpData leaderboardMyXpData = (LeaderboardMyXpData) other;
        return Intrinsics.areEqual(this.league, leaderboardMyXpData.league) && Intrinsics.areEqual(this.zone, leaderboardMyXpData.zone) && this.userXp == leaderboardMyXpData.userXp && this.userPosition == leaderboardMyXpData.userPosition && Intrinsics.areEqual(this.avatar, leaderboardMyXpData.avatar) && Intrinsics.areEqual(this.username, leaderboardMyXpData.username);
    }

    public int hashCode() {
        int hashCode = ((((((this.league.hashCode() * 31) + this.zone.hashCode()) * 31) + Integer.hashCode(this.userXp)) * 31) + Integer.hashCode(this.userPosition)) * 31;
        String str = this.avatar;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.username;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LeaderboardMyXpData(league=" + this.league + ", zone=" + this.zone + ", userXp=" + this.userXp + ", userPosition=" + this.userPosition + ", avatar=" + this.avatar + ", username=" + this.username + ")";
    }

    public LeaderboardMyXpData(LeaderboardLeague league, String zone, int i, int i2, String str, String str2) {
        Intrinsics.checkNotNullParameter(league, "league");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.league = league;
        this.zone = zone;
        this.userXp = i;
        this.userPosition = i2;
        this.avatar = str;
        this.username = str2;
    }

    public final LeaderboardLeague getLeague() {
        return this.league;
    }

    public final String getZone() {
        return this.zone;
    }

    public final int getUserXp() {
        return this.userXp;
    }

    public final int getUserPosition() {
        return this.userPosition;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getUsername() {
        return this.username;
    }
}
