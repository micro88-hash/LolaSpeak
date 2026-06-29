package com.lolaspeak.lolaspeak.networking.model.progress;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProgressData.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\"J\t\u00100\u001a\u00020\u0006HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\u0094\u0001\u00103\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0006HÖ\u0001J\t\u00109\u001a\u00020:HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0016\u0010\u0010\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018¨\u0006;"}, d2 = {"Lcom/lolaspeak/lolaspeak/networking/model/progress/ProgressData;", "", "streaks", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "maxStreaksCount", "", "currentStreaksCount", "activityTime", "totalWords", "achievements", "Lcom/lolaspeak/lolaspeak/networking/model/progress/AchievementsData;", "uniqueWordsStatistics", "Lcom/lolaspeak/lolaspeak/networking/model/progress/WordStatisticData;", "numberOfFreezes", "lastAvailableIconNumber", "challengeStreaksProgress", "challengeStreaksDays", "wordFavCount", "<init>", "(Ljava/util/List;IIIILcom/lolaspeak/lolaspeak/networking/model/progress/AchievementsData;Lcom/lolaspeak/lolaspeak/networking/model/progress/WordStatisticData;ILjava/lang/Integer;ILjava/util/List;I)V", "getStreaks", "()Ljava/util/List;", "getMaxStreaksCount", "()I", "getCurrentStreaksCount", "getActivityTime", "getTotalWords", "getAchievements", "()Lcom/lolaspeak/lolaspeak/networking/model/progress/AchievementsData;", "getUniqueWordsStatistics", "()Lcom/lolaspeak/lolaspeak/networking/model/progress/WordStatisticData;", "getNumberOfFreezes", "getLastAvailableIconNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChallengeStreaksProgress", "getChallengeStreaksDays", "getWordFavCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/util/List;IIIILcom/lolaspeak/lolaspeak/networking/model/progress/AchievementsData;Lcom/lolaspeak/lolaspeak/networking/model/progress/WordStatisticData;ILjava/lang/Integer;ILjava/util/List;I)Lcom/lolaspeak/lolaspeak/networking/model/progress/ProgressData;", "equals", "", "other", "hashCode", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ProgressData {
    private final AchievementsData achievements;

    @SerializedName("activity_time")
    private final int activityTime;

    @SerializedName("challenge_streaks_days")
    private final List<Integer> challengeStreaksDays;

    @SerializedName("challenge_streaks_progress")
    private final int challengeStreaksProgress;

    @SerializedName("current_streaks_count")
    private final int currentStreaksCount;

    @SerializedName("last_available_icon_number")
    private final Integer lastAvailableIconNumber;

    @SerializedName("max_streaks_count")
    private final int maxStreaksCount;

    @SerializedName("number_of_freezes")
    private final int numberOfFreezes;
    private final List<StreakData> streaks;

    @SerializedName("total_words")
    private final int totalWords;

    @SerializedName("unique_words_statistics")
    private final WordStatisticData uniqueWordsStatistics;

    @SerializedName("word_fav_count")
    private final int wordFavCount;

    public static /* synthetic */ ProgressData copy$default(ProgressData progressData, List list, int i, int i2, int i3, int i4, AchievementsData achievementsData, WordStatisticData wordStatisticData, int i5, Integer num, int i6, List list2, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            list = progressData.streaks;
        }
        if ((i8 & 2) != 0) {
            i = progressData.maxStreaksCount;
        }
        if ((i8 & 4) != 0) {
            i2 = progressData.currentStreaksCount;
        }
        if ((i8 & 8) != 0) {
            i3 = progressData.activityTime;
        }
        if ((i8 & 16) != 0) {
            i4 = progressData.totalWords;
        }
        if ((i8 & 32) != 0) {
            achievementsData = progressData.achievements;
        }
        if ((i8 & 64) != 0) {
            wordStatisticData = progressData.uniqueWordsStatistics;
        }
        if ((i8 & 128) != 0) {
            i5 = progressData.numberOfFreezes;
        }
        if ((i8 & 256) != 0) {
            num = progressData.lastAvailableIconNumber;
        }
        if ((i8 & 512) != 0) {
            i6 = progressData.challengeStreaksProgress;
        }
        if ((i8 & 1024) != 0) {
            list2 = progressData.challengeStreaksDays;
        }
        if ((i8 & 2048) != 0) {
            i7 = progressData.wordFavCount;
        }
        List list3 = list2;
        int i9 = i7;
        Integer num2 = num;
        int i10 = i6;
        WordStatisticData wordStatisticData2 = wordStatisticData;
        int i11 = i5;
        int i12 = i4;
        AchievementsData achievementsData2 = achievementsData;
        return progressData.copy(list, i, i2, i3, i12, achievementsData2, wordStatisticData2, i11, num2, i10, list3, i9);
    }

    public final List<StreakData> component1() {
        return this.streaks;
    }

    /* renamed from: component10, reason: from getter */
    public final int getChallengeStreaksProgress() {
        return this.challengeStreaksProgress;
    }

    public final List<Integer> component11() {
        return this.challengeStreaksDays;
    }

    /* renamed from: component12, reason: from getter */
    public final int getWordFavCount() {
        return this.wordFavCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxStreaksCount() {
        return this.maxStreaksCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCurrentStreaksCount() {
        return this.currentStreaksCount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getActivityTime() {
        return this.activityTime;
    }

    /* renamed from: component5, reason: from getter */
    public final int getTotalWords() {
        return this.totalWords;
    }

    /* renamed from: component6, reason: from getter */
    public final AchievementsData getAchievements() {
        return this.achievements;
    }

    /* renamed from: component7, reason: from getter */
    public final WordStatisticData getUniqueWordsStatistics() {
        return this.uniqueWordsStatistics;
    }

    /* renamed from: component8, reason: from getter */
    public final int getNumberOfFreezes() {
        return this.numberOfFreezes;
    }

    /* renamed from: component9, reason: from getter */
    public final Integer getLastAvailableIconNumber() {
        return this.lastAvailableIconNumber;
    }

    public final ProgressData copy(List<StreakData> streaks, int maxStreaksCount, int currentStreaksCount, int activityTime, int totalWords, AchievementsData achievements, WordStatisticData uniqueWordsStatistics, int numberOfFreezes, Integer lastAvailableIconNumber, int challengeStreaksProgress, List<Integer> challengeStreaksDays, int wordFavCount) {
        Intrinsics.checkNotNullParameter(streaks, "streaks");
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        Intrinsics.checkNotNullParameter(uniqueWordsStatistics, "uniqueWordsStatistics");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        return new ProgressData(streaks, maxStreaksCount, currentStreaksCount, activityTime, totalWords, achievements, uniqueWordsStatistics, numberOfFreezes, lastAvailableIconNumber, challengeStreaksProgress, challengeStreaksDays, wordFavCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressData)) {
            return false;
        }
        ProgressData progressData = (ProgressData) other;
        return Intrinsics.areEqual(this.streaks, progressData.streaks) && this.maxStreaksCount == progressData.maxStreaksCount && this.currentStreaksCount == progressData.currentStreaksCount && this.activityTime == progressData.activityTime && this.totalWords == progressData.totalWords && Intrinsics.areEqual(this.achievements, progressData.achievements) && Intrinsics.areEqual(this.uniqueWordsStatistics, progressData.uniqueWordsStatistics) && this.numberOfFreezes == progressData.numberOfFreezes && Intrinsics.areEqual(this.lastAvailableIconNumber, progressData.lastAvailableIconNumber) && this.challengeStreaksProgress == progressData.challengeStreaksProgress && Intrinsics.areEqual(this.challengeStreaksDays, progressData.challengeStreaksDays) && this.wordFavCount == progressData.wordFavCount;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.streaks.hashCode() * 31) + Integer.hashCode(this.maxStreaksCount)) * 31) + Integer.hashCode(this.currentStreaksCount)) * 31) + Integer.hashCode(this.activityTime)) * 31) + Integer.hashCode(this.totalWords)) * 31) + this.achievements.hashCode()) * 31) + this.uniqueWordsStatistics.hashCode()) * 31) + Integer.hashCode(this.numberOfFreezes)) * 31;
        Integer num = this.lastAvailableIconNumber;
        return ((((((hashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.challengeStreaksProgress)) * 31) + this.challengeStreaksDays.hashCode()) * 31) + Integer.hashCode(this.wordFavCount);
    }

    public String toString() {
        return "ProgressData(streaks=" + this.streaks + ", maxStreaksCount=" + this.maxStreaksCount + ", currentStreaksCount=" + this.currentStreaksCount + ", activityTime=" + this.activityTime + ", totalWords=" + this.totalWords + ", achievements=" + this.achievements + ", uniqueWordsStatistics=" + this.uniqueWordsStatistics + ", numberOfFreezes=" + this.numberOfFreezes + ", lastAvailableIconNumber=" + this.lastAvailableIconNumber + ", challengeStreaksProgress=" + this.challengeStreaksProgress + ", challengeStreaksDays=" + this.challengeStreaksDays + ", wordFavCount=" + this.wordFavCount + ")";
    }

    public ProgressData(List<StreakData> streaks, int i, int i2, int i3, int i4, AchievementsData achievements, WordStatisticData uniqueWordsStatistics, int i5, Integer num, int i6, List<Integer> challengeStreaksDays, int i7) {
        Intrinsics.checkNotNullParameter(streaks, "streaks");
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        Intrinsics.checkNotNullParameter(uniqueWordsStatistics, "uniqueWordsStatistics");
        Intrinsics.checkNotNullParameter(challengeStreaksDays, "challengeStreaksDays");
        this.streaks = streaks;
        this.maxStreaksCount = i;
        this.currentStreaksCount = i2;
        this.activityTime = i3;
        this.totalWords = i4;
        this.achievements = achievements;
        this.uniqueWordsStatistics = uniqueWordsStatistics;
        this.numberOfFreezes = i5;
        this.lastAvailableIconNumber = num;
        this.challengeStreaksProgress = i6;
        this.challengeStreaksDays = challengeStreaksDays;
        this.wordFavCount = i7;
    }

    public final List<StreakData> getStreaks() {
        return this.streaks;
    }

    public final int getMaxStreaksCount() {
        return this.maxStreaksCount;
    }

    public final int getCurrentStreaksCount() {
        return this.currentStreaksCount;
    }

    public final int getActivityTime() {
        return this.activityTime;
    }

    public final int getTotalWords() {
        return this.totalWords;
    }

    public final AchievementsData getAchievements() {
        return this.achievements;
    }

    public final WordStatisticData getUniqueWordsStatistics() {
        return this.uniqueWordsStatistics;
    }

    public final int getNumberOfFreezes() {
        return this.numberOfFreezes;
    }

    public final Integer getLastAvailableIconNumber() {
        return this.lastAvailableIconNumber;
    }

    public final int getChallengeStreaksProgress() {
        return this.challengeStreaksProgress;
    }

    public final List<Integer> getChallengeStreaksDays() {
        return this.challengeStreaksDays;
    }

    public final int getWordFavCount() {
        return this.wordFavCount;
    }
}
