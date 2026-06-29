package com.lolaspeak.lolaspeak.networking.model.achievements;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementsProgressData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressData;", "", "inProgress", "", "Lcom/lolaspeak/lolaspeak/networking/model/achievements/AchievementsProgressDataItem;", "completed", "currentStreak", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;)V", "getInProgress", "()Ljava/util/List;", "getCompleted", "getCurrentStreak", "()Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AchievementsProgressData {
    private final List<AchievementsProgressDataItem> completed;

    @SerializedName("current_streak")
    private final StreakProgress currentStreak;

    @SerializedName("in_progress")
    private final List<AchievementsProgressDataItem> inProgress;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AchievementsProgressData copy$default(AchievementsProgressData achievementsProgressData, List list, List list2, StreakProgress streakProgress, int i, Object obj) {
        if ((i & 1) != 0) {
            list = achievementsProgressData.inProgress;
        }
        if ((i & 2) != 0) {
            list2 = achievementsProgressData.completed;
        }
        if ((i & 4) != 0) {
            streakProgress = achievementsProgressData.currentStreak;
        }
        return achievementsProgressData.copy(list, list2, streakProgress);
    }

    public final List<AchievementsProgressDataItem> component1() {
        return this.inProgress;
    }

    public final List<AchievementsProgressDataItem> component2() {
        return this.completed;
    }

    /* renamed from: component3, reason: from getter */
    public final StreakProgress getCurrentStreak() {
        return this.currentStreak;
    }

    public final AchievementsProgressData copy(List<AchievementsProgressDataItem> inProgress, List<AchievementsProgressDataItem> completed, StreakProgress currentStreak) {
        Intrinsics.checkNotNullParameter(inProgress, "inProgress");
        Intrinsics.checkNotNullParameter(completed, "completed");
        return new AchievementsProgressData(inProgress, completed, currentStreak);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AchievementsProgressData)) {
            return false;
        }
        AchievementsProgressData achievementsProgressData = (AchievementsProgressData) other;
        return Intrinsics.areEqual(this.inProgress, achievementsProgressData.inProgress) && Intrinsics.areEqual(this.completed, achievementsProgressData.completed) && Intrinsics.areEqual(this.currentStreak, achievementsProgressData.currentStreak);
    }

    public int hashCode() {
        int hashCode = ((this.inProgress.hashCode() * 31) + this.completed.hashCode()) * 31;
        StreakProgress streakProgress = this.currentStreak;
        return hashCode + (streakProgress == null ? 0 : streakProgress.hashCode());
    }

    public String toString() {
        return "AchievementsProgressData(inProgress=" + this.inProgress + ", completed=" + this.completed + ", currentStreak=" + this.currentStreak + ")";
    }

    public AchievementsProgressData(List<AchievementsProgressDataItem> inProgress, List<AchievementsProgressDataItem> completed, StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(inProgress, "inProgress");
        Intrinsics.checkNotNullParameter(completed, "completed");
        this.inProgress = inProgress;
        this.completed = completed;
        this.currentStreak = streakProgress;
    }

    public final List<AchievementsProgressDataItem> getInProgress() {
        return this.inProgress;
    }

    public final List<AchievementsProgressDataItem> getCompleted() {
        return this.completed;
    }

    public final StreakProgress getCurrentStreak() {
        return this.currentStreak;
    }
}
