package com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter;

import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivityInput;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LeaderboardResultPresenter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/presenter/LeaderboardResultPresenter;", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/presenter/LeaderboardResultPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/activity/LeaderboardResultActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentMiddleOrDemotionResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "presentTopThreeResult", "presentPromotionResult", "currentLanguage", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LeaderboardResultPresenter implements LeaderboardResultPresenterInput {
    private final WeakReference<LeaderboardResultActivityInput> activity;

    public LeaderboardResultPresenter(WeakReference<LeaderboardResultActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenterInput
    public void close() {
        LeaderboardResultActivityInput leaderboardResultActivityInput = this.activity.get();
        if (leaderboardResultActivityInput != null) {
            leaderboardResultActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenterInput
    public void presentMiddleOrDemotionResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LeaderboardResultActivityInput leaderboardResultActivityInput = this.activity.get();
        if (leaderboardResultActivityInput != null) {
            leaderboardResultActivityInput.displayMiddleOrDemotionResult(data);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenterInput
    public void presentTopThreeResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LeaderboardResultActivityInput leaderboardResultActivityInput = this.activity.get();
        if (leaderboardResultActivityInput != null) {
            leaderboardResultActivityInput.displayTopThreeResult(data);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.leaderboardresult.presenter.LeaderboardResultPresenterInput
    public void presentPromotionResult(LeaderboardResultData data, String currentLanguage) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        LeaderboardResultActivityInput leaderboardResultActivityInput = this.activity.get();
        if (leaderboardResultActivityInput != null) {
            leaderboardResultActivityInput.displayPromotionResult(data, currentLanguage);
        }
    }
}
