package com.lolaspeak.lolaspeak.modules.readingchatreward.presenter;

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import kotlin.Metadata;

/* compiled from: ReadingChatRewardPresenterInput.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J=\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H&¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0003H&J\b\u0010\u0017\u001a\u00020\u0003H&J\b\u0010\u0018\u001a\u00020\u0003H&J\b\u0010\u0019\u001a\u00020\u0003H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchatreward/presenter/ReadingChatRewardPresenterInput;", "", "presentTitle", "", "quality", "", "presentQuality", "closeActivity", "presentTryAgain", "stopProgressAudio", "presentProgressCompletedAudio", "presentFiveStarRateModal", "presentFeedbackScreen", "rate", "itemId", "containerId", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "(IILjava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;[Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;)V", "presentGratitudeBanner", "presentContinueButton", "presentRepeatWithGuidedSpeaking", "presentGuidedSpeakingButtons", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ReadingChatRewardPresenterInput {
    void closeActivity();

    void presentContinueButton();

    void presentFeedbackScreen(int rate, int itemId, Integer containerId, FeedbackKind feedbackKind, UserComplaintReason[] reasons);

    void presentFiveStarRateModal();

    void presentGratitudeBanner();

    void presentGuidedSpeakingButtons();

    void presentProgressCompletedAudio();

    void presentQuality(int quality);

    void presentRepeatWithGuidedSpeaking();

    void presentTitle(int quality);

    void presentTryAgain();

    void stopProgressAudio();
}
