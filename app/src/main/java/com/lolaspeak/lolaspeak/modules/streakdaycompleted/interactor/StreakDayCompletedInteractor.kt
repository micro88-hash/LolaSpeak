package com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor;

import com.lolaspeak.lolaspeak.modules.streakdaycompleted.presenter.StreakDayCompletedPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakDayCompletedInteractor.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/interactor/StreakDayCompletedInteractor;", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/interactor/StreakDayCompletedInteractorInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/presenter/StreakDayCompletedPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/streakdaycompleted/presenter/StreakDayCompletedPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;)V", "initialize", "", "requestShareStreak", "requestContinue", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StreakDayCompletedInteractor implements StreakDayCompletedInteractorInput {
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final StreakDayCompletedPresenterInput presenter;
    private final StreakProgress streakProgress;

    public StreakDayCompletedInteractor(StreakDayCompletedPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.streakProgress = streakProgress;
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractorInput
    public void initialize() {
        StreakProgress streakProgress = this.streakProgress;
        if (streakProgress == null) {
            return;
        }
        this.presenter.presentUserStreak(streakProgress.getCurrentStreaksCount(), this.streakProgress.getLastWeek(), this.streakProgress.getChallengeStreaksDays(), this.streakProgress.getChallengeStreaksProgress());
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractorInput
    public void requestShareStreak() {
        StreakProgress streakProgress = this.streakProgress;
        if (streakProgress == null) {
            return;
        }
        this.presenter.presentShareStreak(streakProgress.getCurrentStreaksCount());
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractorInput
    public void requestContinue() {
        StreakProgress streakProgress = this.streakProgress;
        if ((streakProgress != null ? streakProgress.getReachedGoal() : null) != null) {
            this.presenter.presentStreakAward(this.streakProgress.getReachedGoal());
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractorInput
    public void close() {
        this.presenter.close();
    }
}
