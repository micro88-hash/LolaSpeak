package com.lolaspeak.lolaspeak.modules.profile.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import io.sentry.protocol.Response;
import io.sentry.protocol.User;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardButtonsData.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u000f\u0010\u0014J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003Jc\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nHÆ\u0001J\u0013\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0005HÖ\u0001J\t\u0010/\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001d¨\u00060"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "", "assigned", "", "xp", "", "position", "zone", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;", "username", "", "avatar", "leagueName", "leagueImage", "leagueBackground", "<init>", "(ZIILcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()V", "type", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpResponse;", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardMyXpResponse;)V", "getAssigned", "()Z", "getXp", "()I", "getPosition", "getZone", "()Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;", "getUsername", "()Ljava/lang/String;", "getAvatar", "getLeagueName", "getLeagueImage", "getLeagueBackground", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardButtonsData {
    private final boolean assigned;
    private final String avatar;
    private final String leagueBackground;
    private final String leagueImage;
    private final String leagueName;
    private final int position;
    private final String username;
    private final int xp;
    private final LeaderboardZone zone;

    public static /* synthetic */ LeaderboardButtonsData copy$default(LeaderboardButtonsData leaderboardButtonsData, boolean z, int i, int i2, LeaderboardZone leaderboardZone, String str, String str2, String str3, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = leaderboardButtonsData.assigned;
        }
        if ((i3 & 2) != 0) {
            i = leaderboardButtonsData.xp;
        }
        if ((i3 & 4) != 0) {
            i2 = leaderboardButtonsData.position;
        }
        if ((i3 & 8) != 0) {
            leaderboardZone = leaderboardButtonsData.zone;
        }
        if ((i3 & 16) != 0) {
            str = leaderboardButtonsData.username;
        }
        if ((i3 & 32) != 0) {
            str2 = leaderboardButtonsData.avatar;
        }
        if ((i3 & 64) != 0) {
            str3 = leaderboardButtonsData.leagueName;
        }
        if ((i3 & 128) != 0) {
            str4 = leaderboardButtonsData.leagueImage;
        }
        if ((i3 & 256) != 0) {
            str5 = leaderboardButtonsData.leagueBackground;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        String str10 = str;
        int i4 = i2;
        return leaderboardButtonsData.copy(z, i, i4, leaderboardZone, str10, str8, str9, str6, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getAssigned() {
        return this.assigned;
    }

    /* renamed from: component2, reason: from getter */
    public final int getXp() {
        return this.xp;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* renamed from: component4, reason: from getter */
    public final LeaderboardZone getZone() {
        return this.zone;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLeagueName() {
        return this.leagueName;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLeagueImage() {
        return this.leagueImage;
    }

    /* renamed from: component9, reason: from getter */
    public final String getLeagueBackground() {
        return this.leagueBackground;
    }

    public final LeaderboardButtonsData copy(boolean assigned, int xp, int position, LeaderboardZone zone, String username, String avatar, String leagueName, String leagueImage, String leagueBackground) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        Intrinsics.checkNotNullParameter(leagueImage, "leagueImage");
        Intrinsics.checkNotNullParameter(leagueBackground, "leagueBackground");
        return new LeaderboardButtonsData(assigned, xp, position, zone, username, avatar, leagueName, leagueImage, leagueBackground);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardButtonsData)) {
            return false;
        }
        LeaderboardButtonsData leaderboardButtonsData = (LeaderboardButtonsData) other;
        return this.assigned == leaderboardButtonsData.assigned && this.xp == leaderboardButtonsData.xp && this.position == leaderboardButtonsData.position && this.zone == leaderboardButtonsData.zone && Intrinsics.areEqual(this.username, leaderboardButtonsData.username) && Intrinsics.areEqual(this.avatar, leaderboardButtonsData.avatar) && Intrinsics.areEqual(this.leagueName, leaderboardButtonsData.leagueName) && Intrinsics.areEqual(this.leagueImage, leaderboardButtonsData.leagueImage) && Intrinsics.areEqual(this.leagueBackground, leaderboardButtonsData.leagueBackground);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.assigned) * 31) + Integer.hashCode(this.xp)) * 31) + Integer.hashCode(this.position)) * 31) + this.zone.hashCode()) * 31) + this.username.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.leagueName.hashCode()) * 31) + this.leagueImage.hashCode()) * 31) + this.leagueBackground.hashCode();
    }

    public String toString() {
        return "LeaderboardButtonsData(assigned=" + this.assigned + ", xp=" + this.xp + ", position=" + this.position + ", zone=" + this.zone + ", username=" + this.username + ", avatar=" + this.avatar + ", leagueName=" + this.leagueName + ", leagueImage=" + this.leagueImage + ", leagueBackground=" + this.leagueBackground + ")";
    }

    public LeaderboardButtonsData(boolean z, int i, int i2, LeaderboardZone zone, String username, String avatar, String leagueName, String leagueImage, String leagueBackground) {
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(leagueName, "leagueName");
        Intrinsics.checkNotNullParameter(leagueImage, "leagueImage");
        Intrinsics.checkNotNullParameter(leagueBackground, "leagueBackground");
        this.assigned = z;
        this.xp = i;
        this.position = i2;
        this.zone = zone;
        this.username = username;
        this.avatar = avatar;
        this.leagueName = leagueName;
        this.leagueImage = leagueImage;
        this.leagueBackground = leagueBackground;
    }

    public final boolean getAssigned() {
        return this.assigned;
    }

    public final int getXp() {
        return this.xp;
    }

    public final int getPosition() {
        return this.position;
    }

    public final LeaderboardZone getZone() {
        return this.zone;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getLeagueName() {
        return this.leagueName;
    }

    public final String getLeagueImage() {
        return this.leagueImage;
    }

    public final String getLeagueBackground() {
        return this.leagueBackground;
    }

    public LeaderboardButtonsData() {
        this(false, 0, 0, LeaderboardZone.MIDDLE, "", "", "", "", "");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LeaderboardButtonsData(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse r12) {
        /*
            r11 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r2 = r12.getAssigned()
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r0 = r12.getData()
            r1 = 0
            if (r0 == 0) goto L16
            int r0 = r0.getUserXp()
            r3 = r0
            goto L17
        L16:
            r3 = r1
        L17:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r0 = r12.getData()
            if (r0 == 0) goto L21
            int r1 = r0.getUserPosition()
        L21:
            r4 = r1
            com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone$Companion r0 = com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone.INSTANCE
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r1 = r12.getData()
            java.lang.String r5 = ""
            if (r1 == 0) goto L32
            java.lang.String r1 = r1.getZone()
            if (r1 != 0) goto L33
        L32:
            r1 = r5
        L33:
            com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone r0 = r0.parse(r1)
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r1 = r12.getData()
            if (r1 == 0) goto L46
            java.lang.String r1 = r1.getUsername()
            if (r1 != 0) goto L44
            goto L46
        L44:
            r6 = r1
            goto L47
        L46:
            r6 = r5
        L47:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r1 = r12.getData()
            if (r1 == 0) goto L56
            java.lang.String r1 = r1.getAvatar()
            if (r1 != 0) goto L54
            goto L56
        L54:
            r7 = r1
            goto L57
        L56:
            r7 = r5
        L57:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r1 = r12.getData()
            if (r1 == 0) goto L6c
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague r1 = r1.getLeague()
            if (r1 == 0) goto L6c
            java.lang.String r1 = r1.getName()
            if (r1 != 0) goto L6a
            goto L6c
        L6a:
            r8 = r1
            goto L6d
        L6c:
            r8 = r5
        L6d:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r1 = r12.getData()
            if (r1 == 0) goto L82
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague r1 = r1.getLeague()
            if (r1 == 0) goto L82
            java.lang.String r1 = r1.getImage()
            if (r1 != 0) goto L80
            goto L82
        L80:
            r9 = r1
            goto L83
        L82:
            r9 = r5
        L83:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData r12 = r12.getData()
            if (r12 == 0) goto L98
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague r12 = r12.getLeague()
            if (r12 == 0) goto L98
            java.lang.String r12 = r12.getBackground()
            if (r12 != 0) goto L96
            goto L98
        L96:
            r10 = r12
            goto L99
        L98:
            r10 = r5
        L99:
            r1 = r11
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData.<init>(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse):void");
    }
}
