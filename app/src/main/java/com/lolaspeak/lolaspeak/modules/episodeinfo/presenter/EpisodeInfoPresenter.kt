package com.lolaspeak.lolaspeak.modules.episodeinfo.presenter;

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.episodeinfo.activity.EpisodeInfoActivityInput;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EpisodeInfoPresenter.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/episodeinfo/presenter/EpisodeInfoPresenter;", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/presenter/EpisodeInfoPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/episodeinfo/activity/EpisodeInfoActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentButtons", "", "episode", "Lcom/lolaspeak/lolaspeak/networking/model/episodeinfo/EpisodeInfoData;", "presentPractice", "episodeId", "", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "presentTips", "presentOscar", "presentReview", "presentPronunciation", "presentAchievement", "item", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "presentFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "closeActivity", "presentStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EpisodeInfoPresenter implements EpisodeInfoPresenterInput {
    private final WeakReference<EpisodeInfoActivityInput> activity;

    public EpisodeInfoPresenter(WeakReference<EpisodeInfoActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0180, code lost:
    
        if (r4 > 0.0f) goto L95;
     */
    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void presentButtons(com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData r22) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenter.presentButtons(com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentPractice(int episodeId, Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayPractice(episodeId, source);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentTips(int episodeId) {
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayTips(episodeId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentOscar(int episodeId) {
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayOscar(episodeId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentReview(EpisodeInfoData episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayReview(episode);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentPronunciation(int episodeId) {
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayPronunciation(episodeId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentAchievement(AchievementItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayAchievement(item);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId) {
        Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayFeedbackModal(dialogKind, episodeId, courseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void closeActivity() {
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.closeActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.episodeinfo.presenter.EpisodeInfoPresenterInput
    public void presentStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        EpisodeInfoActivityInput episodeInfoActivityInput = this.activity.get();
        if (episodeInfoActivityInput != null) {
            episodeInfoActivityInput.displayStreakDayCompleted(streakProgress);
        }
    }
}
