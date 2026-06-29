package com.lolaspeak.lolaspeak.modules.halloffame.activity;

import android.os.Parcelable;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: HallOfFameActivityInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u0010\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u0012\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u0016\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\tH&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0006H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/halloffame/activity/HallOfFameActivityInput;", "", "close", "", "displayLoaderState", "visible", "", "displayLoscarAwards", "loscarAwardsItems", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayCourse", "courseId", "", "displayLordOfTime", "lordOfTimeItems", "displayPronunciationGuru", "pronunciationGuruItems", "displaySpeakingMaster", "speakingMasterItems", "displayStreakPower", "streakPowerItems", "displayAchievementsList", "achievements", "Landroid/os/Parcelable;", "displayAchievement", "item", "isNew", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface HallOfFameActivityInput {
    void close();

    void displayAchievement(AchievementItem item, boolean isNew);

    void displayAchievementsList(List<? extends Parcelable> achievements);

    void displayCourse(int courseId);

    void displayLoaderState(boolean visible);

    void displayLordOfTime(List<AchievementItem> lordOfTimeItems);

    void displayLoscarAwards(List<AchievementItem> loscarAwardsItems);

    void displayPronunciationGuru(List<AchievementItem> pronunciationGuruItems);

    void displaySpeakingMaster(List<AchievementItem> speakingMasterItems);

    void displayStreakPower(List<AchievementItem> streakPowerItems);
}
