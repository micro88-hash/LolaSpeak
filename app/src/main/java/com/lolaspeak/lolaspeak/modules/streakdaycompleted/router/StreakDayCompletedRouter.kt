package com.lolaspeak.lolaspeak.modules.streakdaycompleted.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity;
import com.lolaspeak.lolaspeak.modules.streakaward.activity.StreakAwardActivity;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakDayCompletedRouter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/router/StreakDayCompletedRouter;", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/router/StreakDayCompletedRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/activity/StreakDayCompletedActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openShareStreak", "currentStreaksCount", "", "openStreakAward", "reachedGoal", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StreakDayCompletedRouter implements StreakDayCompletedRouterInput {
    private final WeakReference<StreakDayCompletedActivity> activity;

    public StreakDayCompletedRouter(WeakReference<StreakDayCompletedActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouterInput
    public void close() {
        StreakDayCompletedActivity streakDayCompletedActivity = this.activity.get();
        if (streakDayCompletedActivity != null) {
            streakDayCompletedActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouterInput
    public void openShareStreak(int currentStreaksCount) {
        StreakDayCompletedActivity streakDayCompletedActivity = this.activity.get();
        if (streakDayCompletedActivity != null) {
            Intent intent = new Intent(streakDayCompletedActivity, (Class<?>) ShareImageActivity.class);
            intent.putExtra(ShareImageActivity.STREAK_COUNT_EXTRA, String.valueOf(currentStreaksCount));
            streakDayCompletedActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouterInput
    public void openStreakAward(StreaksReachedGoal reachedGoal) {
        Intrinsics.checkNotNullParameter(reachedGoal, "reachedGoal");
        StreakDayCompletedActivity streakDayCompletedActivity = this.activity.get();
        if (streakDayCompletedActivity != null) {
            Intent intent = new Intent(streakDayCompletedActivity, (Class<?>) StreakAwardActivity.class);
            intent.putExtra(StreakAwardActivity.REACHED_GOAL_EXTRA, reachedGoal);
            streakDayCompletedActivity.startActivity(intent);
        }
    }
}
