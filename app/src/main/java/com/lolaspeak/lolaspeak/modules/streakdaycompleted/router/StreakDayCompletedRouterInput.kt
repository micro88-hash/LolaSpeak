package com.lolaspeak.lolaspeak.modules.streakdaycompleted.router;

import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal;
import kotlin.Metadata;

/* compiled from: StreakDayCompletedRouterInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/router/StreakDayCompletedRouterInput;", "", "close", "", "openShareStreak", "currentStreaksCount", "", "openStreakAward", "reachedGoal", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StreakDayCompletedRouterInput {
    void close();

    void openShareStreak(int currentStreaksCount);

    void openStreakAward(StreaksReachedGoal reachedGoal);
}
