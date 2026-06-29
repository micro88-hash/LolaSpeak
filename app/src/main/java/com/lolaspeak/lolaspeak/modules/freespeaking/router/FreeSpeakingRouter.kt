package com.lolaspeak.lolaspeak.modules.freespeaking.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LockedContentHint;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.activity.FreeSpeakingCategoryActivity;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingRouter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/router/FreeSpeakingRouter;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/router/FreeSpeakingRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/activity/FreeSpeakingActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openCategoryTopicItemsList", "category", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "openMyTopicItemsList", "openFeedbackModal", "topicId", "", "openChatPractice", "chatId", "chatDifficulty", "", "openPaywall", "openWinbackOffer", "openLockedContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingRouter implements FreeSpeakingRouterInput {
    private final WeakReference<FreeSpeakingActivity> activity;

    public FreeSpeakingRouter(WeakReference<FreeSpeakingActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void close() {
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            freeSpeakingActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void openCategoryTopicItemsList(FreeSpeakingCategoryItem category) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intent intent = new Intent(this.activity.get(), (Class<?>) FreeSpeakingCategoryActivity.class);
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_ID_EXTRA, category.getId());
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_NAME_EXTRA, category.getName());
        intent.putExtra(FreeSpeakingCategoryActivity.CATEGORY_IMAGE_EXTRA, category.getImage());
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            freeSpeakingActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void openMyTopicItemsList() {
        Intent intent = new Intent(this.activity.get(), (Class<?>) FreeSpeakingCategoryActivity.class);
        intent.putExtra(FreeSpeakingCategoryActivity.IS_MY_TOPICS_EXTRA, true);
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            freeSpeakingActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void openFeedbackModal(int topicId) {
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_FREE_SPEAKING, null, null, Integer.valueOf(topicId), null, null, null, null, null, null, null, null, 4086, null).show(freeSpeakingActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void openChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            Intent intent = new Intent(freeSpeakingActivity, (Class<?>) ChatPracticeActivity.class);
            intent.putExtra("CHAT_ID_EXTRA", chatId);
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty);
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST);
            freeSpeakingActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void openPaywall() {
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            Intent intent = new Intent(freeSpeakingActivity, (Class<?>) PaywallActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST);
            freeSpeakingActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void openWinbackOffer() {
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            Intent intent = new Intent(freeSpeakingActivity, (Class<?>) WinbackOfferActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.FREE_SPEAKING_LIST);
            intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
            freeSpeakingActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.router.FreeSpeakingRouterInput
    public void openLockedContentHint() {
        FreeSpeakingActivity freeSpeakingActivity = this.activity.get();
        if (freeSpeakingActivity != null) {
            LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(freeSpeakingActivity.getSupportFragmentManager(), LockedContentHint.TAG);
        }
    }
}
