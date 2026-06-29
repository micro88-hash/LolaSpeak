package com.lolaspeak.lolaspeak.modules.achievement.interactor;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind;
import com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AchievementInteractor.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/achievement/interactor/AchievementInteractor;", "Lcom/lolaspeak/lolaspeak/modules/achievement/interactor/AchievementInteractorInput;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/achievement/presenter/AchievementPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "achievementItem", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNewAchievement", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/achievement/presenter/AchievementPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;Z)V", "initialize", "", "share", "close", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AchievementInteractor implements AchievementInteractorInput {
    private final AchievementItem achievementItem;
    private final boolean isNewAchievement;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final AchievementPresenterInput presenter;

    public AchievementInteractor(AchievementPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, AchievementItem achievementItem, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.achievementItem = achievementItem;
        this.isNewAchievement = z;
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractorInput
    public void initialize() {
        if (this.achievementItem == null) {
            return;
        }
        this.presenter.presentTitle(this.isNewAchievement);
        if (this.achievementItem.getKind() == AchievementKind.LOSCAR_AWARDS) {
            this.presenter.presentLogo(R.drawable.loscar_gold);
            this.presenter.presentCourseLogo(this.achievementItem.getImage());
            this.presenter.presentResult(R.string.screen_episodes_modal_episode_oscar_progress_description_completed);
        } else {
            this.presenter.presentLogo(this.achievementItem.getBigImage());
            this.presenter.presentKind(this.achievementItem.getKind());
            this.presenter.presentLevel(this.achievementItem.getLevel());
            this.presenter.presentResult(this.achievementItem.getKind(), this.achievementItem.getTotalAmount());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractorInput
    public void share() {
        AchievementItem achievementItem = this.achievementItem;
        if (achievementItem == null) {
            return;
        }
        this.presenter.shareAchievement(achievementItem.getShareImage());
        if (this.achievementItem.getKind() == AchievementKind.LOSCAR_AWARDS) {
            this.mixpanelAnalytics.ACHIEVEMENTS_SHARE_LOSCAR(String.valueOf(this.achievementItem.getCourseId()));
        } else {
            this.mixpanelAnalytics.ACHIEVEMENTS_SHARE_ACHIEVEMENT(this.achievementItem.getKind());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractorInput
    public void close() {
        this.presenter.close();
    }
}
