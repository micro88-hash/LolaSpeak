package com.lolaspeak.lolaspeak.modules.leaderboardresult.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import com.mixpanel.android.util.MPConstants;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardResultData.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\f\u0010\u0013J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\tH\u0016J\b\u0010!\u001a\u00020\tH\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003JI\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\tHÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00061"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "Landroid/os/Parcelable;", "newLeague", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultLeague;", "upperLeague", "lowerLeague", "user", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultUser;", "position", "", "zone", "Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultLeague;Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultLeague;Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultLeague;Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultUser;ILcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "model", "Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultData;", "(Lcom/lolaspeak/lolaspeak/networking/model/leaderboard/LeaderboardResultData;)V", "getNewLeague", "()Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultLeague;", "getUpperLeague", "getLowerLeague", "getUser", "()Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultUser;", "getPosition", "()I", "getZone", "()Lcom/lolaspeak/lolaspeak/modules/leaderboard/model/LeaderboardZone;", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class LeaderboardResultData implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LeaderboardResultLeague lowerLeague;
    private final LeaderboardResultLeague newLeague;
    private final int position;
    private final LeaderboardResultLeague upperLeague;
    private final LeaderboardResultUser user;
    private final LeaderboardZone zone;

    public static /* synthetic */ LeaderboardResultData copy$default(LeaderboardResultData leaderboardResultData, LeaderboardResultLeague leaderboardResultLeague, LeaderboardResultLeague leaderboardResultLeague2, LeaderboardResultLeague leaderboardResultLeague3, LeaderboardResultUser leaderboardResultUser, int i, LeaderboardZone leaderboardZone, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            leaderboardResultLeague = leaderboardResultData.newLeague;
        }
        if ((i2 & 2) != 0) {
            leaderboardResultLeague2 = leaderboardResultData.upperLeague;
        }
        if ((i2 & 4) != 0) {
            leaderboardResultLeague3 = leaderboardResultData.lowerLeague;
        }
        if ((i2 & 8) != 0) {
            leaderboardResultUser = leaderboardResultData.user;
        }
        if ((i2 & 16) != 0) {
            i = leaderboardResultData.position;
        }
        if ((i2 & 32) != 0) {
            leaderboardZone = leaderboardResultData.zone;
        }
        int i3 = i;
        LeaderboardZone leaderboardZone2 = leaderboardZone;
        return leaderboardResultData.copy(leaderboardResultLeague, leaderboardResultLeague2, leaderboardResultLeague3, leaderboardResultUser, i3, leaderboardZone2);
    }

    /* renamed from: component1, reason: from getter */
    public final LeaderboardResultLeague getNewLeague() {
        return this.newLeague;
    }

    /* renamed from: component2, reason: from getter */
    public final LeaderboardResultLeague getUpperLeague() {
        return this.upperLeague;
    }

    /* renamed from: component3, reason: from getter */
    public final LeaderboardResultLeague getLowerLeague() {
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
    public final LeaderboardZone getZone() {
        return this.zone;
    }

    public final LeaderboardResultData copy(LeaderboardResultLeague newLeague, LeaderboardResultLeague upperLeague, LeaderboardResultLeague lowerLeague, LeaderboardResultUser user, int position, LeaderboardZone zone) {
        Intrinsics.checkNotNullParameter(newLeague, "newLeague");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(zone, "zone");
        return new LeaderboardResultData(newLeague, upperLeague, lowerLeague, user, position, zone);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeaderboardResultData)) {
            return false;
        }
        LeaderboardResultData leaderboardResultData = (LeaderboardResultData) other;
        return Intrinsics.areEqual(this.newLeague, leaderboardResultData.newLeague) && Intrinsics.areEqual(this.upperLeague, leaderboardResultData.upperLeague) && Intrinsics.areEqual(this.lowerLeague, leaderboardResultData.lowerLeague) && Intrinsics.areEqual(this.user, leaderboardResultData.user) && this.position == leaderboardResultData.position && this.zone == leaderboardResultData.zone;
    }

    public int hashCode() {
        int hashCode = this.newLeague.hashCode() * 31;
        LeaderboardResultLeague leaderboardResultLeague = this.upperLeague;
        int hashCode2 = (hashCode + (leaderboardResultLeague == null ? 0 : leaderboardResultLeague.hashCode())) * 31;
        LeaderboardResultLeague leaderboardResultLeague2 = this.lowerLeague;
        return ((((((hashCode2 + (leaderboardResultLeague2 != null ? leaderboardResultLeague2.hashCode() : 0)) * 31) + this.user.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + this.zone.hashCode();
    }

    public String toString() {
        return "LeaderboardResultData(newLeague=" + this.newLeague + ", upperLeague=" + this.upperLeague + ", lowerLeague=" + this.lowerLeague + ", user=" + this.user + ", position=" + this.position + ", zone=" + this.zone + ")";
    }

    public LeaderboardResultData(LeaderboardResultLeague newLeague, LeaderboardResultLeague leaderboardResultLeague, LeaderboardResultLeague leaderboardResultLeague2, LeaderboardResultUser user, int i, LeaderboardZone zone) {
        Intrinsics.checkNotNullParameter(newLeague, "newLeague");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(zone, "zone");
        this.newLeague = newLeague;
        this.upperLeague = leaderboardResultLeague;
        this.lowerLeague = leaderboardResultLeague2;
        this.user = user;
        this.position = i;
        this.zone = zone;
    }

    public final LeaderboardResultLeague getNewLeague() {
        return this.newLeague;
    }

    public final LeaderboardResultLeague getUpperLeague() {
        return this.upperLeague;
    }

    public final LeaderboardResultLeague getLowerLeague() {
        return this.lowerLeague;
    }

    public final LeaderboardResultUser getUser() {
        return this.user;
    }

    public final int getPosition() {
        return this.position;
    }

    public final LeaderboardZone getZone() {
        return this.zone;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LeaderboardResultData(android.os.Parcel r10) {
        /*
            r9 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.Class<com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague> r0 = com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r10.readParcelable(r0)
            java.lang.String r1 = "Required value was null."
            if (r0 == 0) goto L5e
            r3 = r0
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague r3 = (com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague) r3
            java.lang.Class<com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague> r0 = com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r10.readParcelable(r0)
            r4 = r0
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague r4 = (com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague) r4
            java.lang.Class<com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague> r0 = com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r10.readParcelable(r0)
            r5 = r0
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague r5 = (com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague) r5
            java.lang.Class<com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser> r0 = com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r0 = r10.readParcelable(r0)
            if (r0 == 0) goto L54
            r6 = r0
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser r6 = (com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser) r6
            int r7 = r10.readInt()
            java.lang.String r10 = r10.readString()
            if (r10 != 0) goto L4b
            java.lang.String r10 = ""
        L4b:
            com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone r8 = com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone.valueOf(r10)
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
        L54:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r1.toString()
            r9.<init>(r10)
            throw r9
        L5e:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r1.toString()
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData.<init>(android.os.Parcel):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LeaderboardResultData(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData r9) {
        /*
            r8 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague r2 = new com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague r0 = r9.getNewLeague()
            r2.<init>(r0)
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague r0 = r9.getUpperLeague()
            r1 = 0
            if (r0 == 0) goto L1b
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague r3 = new com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague
            r3.<init>(r0)
            goto L1c
        L1b:
            r3 = r1
        L1c:
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardLeague r0 = r9.getLowerLeague()
            if (r0 == 0) goto L27
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague r1 = new com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague
            r1.<init>(r0)
        L27:
            r4 = r1
            com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser r5 = new com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultUser
            com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultUser r0 = r9.getUser()
            r5.<init>(r0)
            int r6 = r9.getPosition()
            com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone$Companion r0 = com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone.INSTANCE
            java.lang.String r9 = r9.getZone()
            com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone r7 = r0.parse(r9)
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData.<init>(com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultData):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.newLeague, flags);
        parcel.writeParcelable(this.upperLeague, flags);
        parcel.writeParcelable(this.lowerLeague, flags);
        parcel.writeParcelable(this.user, flags);
        parcel.writeInt(this.position);
        parcel.writeString(this.zone.toString());
    }

    /* compiled from: LeaderboardResultData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<LeaderboardResultData> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LeaderboardResultData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LeaderboardResultData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LeaderboardResultData[] newArray(int size) {
            return new LeaderboardResultData[size];
        }
    }
}
