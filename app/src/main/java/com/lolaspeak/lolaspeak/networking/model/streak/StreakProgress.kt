package com.lolaspeak.lolaspeak.networking.model.streak;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mixpanel.android.util.MPConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakProgress.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "Landroid/os/Parcelable;", "lastWeek", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "currentStreaksCount", "", "challengeStreaksProgress", "challengeStreaksDays", "reachedGoal", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "<init>", "(Ljava/util/List;IILjava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getLastWeek", "()Ljava/util/List;", "getCurrentStreaksCount", "()I", "getChallengeStreaksProgress", "getChallengeStreaksDays", "getReachedGoal", "()Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "writeToParcel", "", "flags", "describeContents", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", "CREATOR", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class StreakProgress implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("challenge_streaks_days")
    private final List<Integer> challengeStreaksDays;

    @SerializedName("challenge_streaks_progress")
    private final int challengeStreaksProgress;

    @SerializedName("current_streaks_count")
    private final int currentStreaksCount;

    @SerializedName("last_week")
    private final List<StreakData> lastWeek;

    @SerializedName("reached_goal")
    private final StreaksReachedGoal reachedGoal;

    public static /* synthetic */ StreakProgress copy$default(StreakProgress streakProgress, List list, int i, int i2, List list2, StreaksReachedGoal streaksReachedGoal, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = streakProgress.lastWeek;
        }
        if ((i3 & 2) != 0) {
            i = streakProgress.currentStreaksCount;
        }
        if ((i3 & 4) != 0) {
            i2 = streakProgress.challengeStreaksProgress;
        }
        if ((i3 & 8) != 0) {
            list2 = streakProgress.challengeStreaksDays;
        }
        if ((i3 & 16) != 0) {
            streaksReachedGoal = streakProgress.reachedGoal;
        }
        StreaksReachedGoal streaksReachedGoal2 = streaksReachedGoal;
        int i4 = i2;
        return streakProgress.copy(list, i, i4, list2, streaksReachedGoal2);
    }

    public final List<StreakData> component1() {
        return this.lastWeek;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCurrentStreaksCount() {
        return this.currentStreaksCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getChallengeStreaksProgress() {
        return this.challengeStreaksProgress;
    }

    public final List<Integer> component4() {
        return this.challengeStreaksDays;
    }

    /* renamed from: component5, reason: from getter */
    public final StreaksReachedGoal getReachedGoal() {
        return this.reachedGoal;
    }

    public final StreakProgress copy(List<StreakData> lastWeek, int currentStreaksCount, int challengeStreaksProgress, List<Integer> challengeStreaksDays, StreaksReachedGoal reachedGoal) {
        Intrinsics.checkNotNullParameter(lastWeek, "lastWeek");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        return new StreakProgress(lastWeek, currentStreaksCount, challengeStreaksProgress, challengeStreaksDays, reachedGoal);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StreakProgress)) {
            return false;
        }
        StreakProgress streakProgress = (StreakProgress) other;
        return Intrinsics.areEqual(this.lastWeek, streakProgress.lastWeek) && this.currentStreaksCount == streakProgress.currentStreaksCount && this.challengeStreaksProgress == streakProgress.challengeStreaksProgress && Intrinsics.areEqual(this.challengeStreaksDays, streakProgress.challengeStreaksDays) && Intrinsics.areEqual(this.reachedGoal, streakProgress.reachedGoal);
    }

    public int hashCode() {
        int hashCode = ((((((this.lastWeek.hashCode() * 31) + Integer.hashCode(this.currentStreaksCount)) * 31) + Integer.hashCode(this.challengeStreaksProgress)) * 31) + this.challengeStreaksDays.hashCode()) * 31;
        StreaksReachedGoal streaksReachedGoal = this.reachedGoal;
        return hashCode + (streaksReachedGoal == null ? 0 : streaksReachedGoal.hashCode());
    }

    public String toString() {
        return "StreakProgress(lastWeek=" + this.lastWeek + ", currentStreaksCount=" + this.currentStreaksCount + ", challengeStreaksProgress=" + this.challengeStreaksProgress + ", challengeStreaksDays=" + this.challengeStreaksDays + ", reachedGoal=" + this.reachedGoal + ")";
    }

    public StreakProgress(List<StreakData> lastWeek, int i, int i2, List<Integer> challengeStreaksDays, StreaksReachedGoal streaksReachedGoal) {
        Intrinsics.checkNotNullParameter(lastWeek, "lastWeek");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        this.lastWeek = lastWeek;
        this.currentStreaksCount = i;
        this.challengeStreaksProgress = i2;
        this.challengeStreaksDays = challengeStreaksDays;
        this.reachedGoal = streaksReachedGoal;
    }

    public final List<StreakData> getLastWeek() {
        return this.lastWeek;
    }

    public final int getCurrentStreaksCount() {
        return this.currentStreaksCount;
    }

    public final int getChallengeStreaksProgress() {
        return this.challengeStreaksProgress;
    }

    public final List<Integer> getChallengeStreaksDays() {
        return this.challengeStreaksDays;
    }

    public final StreaksReachedGoal getReachedGoal() {
        return this.reachedGoal;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StreakProgress(android.os.Parcel r8) {
        /*
            r7 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.lolaspeak.lolaspeak.networking.model.streak.StreakData$CREATOR r0 = com.lolaspeak.lolaspeak.networking.model.streak.StreakData.INSTANCE
            android.os.Parcelable$Creator r0 = (android.os.Parcelable.Creator) r0
            java.util.ArrayList r0 = r8.createTypedArrayList(r0)
            if (r0 == 0) goto L12
            java.util.List r0 = (java.util.List) r0
            goto L16
        L12:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L16:
            r2 = r0
            int r3 = r8.readInt()
            int r4 = r8.readInt()
            int[] r0 = r8.createIntArray()
            if (r0 == 0) goto L2b
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r0)
            if (r0 != 0) goto L2f
        L2b:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L2f:
            r5 = r0
            java.lang.Class<com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal> r0 = com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            android.os.Parcelable r8 = r8.readParcelable(r0)
            r6 = r8
            com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal r6 = (com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal) r6
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress.<init>(android.os.Parcel):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeTypedList(this.lastWeek);
        parcel.writeInt(this.currentStreaksCount);
        parcel.writeInt(this.challengeStreaksProgress);
        parcel.writeIntArray(CollectionsKt.toIntArray(this.challengeStreaksDays));
        parcel.writeParcelable(this.reachedGoal, flags);
    }

    /* compiled from: StreakProgress.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<StreakProgress> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreakProgress createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StreakProgress(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public StreakProgress[] newArray(int size) {
            return new StreakProgress[size];
        }
    }
}
