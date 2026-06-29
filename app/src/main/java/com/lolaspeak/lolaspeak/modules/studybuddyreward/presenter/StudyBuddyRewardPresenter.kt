package com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter;

import com.lolaspeak.lolaspeak.modules.studybuddyreward.activity.StudyBuddyRewardActivityInput;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultGroup;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyRewardPresenter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\u0016\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/presenter/StudyBuddyRewardPresenter;", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/presenter/StudyBuddyRewardPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/activity/StudyBuddyRewardActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentTryAgainResult", "presentNextPracticeResult", "presentScore", "score", "", "stopProgressAudio", "presentProgressCompletedAudio", "presentResultGroups", "groups", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultGroup;", "presentPaywall", "presentWinbackOffer", "presentIssueReportModal", "presentFeedbackModal", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyRewardPresenter implements StudyBuddyRewardPresenterInput {
    private final WeakReference<StudyBuddyRewardActivityInput> activity;

    public StudyBuddyRewardPresenter(WeakReference<StudyBuddyRewardActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void close() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentTryAgainResult() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayTryAgainResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentNextPracticeResult() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayNextPracticeResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentScore(int score) {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayScore(score);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void stopProgressAudio() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.stopProgressAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentProgressCompletedAudio() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.playProgressCompletedAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentResultGroups(List<StudyBuddyResultGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayResultGroups(groups);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentPaywall() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentWinbackOffer() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayWinbackOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentIssueReportModal() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayIssueReportModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddyreward.presenter.StudyBuddyRewardPresenterInput
    public void presentFeedbackModal() {
        StudyBuddyRewardActivityInput studyBuddyRewardActivityInput = this.activity.get();
        if (studyBuddyRewardActivityInput != null) {
            studyBuddyRewardActivityInput.displayFeedbackModal();
        }
    }
}
