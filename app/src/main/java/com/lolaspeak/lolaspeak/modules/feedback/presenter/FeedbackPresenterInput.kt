package com.lolaspeak.lolaspeak.modules.feedback.presenter;

import kotlin.Metadata;

/* compiled from: FeedbackPresenterInput.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/presenter/FeedbackPresenterInput;", "", "close", "", "setSkipOnDismiss", "skipOnDismiss", "", "presentFeedbackEpisodeUI", "presentFeedbackWordsUI", "presentFeedbackStudyBuddyUI", "presentFeedbackGrammarUI", "presentFeedbackCourseUI", "presentFeedbackChatUI", "presentFeedbackNewJourneyUI", "presentReportIssueUI", "presentInAppReview", "presentGratitudeBanner", "presentIncorrectEmailBanner", "presentEmailDialog", "presentEmailUI", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FeedbackPresenterInput {
    void close();

    void presentEmailDialog();

    void presentEmailUI();

    void presentFeedbackChatUI();

    void presentFeedbackCourseUI();

    void presentFeedbackEpisodeUI();

    void presentFeedbackGrammarUI();

    void presentFeedbackNewJourneyUI();

    void presentFeedbackStudyBuddyUI();

    void presentFeedbackWordsUI();

    void presentGratitudeBanner();

    void presentInAppReview();

    void presentIncorrectEmailBanner();

    void presentReportIssueUI();

    void setSkipOnDismiss(boolean skipOnDismiss);
}
