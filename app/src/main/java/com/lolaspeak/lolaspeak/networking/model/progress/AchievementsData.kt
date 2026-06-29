package com.lolaspeak.lolaspeak.networking.model.progress;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementsData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003Ji\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/progress/AchievementsData;", "", "pronunciationGuru", "", "Lcom/lolaspeak/lolaspeak/networking/model/progress/Achievement;", "lordOfTime", "speakingMaster", "streakPower", "journeyProgress", "loscarAward", "Lcom/lolaspeak/lolaspeak/networking/model/progress/LoscarAwardItem;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPronunciationGuru", "()Ljava/util/List;", "getLordOfTime", "getSpeakingMaster", "getStreakPower", "getJourneyProgress", "getLoscarAward", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AchievementsData {

    @SerializedName("journey_progress")
    private final List<Achievement> journeyProgress;

    @SerializedName("lord_of_time")
    private final List<Achievement> lordOfTime;

    @SerializedName("loscar_award")
    private final List<LoscarAwardItem> loscarAward;

    @SerializedName("pronunciation_guru")
    private final List<Achievement> pronunciationGuru;

    @SerializedName("speaking_master")
    private final List<Achievement> speakingMaster;

    @SerializedName("streak_power")
    private final List<Achievement> streakPower;

    public static /* synthetic */ AchievementsData copy$default(AchievementsData achievementsData, List list, List list2, List list3, List list4, List list5, List list6, int i, Object obj) {
        if ((i & 1) != 0) {
            list = achievementsData.pronunciationGuru;
        }
        if ((i & 2) != 0) {
            list2 = achievementsData.lordOfTime;
        }
        if ((i & 4) != 0) {
            list3 = achievementsData.speakingMaster;
        }
        if ((i & 8) != 0) {
            list4 = achievementsData.streakPower;
        }
        if ((i & 16) != 0) {
            list5 = achievementsData.journeyProgress;
        }
        if ((i & 32) != 0) {
            list6 = achievementsData.loscarAward;
        }
        List list7 = list5;
        List list8 = list6;
        return achievementsData.copy(list, list2, list3, list4, list7, list8);
    }

    public final List<Achievement> component1() {
        return this.pronunciationGuru;
    }

    public final List<Achievement> component2() {
        return this.lordOfTime;
    }

    public final List<Achievement> component3() {
        return this.speakingMaster;
    }

    public final List<Achievement> component4() {
        return this.streakPower;
    }

    public final List<Achievement> component5() {
        return this.journeyProgress;
    }

    public final List<LoscarAwardItem> component6() {
        return this.loscarAward;
    }

    public final AchievementsData copy(List<Achievement> pronunciationGuru, List<Achievement> lordOfTime, List<Achievement> speakingMaster, List<Achievement> streakPower, List<Achievement> journeyProgress, List<LoscarAwardItem> loscarAward) {
        Intrinsics.checkNotNullParameter(pronunciationGuru, "pronunciationGuru");
        Intrinsics.checkNotNullParameter(lordOfTime, "lordOfTime");
        Intrinsics.checkNotNullParameter(speakingMaster, "speakingMaster");
        Intrinsics.checkNotNullParameter(streakPower, "streakPower");
        Intrinsics.checkNotNullParameter(journeyProgress, "journeyProgress");
        Intrinsics.checkNotNullParameter(loscarAward, "loscarAward");
        return new AchievementsData(pronunciationGuru, lordOfTime, speakingMaster, streakPower, journeyProgress, loscarAward);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AchievementsData)) {
            return false;
        }
        AchievementsData achievementsData = (AchievementsData) other;
        return Intrinsics.areEqual(this.pronunciationGuru, achievementsData.pronunciationGuru) && Intrinsics.areEqual(this.lordOfTime, achievementsData.lordOfTime) && Intrinsics.areEqual(this.speakingMaster, achievementsData.speakingMaster) && Intrinsics.areEqual(this.streakPower, achievementsData.streakPower) && Intrinsics.areEqual(this.journeyProgress, achievementsData.journeyProgress) && Intrinsics.areEqual(this.loscarAward, achievementsData.loscarAward);
    }

    public int hashCode() {
        return (((((((((this.pronunciationGuru.hashCode() * 31) + this.lordOfTime.hashCode()) * 31) + this.speakingMaster.hashCode()) * 31) + this.streakPower.hashCode()) * 31) + this.journeyProgress.hashCode()) * 31) + this.loscarAward.hashCode();
    }

    public String toString() {
        return "AchievementsData(pronunciationGuru=" + this.pronunciationGuru + ", lordOfTime=" + this.lordOfTime + ", speakingMaster=" + this.speakingMaster + ", streakPower=" + this.streakPower + ", journeyProgress=" + this.journeyProgress + ", loscarAward=" + this.loscarAward + ")";
    }

    public AchievementsData(List<Achievement> pronunciationGuru, List<Achievement> lordOfTime, List<Achievement> speakingMaster, List<Achievement> streakPower, List<Achievement> journeyProgress, List<LoscarAwardItem> loscarAward) {
        Intrinsics.checkNotNullParameter(pronunciationGuru, "pronunciationGuru");
        Intrinsics.checkNotNullParameter(lordOfTime, "lordOfTime");
        Intrinsics.checkNotNullParameter(speakingMaster, "speakingMaster");
        Intrinsics.checkNotNullParameter(streakPower, "streakPower");
        Intrinsics.checkNotNullParameter(journeyProgress, "journeyProgress");
        Intrinsics.checkNotNullParameter(loscarAward, "loscarAward");
        this.pronunciationGuru = pronunciationGuru;
        this.lordOfTime = lordOfTime;
        this.speakingMaster = speakingMaster;
        this.streakPower = streakPower;
        this.journeyProgress = journeyProgress;
        this.loscarAward = loscarAward;
    }

    public final List<Achievement> getPronunciationGuru() {
        return this.pronunciationGuru;
    }

    public final List<Achievement> getLordOfTime() {
        return this.lordOfTime;
    }

    public final List<Achievement> getSpeakingMaster() {
        return this.speakingMaster;
    }

    public final List<Achievement> getStreakPower() {
        return this.streakPower;
    }

    public final List<Achievement> getJourneyProgress() {
        return this.journeyProgress;
    }

    public final List<LoscarAwardItem> getLoscarAward() {
        return this.loscarAward;
    }
}
