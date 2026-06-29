package com.lolaspeak.lolaspeak.modules.freespeakingcategory.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingCategoryRouter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/router/FreeSpeakingCategoryRouter;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/router/FreeSpeakingCategoryRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/activity/FreeSpeakingCategoryActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openTopic", "topicId", "", "difficulty", "", "isUserGenerated", "", "openFeedbackModal", "openPaywall", "openWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingCategoryRouter implements FreeSpeakingCategoryRouterInput {
    private final WeakReference<FreeSpeakingCategoryActivity> activity;

    public FreeSpeakingCategoryRouter(WeakReference<FreeSpeakingCategoryActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput
    public void close() {
        FreeSpeakingCategoryActivity freeSpeakingCategoryActivity = this.activity.get();
        if (freeSpeakingCategoryActivity != null) {
            freeSpeakingCategoryActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput
    public void openTopic(int topicId, String difficulty, boolean isUserGenerated) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        Intent intent = new Intent(this.activity.get(), (Class<?>) ChatPracticeActivity.class);
        intent.putExtra("CHAT_ID_EXTRA", topicId);
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, difficulty);
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true);
        intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, isUserGenerated);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHAT_TOPIC);
        FreeSpeakingCategoryActivity freeSpeakingCategoryActivity = this.activity.get();
        if (freeSpeakingCategoryActivity != null) {
            freeSpeakingCategoryActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput
    public void openFeedbackModal(int topicId) {
        FreeSpeakingCategoryActivity freeSpeakingCategoryActivity = this.activity.get();
        if (freeSpeakingCategoryActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_FREE_SPEAKING, null, null, Integer.valueOf(topicId), null, null, null, null, null, null, null, null, 4086, null).show(freeSpeakingCategoryActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput
    public void openPaywall() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) PaywallActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST);
        FreeSpeakingCategoryActivity freeSpeakingCategoryActivity = this.activity.get();
        if (freeSpeakingCategoryActivity != null) {
            freeSpeakingCategoryActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeakingcategory.router.FreeSpeakingCategoryRouterInput
    public void openWinbackOffer() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) WinbackOfferActivity.class);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST);
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
        FreeSpeakingCategoryActivity freeSpeakingCategoryActivity = this.activity.get();
        if (freeSpeakingCategoryActivity != null) {
            freeSpeakingCategoryActivity.startActivity(intent);
        }
    }
}
