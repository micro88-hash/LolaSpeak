package com.lolaspeak.lolaspeak.modules.halloffame.presenter;

import android.os.Parcelable;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: HallOfFamePresenterInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tH&J\u0016\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u0013\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u0015\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0016\u0010\u0017\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0006H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/halloffame/presenter/HallOfFamePresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentLoscarAwards", "loscarAwardsItems", "", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentCourse", "courseId", "", "presentAchievementsList", "achievements", "Landroid/os/Parcelable;", "presentLordOfTime", "lordOfTimeItems", "presentPronunciationGuru", "pronunciationGuruItems", "presentSpeakingMaster", "speakingMasterItems", "presentStreakPower", "streakPowerItems", "presentAchievement", "item", "isNew", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface HallOfFamePresenterInput {
    void close();

    void presentAchievement(AchievementItem item, boolean isNew);

    void presentAchievementsList(List<? extends Parcelable> achievements);

    void presentCourse(int courseId);

    void presentLoaderState(boolean visible);

    void presentLordOfTime(List<AchievementItem> lordOfTimeItems);

    void presentLoscarAwards(List<AchievementItem> loscarAwardsItems);

    void presentPronunciationGuru(List<AchievementItem> pronunciationGuruItems);

    void presentSpeakingMaster(List<AchievementItem> speakingMasterItems);

    void presentStreakPower(List<AchievementItem> streakPowerItems);
}
