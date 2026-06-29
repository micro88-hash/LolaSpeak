package com.lolaspeak.lolaspeak.networking.model.leaderboard;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.gson.annotations.SerializedName;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardUser.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUser;", "", "userId", "", "avatar", "", "username", "xp", "zone", TournamentShareDialogURIBuilder.me, "", "userPosition", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZI)V", "getUserId", "()I", "getAvatar", "()Ljava/lang/String;", "getUsername", "getXp", "getZone", "getMe", "()Z", "getUserPosition", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardUser {
    private final String avatar;
    private final boolean me;

    @SerializedName("user_id")
    private final int userId;

    @SerializedName("user_position")
    private final int userPosition;
    private final String username;
    private final int xp;
    private final String zone;

    public static /* synthetic */ LeaderboardUser copy$default(LeaderboardUser leaderboardUser, int i, String str, String str2, int i2, String str3, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = leaderboardUser.userId;
        }
        if ((i4 & 2) != 0) {
            str = leaderboardUser.avatar;
        }
        if ((i4 & 4) != 0) {
            str2 = leaderboardUser.username;
        }
        if ((i4 & 8) != 0) {
            i2 = leaderboardUser.xp;
        }
        if ((i4 & 16) != 0) {
            str3 = leaderboardUser.zone;
        }
        if ((i4 & 32) != 0) {
            z = leaderboardUser.me;
        }
        if ((i4 & 64) != 0) {
            i3 = leaderboardUser.userPosition;
        }
        boolean z2 = z;
        int i5 = i3;
        String str4 = str3;
        String str5 = str2;
        return leaderboardUser.copy(i, str, str5, i2, str4, z2, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getUserId() {
        return this.userId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component4, reason: from getter */
    public final int getXp() {
        return this.xp;
    }

    /* renamed from: component5, reason: from getter */
    public final String getZone() {
        return this.zone;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getMe() {
        return this.me;
    }

    /* renamed from: component7, reason: from getter */
    public final int getUserPosition() {
        return this.userPosition;
    }

    public final LeaderboardUser copy(int userId, String avatar, String username, int xp, String zone, boolean me, int userPosition) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new LeaderboardUser(userId, avatar, username, xp, zone, me, userPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardUser)) {
            return false;
        }
        LeaderboardUser leaderboardUser = (LeaderboardUser) other;
        return this.userId == leaderboardUser.userId && Intrinsics.areEqual(this.avatar, leaderboardUser.avatar) && Intrinsics.areEqual(this.username, leaderboardUser.username) && this.xp == leaderboardUser.xp && Intrinsics.areEqual(this.zone, leaderboardUser.zone) && this.me == leaderboardUser.me && this.userPosition == leaderboardUser.userPosition;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.userId) * 31;
        String str = this.avatar;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.username;
        return ((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.xp)) * 31) + this.zone.hashCode()) * 31) + Boolean.hashCode(this.me)) * 31) + Integer.hashCode(this.userPosition);
    }

    public String toString() {
        return "LeaderboardUser(userId=" + this.userId + ", avatar=" + this.avatar + ", username=" + this.username + ", xp=" + this.xp + ", zone=" + this.zone + ", me=" + this.me + ", userPosition=" + this.userPosition + ")";
    }

    public LeaderboardUser(int i, String str, String str2, int i2, String zone, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.userId = i;
        this.avatar = str;
        this.username = str2;
        this.xp = i2;
        this.zone = zone;
        this.me = z;
        this.userPosition = i3;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getUsername() {
        return this.username;
    }

    public final int getXp() {
        return this.xp;
    }

    public final String getZone() {
        return this.zone;
    }

    public final boolean getMe() {
        return this.me;
    }

    public final int getUserPosition() {
        return this.userPosition;
    }
}
