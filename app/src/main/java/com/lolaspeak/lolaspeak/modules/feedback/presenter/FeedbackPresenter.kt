package com.lolaspeak.lolaspeak.modules.feedback.presenter;

import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragmentInput;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackPresenter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/presenter/FeedbackPresenter;", "Lcom/lolaspeak/lolaspeak/modules/feedback/presenter/FeedbackPresenterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragmentInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "setSkipOnDismiss", "skipOnDismiss", "", "presentFeedbackEpisodeUI", "presentFeedbackWordsUI", "presentFeedbackStudyBuddyUI", "presentFeedbackGrammarUI", "presentFeedbackCourseUI", "presentFeedbackChatUI", "presentFeedbackNewJourneyUI", "presentReportIssueUI", "presentInAppReview", "presentGratitudeBanner", "presentIncorrectEmailBanner", "presentEmailDialog", "presentEmailUI", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackPresenter implements FeedbackPresenterInput {
    private final WeakReference<FeedbackFragmentInput> fragment;

    public FeedbackPresenter(WeakReference<FeedbackFragmentInput> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void close() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void setSkipOnDismiss(boolean skipOnDismiss) {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.setSkipOnDismiss(skipOnDismiss);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentFeedbackEpisodeUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayFeedbackEpisodeUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentFeedbackWordsUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayFeedbackWordsUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentFeedbackStudyBuddyUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayFeedbackStudyBuddyUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentFeedbackGrammarUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayFeedbackGrammarUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentFeedbackCourseUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayFeedbackCourseUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentFeedbackChatUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayFeedbackChatUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentFeedbackNewJourneyUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayFeedbackNewJourneyUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentReportIssueUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayReportIssueUI();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentInAppReview() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayInAppReview();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentGratitudeBanner() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayGratitudeBanner();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentIncorrectEmailBanner() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayIncorrectEmailBanner();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentEmailDialog() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayEmailDialog();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.presenter.FeedbackPresenterInput
    public void presentEmailUI() {
        FeedbackFragmentInput feedbackFragmentInput = this.fragment.get();
        if (feedbackFragmentInput != null) {
            feedbackFragmentInput.displayEmailUI();
        }
    }
}
