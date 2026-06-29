package com.lolaspeak.lolaspeak.modules.readingchatreward.interactor;

import com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: ReadingChatRewardInteractor.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\b\u0010\u001c\u001a\u00020\u0011H\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\u001fX\u0096\u0005¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchatreward/interactor/ReadingChatRewardInteractor;", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/interactor/ReadingChatRewardInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/presenter/ReadingChatRewardPresenterInput;", "mixpanelAnalytics", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;", "quality", "", "chatId", "challengeId", "showGuidedSpeakingButtons", "", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/readingchatreward/presenter/ReadingChatRewardPresenterInput;Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/MixpanelAnalyticsInput;IILjava/lang/Integer;Z)V", "Ljava/lang/Integer;", "notifyProgressAnimationEnd", "", "x", "", "y", "notifyPronunciationProgressAnimationEnd", "requestInitialData", "processFiveStarRateResult", "feedbackResult", "requestGratitudeBanner", "requestContinueButton", "requestToRepeatWithGuidedSpeaking", "requestToCloseActivity", "requestToRepeat", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatRewardInteractor implements ReadingChatRewardInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private final Integer challengeId;
    private final int chatId;
    private final MixpanelAnalyticsInput mixpanelAnalytics;
    private final ReadingChatRewardPresenterInput presenter;
    private final int quality;
    private final boolean showGuidedSpeakingButtons;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public ReadingChatRewardInteractor(ReadingChatRewardPresenterInput presenter, MixpanelAnalyticsInput mixpanelAnalytics, int i, int i2, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(mixpanelAnalytics, "mixpanelAnalytics");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.mixpanelAnalytics = mixpanelAnalytics;
        this.quality = i;
        this.chatId = i2;
        this.challengeId = num;
        this.showGuidedSpeakingButtons = z;
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void notifyProgressAnimationEnd(double x, double y) {
        this.presenter.stopProgressAudio();
        this.presenter.presentTitle(this.quality);
        this.presenter.presentProgressCompletedAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void notifyPronunciationProgressAnimationEnd(double x, double y) {
        this.presenter.stopProgressAudio();
        this.presenter.presentProgressCompletedAudio();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void requestInitialData() {
        this.presenter.presentQuality(this.quality);
        if (this.showGuidedSpeakingButtons) {
            this.presenter.presentGuidedSpeakingButtons();
        } else {
            requestContinueButton();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void processFiveStarRateResult(int feedbackResult) {
        UserComplaintReason[] userComplaintReasonArr;
        FeedbackKind feedbackKind = FeedbackKind.CHAT;
        if (feedbackResult < 5) {
            userComplaintReasonArr = new UserComplaintReason[]{UserComplaintReason.LESSON_IS_TOO_LONG, UserComplaintReason.LACK_OF_CLARITY, UserComplaintReason.TOO_DIFFICULT, UserComplaintReason.TOO_EASY, UserComplaintReason.SPEECH_RECOGNITION_ISSUES, UserComplaintReason.TECHNICAL_ISSUES};
        } else {
            userComplaintReasonArr = new UserComplaintReason[0];
        }
        this.presenter.presentFeedbackScreen(feedbackResult, this.chatId, this.challengeId, feedbackKind, userComplaintReasonArr);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void requestGratitudeBanner() {
        this.presenter.presentGratitudeBanner();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void requestContinueButton() {
        this.presenter.presentContinueButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void requestToRepeatWithGuidedSpeaking() {
        this.presenter.presentRepeatWithGuidedSpeaking();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void requestToCloseActivity() {
        this.presenter.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
    public void requestToRepeat() {
        this.presenter.presentTryAgain();
    }
}
