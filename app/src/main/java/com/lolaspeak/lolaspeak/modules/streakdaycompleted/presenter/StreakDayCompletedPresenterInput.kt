package com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter;

import com.lolaspeak.lolaspeak.networking.model.streak.StreakData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal;
import java.util.List;
import kotlin.Metadata;

/* compiled from: StreakDayCompletedPresenterInput.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J4\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\f\u001a\u00020\u0006H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/presenter/StreakDayCompletedPresenterInput;", "", "close", "", "presentShareStreak", "currentStreaksCount", "", "presentUserStreak", "lastWeek", "", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakData;", "challengeStreaksDays", "challengeStreaksProgress", "presentStreakAward", "reachedGoal", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface StreakDayCompletedPresenterInput {
    void close();

    void presentShareStreak(int currentStreaksCount);

    void presentStreakAward(StreaksReachedGoal reachedGoal);

    void presentUserStreak(int currentStreaksCount, List<StreakData> lastWeek, List<Integer> challengeStreaksDays, int challengeStreaksProgress);
}
