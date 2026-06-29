package com.lolaspeak.lolaspeak.modules.unitcompleted.interactor;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import kotlin.Metadata;

/* compiled from: UnitCompletedInteractorInput.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/unitcompleted/interactor/UnitCompletedInteractorInput;", "", "close", "", "initialize", "shareUnitCompleted", "imageUrl", "", "shareAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "onPageSelected", "position", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface UnitCompletedInteractorInput {
    void close();

    void initialize();

    void onPageSelected(int position);

    void shareAchievement(AchievementItem item);

    void shareUnitCompleted(String imageUrl);
}
