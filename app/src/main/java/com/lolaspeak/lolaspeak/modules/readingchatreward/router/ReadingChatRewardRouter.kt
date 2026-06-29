package com.lolaspeak.lolaspeak.modules.readingchatreward.router;

import android.content.Intent;
import androidx.activity.result.ActivityResultLauncher;
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity;
import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatRewardRouter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016JK\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchatreward/router/ReadingChatRewardRouter;", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/router/ReadingChatRewardRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/readingchatreward/activity/ReadingChatRewardActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "closeAndTryAgain", "closeRepeatWithGuidedSpeaking", "openFeedbackScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "rate", "", "itemId", "containerId", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;", "(Landroidx/activity/result/ActivityResultLauncher;IILjava/lang/Integer;Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/FeedbackKind;[Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReason;)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatRewardRouter implements ReadingChatRewardRouterInput {
    private final WeakReference<ReadingChatRewardActivity> activity;

    public ReadingChatRewardRouter(WeakReference<ReadingChatRewardActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouterInput
    public void close() {
        ReadingChatRewardActivity readingChatRewardActivity = this.activity.get();
        if (readingChatRewardActivity != null) {
            readingChatRewardActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouterInput
    public void closeAndTryAgain() {
        Intent intent = new Intent();
        intent.putExtra("TRY_AGAIN_EXTRA", true);
        ReadingChatRewardActivity readingChatRewardActivity = this.activity.get();
        if (readingChatRewardActivity != null) {
            readingChatRewardActivity.setResult(-1, intent);
        }
        ReadingChatRewardActivity readingChatRewardActivity2 = this.activity.get();
        if (readingChatRewardActivity2 != null) {
            readingChatRewardActivity2.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouterInput
    public void closeRepeatWithGuidedSpeaking() {
        Intent intent = new Intent();
        intent.putExtra(ReadingChatRewardActivity.TRY_GUIDED_EXTRA, true);
        ReadingChatRewardActivity readingChatRewardActivity = this.activity.get();
        if (readingChatRewardActivity != null) {
            readingChatRewardActivity.setResult(-1, intent);
        }
        ReadingChatRewardActivity readingChatRewardActivity2 = this.activity.get();
        if (readingChatRewardActivity2 != null) {
            readingChatRewardActivity2.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouterInput
    public void openFeedbackScreen(ActivityResultLauncher<Intent> launcher, int rate, int itemId, Integer containerId, FeedbackKind feedbackKind, UserComplaintReason[] reasons) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(feedbackKind, "feedbackKind");
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        ReadingChatRewardActivity readingChatRewardActivity = this.activity.get();
        if (readingChatRewardActivity != null) {
            Intent intent = new Intent(readingChatRewardActivity, (Class<?>) UniversalFeedbackActivity.class);
            intent.putExtra(UniversalFeedbackActivity.RATE_EXTRA, rate);
            intent.putExtra(UniversalFeedbackActivity.ITEM_ID_EXTRA, itemId);
            intent.putExtra(UniversalFeedbackActivity.FEEDBACK_SOURCE_EXTRA, feedbackKind);
            intent.putExtra(UniversalFeedbackActivity.REASONS_EXTRA, (Serializable) reasons);
            if (containerId != null) {
                intent.putExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA, containerId.intValue());
            }
            launcher.launch(intent);
        }
    }
}
