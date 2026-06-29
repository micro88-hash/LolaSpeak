package com.lolaspeak.lolaspeak.networking.model.leaderboard;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardResultData.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\tHÖ\u0001J\t\u0010#\u001a\u00020\u000bHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultData;", "", "newLeague", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;", "upperLeague", "lowerLeague", "user", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultUser;", "position", "", "zone", "", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultUser;ILjava/lang/String;)V", "getNewLeague", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardLeague;", "getUpperLeague", "getLowerLeague", "getUser", "()Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultUser;", "getPosition", "()I", "getZone", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardResultData {

    @SerializedName("lower_league")
    private final LeaderboardLeague lowerLeague;

    @SerializedName("new_league")
    private final LeaderboardLeague newLeague;
    private final int position;

    @SerializedName("upper_league")
    private final LeaderboardLeague upperLeague;
    private final LeaderboardResultUser user;
    private final String zone;

    public static /* synthetic */ LeaderboardResultData copy$default(LeaderboardResultData leaderboardResultData, LeaderboardLeague leaderboardLeague, LeaderboardLeague leaderboardLeague2, LeaderboardLeague leaderboardLeague3, LeaderboardResultUser leaderboardResultUser, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            leaderboardLeague = leaderboardResultData.newLeague;
        }
        if ((i2 & 2) != 0) {
            leaderboardLeague2 = leaderboardResultData.upperLeague;
        }
        if ((i2 & 4) != 0) {
            leaderboardLeague3 = leaderboardResultData.lowerLeague;
        }
        if ((i2 & 8) != 0) {
            leaderboardResultUser = leaderboardResultData.user;
        }
        if ((i2 & 16) != 0) {
            i = leaderboardResultData.position;
        }
        if ((i2 & 32) != 0) {
            str = leaderboardResultData.zone;
        }
        int i3 = i;
        String str2 = str;
        return leaderboardResultData.copy(leaderboardLeague, leaderboardLeague2, leaderboardLeague3, leaderboardResultUser, i3, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final LeaderboardLeague getNewLeague() {
        return this.newLeague;
    }

    /* renamed from: component2, reason: from getter */
    public final LeaderboardLeague getUpperLeague() {
        return this.upperLeague;
    }

    /* renamed from: component3, reason: from getter */
    public final LeaderboardLeague getLowerLeague() {
        return this.lowerLeague;
    }

    /* renamed from: component4, reason: from getter */
    public final LeaderboardResultUser getUser() {
        return this.user;
    }

    /* renamed from: component5, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component6, reason: from getter */
    public final String getZone() {
        return this.zone;
    }

    public final LeaderboardResultData copy(LeaderboardLeague newLeague, LeaderboardLeague upperLeague, LeaderboardLeague lowerLeague, LeaderboardResultUser user, int position, String zone) {
        Intrinsics.checkNotNullParameter(newLeague, "newLeague");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new LeaderboardResultData(newLeague, upperLeague, lowerLeague, user, position, zone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardResultData)) {
            return false;
        }
        LeaderboardResultData leaderboardResultData = (LeaderboardResultData) other;
        return Intrinsics.areEqual(this.newLeague, leaderboardResultData.newLeague) && Intrinsics.areEqual(this.upperLeague, leaderboardResultData.upperLeague) && Intrinsics.areEqual(this.lowerLeague, leaderboardResultData.lowerLeague) && Intrinsics.areEqual(this.user, leaderboardResultData.user) && this.position == leaderboardResultData.position && Intrinsics.areEqual(this.zone, leaderboardResultData.zone);
    }

    public int hashCode() {
        int hashCode = this.newLeague.hashCode() * 31;
        LeaderboardLeague leaderboardLeague = this.upperLeague;
        int hashCode2 = (hashCode + (leaderboardLeague == null ? 0 : leaderboardLeague.hashCode())) * 31;
        LeaderboardLeague leaderboardLeague2 = this.lowerLeague;
        return ((((((hashCode2 + (leaderboardLeague2 != null ? leaderboardLeague2.hashCode() : 0)) * 31) + this.user.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + this.zone.hashCode();
    }

    public String toString() {
        return "LeaderboardResultData(newLeague=" + this.newLeague + ", upperLeague=" + this.upperLeague + ", lowerLeague=" + this.lowerLeague + ", user=" + this.user + ", position=" + this.position + ", zone=" + this.zone + ")";
    }

    public LeaderboardResultData(LeaderboardLeague newLeague, LeaderboardLeague leaderboardLeague, LeaderboardLeague leaderboardLeague2, LeaderboardResultUser user, int i, String zone) {
        Intrinsics.checkNotNullParameter(newLeague, "newLeague");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.newLeague = newLeague;
        this.upperLeague = leaderboardLeague;
        this.lowerLeague = leaderboardLeague2;
        this.user = user;
        this.position = i;
        this.zone = zone;
    }

    public final LeaderboardLeague getNewLeague() {
        return this.newLeague;
    }

    public final LeaderboardLeague getUpperLeague() {
        return this.upperLeague;
    }

    public final LeaderboardLeague getLowerLeague() {
        return this.lowerLeague;
    }

    public final LeaderboardResultUser getUser() {
        return this.user;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getZone() {
        return this.zone;
    }
}
