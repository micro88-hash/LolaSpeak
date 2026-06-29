package com.lolaspeak.lolaspeak.modules.streakaward.interactor;

import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper;
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType;
import com.lolaspeak.lolaspeak.modules.streakaward.presenter.StreakAwardPresenterInput;
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StreakAwardInteractor.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/streakaward/interactor/StreakAwardInteractor;", "Lcom/lolaspeak/lolaspeak/modules/streakaward/interactor/StreakAwardInteractorInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/streakaward/presenter/StreakAwardPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "streaksReachedGoal", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/streakaward/presenter/StreakAwardPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/networking/model/streak/StreaksReachedGoal;)V", "streaksReachedGoalType", "Lcom/lolaspeak/lolaspeak/modules/streakaward/model/StreaksReachedGoalType;", "initialize", "", "requestContinue", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StreakAwardInteractor implements StreakAwardInteractorInput {
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final StreakAwardPresenterInput presenter;
    private final StreaksReachedGoal streaksReachedGoal;
    private StreaksReachedGoalType streaksReachedGoalType;

    public StreakAwardInteractor(StreakAwardPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, StreaksReachedGoal streaksReachedGoal) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.streaksReachedGoal = streaksReachedGoal;
        this.streaksReachedGoalType = StreaksReachedGoalType.FREEZES;
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractorInput
    public void initialize() {
        if (this.streaksReachedGoal != null) {
            this.streaksReachedGoalType = StreaksReachedGoalType.INSTANCE.parse(this.streaksReachedGoal.getType());
            this.presenter.presentStreakDay(this.streaksReachedGoal.getGoal());
            this.presenter.presentStarImage(!Intrinsics.areEqual(this.streaksReachedGoal.getType(), StreaksReachedGoalType.VIDEOS.toString()));
            this.presenter.presentGiftText(this.streaksReachedGoalType, this.streaksReachedGoal.getCount());
            StreakAwardPresenterInput streakAwardPresenterInput = this.presenter;
            StreaksReachedGoalType streaksReachedGoalType = this.streaksReachedGoalType;
            int count = this.streaksReachedGoal.getCount();
            Integer id = this.streaksReachedGoal.getId();
            streakAwardPresenterInput.presentGiftImage(streaksReachedGoalType, count, id != null ? id.intValue() : -1);
            this.presenter.presentContinueButton(this.streaksReachedGoalType);
            return;
        }
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractorInput
    public void requestContinue() {
        Integer id;
        if (this.streaksReachedGoalType == StreaksReachedGoalType.ICONS) {
            AppIconSelectorHelper appIconSelectorHelper = AppIconSelectorHelper.INSTANCE;
            StreaksReachedGoal streaksReachedGoal = this.streaksReachedGoal;
            if (!appIconSelectorHelper.hasIcon((streaksReachedGoal == null || (id = streaksReachedGoal.getId()) == null) ? -1 : id.intValue())) {
                this.presenter.presentUpdateModal();
                return;
            }
        }
        this.presenter.presentContinueBroadcast(this.streaksReachedGoalType);
        close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractorInput
    public void close() {
        this.presenter.close();
    }
}
