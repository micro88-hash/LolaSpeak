package com.lolaspeak.lolaspeak.modules.leaderboard.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardUserItem.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u000e\u0010\u0012B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0013J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003JY\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000bHÆ\u0001J\u0013\u00101\u001a\u00020\u000b2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001dR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$¨\u00065"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardUserItem;", "", "id", "", "avatar", "", "name", "xp", "zone", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;", TournamentShareDialogURIBuilder.me, "", "position", "isZoneItem", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;ZIZ)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUser;", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardUser;)V", "(ILcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;)V", "getId", "()I", "getAvatar", "()Ljava/lang/String;", "getName", "getXp", "getZone", "()Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;", "getMe", "()Z", "getPosition", "topColorFraction", "", "getTopColorFraction", "()F", "setTopColorFraction", "(F)V", "bottomColorFraction", "getBottomColorFraction", "setBottomColorFraction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardUserItem {
    private final String avatar;
    private float bottomColorFraction;
    private final int id;
    private final boolean isZoneItem;
    private final boolean me;
    private final String name;
    private final int position;
    private float topColorFraction;
    private final int xp;
    private final LeaderboardZone zone;

    public static /* synthetic */ LeaderboardUserItem copy$default(LeaderboardUserItem leaderboardUserItem, int i, String str, String str2, int i2, LeaderboardZone leaderboardZone, boolean z, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = leaderboardUserItem.id;
        }
        if ((i4 & 2) != 0) {
            str = leaderboardUserItem.avatar;
        }
        if ((i4 & 4) != 0) {
            str2 = leaderboardUserItem.name;
        }
        if ((i4 & 8) != 0) {
            i2 = leaderboardUserItem.xp;
        }
        if ((i4 & 16) != 0) {
            leaderboardZone = leaderboardUserItem.zone;
        }
        if ((i4 & 32) != 0) {
            z = leaderboardUserItem.me;
        }
        if ((i4 & 64) != 0) {
            i3 = leaderboardUserItem.position;
        }
        if ((i4 & 128) != 0) {
            z2 = leaderboardUserItem.isZoneItem;
        }
        int i5 = i3;
        boolean z3 = z2;
        LeaderboardZone leaderboardZone2 = leaderboardZone;
        boolean z4 = z;
        return leaderboardUserItem.copy(i, str, str2, i2, leaderboardZone2, z4, i5, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final int getXp() {
        return this.xp;
    }

    /* renamed from: component5, reason: from getter */
    public final LeaderboardZone getZone() {
        return this.zone;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getMe() {
        return this.me;
    }

    /* renamed from: component7, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsZoneItem() {
        return this.isZoneItem;
    }

    public final LeaderboardUserItem copy(int id, String avatar, String name, int xp, LeaderboardZone zone, boolean me, int position, boolean isZoneItem) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new LeaderboardUserItem(id, avatar, name, xp, zone, me, position, isZoneItem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardUserItem)) {
            return false;
        }
        LeaderboardUserItem leaderboardUserItem = (LeaderboardUserItem) other;
        return this.id == leaderboardUserItem.id && Intrinsics.areEqual(this.avatar, leaderboardUserItem.avatar) && Intrinsics.areEqual(this.name, leaderboardUserItem.name) && this.xp == leaderboardUserItem.xp && this.zone == leaderboardUserItem.zone && this.me == leaderboardUserItem.me && this.position == leaderboardUserItem.position && this.isZoneItem == leaderboardUserItem.isZoneItem;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.id) * 31) + this.avatar.hashCode()) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.xp)) * 31) + this.zone.hashCode()) * 31) + Boolean.hashCode(this.me)) * 31) + Integer.hashCode(this.position)) * 31) + Boolean.hashCode(this.isZoneItem);
    }

    public String toString() {
        return "LeaderboardUserItem(id=" + this.id + ", avatar=" + this.avatar + ", name=" + this.name + ", xp=" + this.xp + ", zone=" + this.zone + ", me=" + this.me + ", position=" + this.position + ", isZoneItem=" + this.isZoneItem + ")";
    }

    public LeaderboardUserItem(int i, String avatar, String name, int i2, LeaderboardZone zone, boolean z, int i3, boolean z2) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.id = i;
        this.avatar = avatar;
        this.name = name;
        this.xp = i2;
        this.zone = zone;
        this.me = z;
        this.position = i3;
        this.isZoneItem = z2;
    }

    public final int getId() {
        return this.id;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getName() {
        return this.name;
    }

    public final int getXp() {
        return this.xp;
    }

    public final LeaderboardZone getZone() {
        return this.zone;
    }

    public final boolean getMe() {
        return this.me;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean isZoneItem() {
        return this.isZoneItem;
    }

    public final float getTopColorFraction() {
        return this.topColorFraction;
    }

    public final void setTopColorFraction(float f) {
        this.topColorFraction = f;
    }

    public final float getBottomColorFraction() {
        return this.bottomColorFraction;
    }

    public final void setBottomColorFraction(float f) {
        this.bottomColorFraction = f;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LeaderboardUserItem(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUser r11) {
        /*
            r10 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r2 = r11.getUserId()
            java.lang.String r0 = r11.getAvatar()
            java.lang.String r1 = ""
            if (r0 != 0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r0
        L14:
            java.lang.String r0 = r11.getUsername()
            if (r0 != 0) goto L1c
            r4 = r1
            goto L1d
        L1c:
            r4 = r0
        L1d:
            int r5 = r11.getXp()
            com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone$Companion r0 = com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone.INSTANCE
            java.lang.String r1 = r11.getZone()
            com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone r6 = r0.parse(r1)
            boolean r7 = r11.getMe()
            int r8 = r11.getUserPosition()
            r9 = 0
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardUserItem.<init>(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUser):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LeaderboardUserItem(int i, LeaderboardZone zone) {
        this(i, "", "", 0, zone, false, 0, true);
        Intrinsics.checkNotNullParameter(zone, "zone");
    }
}
