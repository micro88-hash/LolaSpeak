package com.lolaspeak.lolaspeak.modules.readingchatreward.presenter;

import android.app.Activity;
import android.content.res.Resources;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.helpers.StringRandomizer;
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivityInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatRewardPresenter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J=\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchatreward/presenter/ReadingChatRewardPresenter;", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/presenter/ReadingChatRewardPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentTitle", "", "quality", "", "presentQuality", "closeActivity", "presentTryAgain", "stopProgressAudio", "presentProgressCompletedAudio", "presentFiveStarRateModal", "presentFeedbackScreen", "rate", "itemId", "containerId", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "(IILjava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;[Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;)V", "presentGratitudeBanner", "presentContinueButton", "presentRepeatWithGuidedSpeaking", "presentGuidedSpeakingButtons", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatRewardPresenter implements ReadingChatRewardPresenterInput {
    private final WeakReference<ReadingChatRewardActivityInput> activity;

    public ReadingChatRewardPresenter(WeakReference<ReadingChatRewardActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentTitle(int quality) {
        int i;
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput == 0) {
            return;
        }
        Resources resources = ((Activity) readingChatRewardActivityInput).getResources();
        if (quality >= 80) {
            i = R.array.episode_info_practice_success;
        } else {
            i = R.array.episode_info_practice_failure;
        }
        String[] stringArray = resources.getStringArray(i);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String random = StringRandomizer.getRandom(stringArray);
        Intrinsics.checkNotNullExpressionValue(random, "getRandom(...)");
        readingChatRewardActivityInput.displayTitle(random);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentQuality(int quality) {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayQuality(quality);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void closeActivity() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.closeActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentTryAgain() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayTryAgain();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void stopProgressAudio() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.stopProgressAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentProgressCompletedAudio() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.playProgressCompletedAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentFiveStarRateModal() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayFiveStarRateModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentFeedbackScreen(int rate, int itemId, Integer containerId, FeedbackKind feedbackKind, UserComplaintReason[] reasons) {
        Intrinsics.checkNotNullParameter(feedbackKind, "feedbackKind");
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayFeedbackScreen(rate, itemId, containerId, feedbackKind, reasons);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentGratitudeBanner() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayGratitudeBanner();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentContinueButton() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayContinueButton();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentRepeatWithGuidedSpeaking() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayRepeatWithGuidedSpeaking();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.presenter.ReadingChatRewardPresenterInput
    public void presentGuidedSpeakingButtons() {
        ReadingChatRewardActivityInput readingChatRewardActivityInput = this.activity.get();
        if (readingChatRewardActivityInput != null) {
            readingChatRewardActivityInput.displayGuidedSpeakingButtons();
        }
    }
}
