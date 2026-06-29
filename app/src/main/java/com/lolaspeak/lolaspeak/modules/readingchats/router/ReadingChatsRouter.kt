package com.lolaspeak.lolaspeak.modules.readingchats.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity;
import com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatsRouter.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/router/ReadingChatsRouter;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/router/ReadingChatsRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/activity/ReadingChatsActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openChatPractice", "chatId", "", "chatDifficulty", "", "openFeedbackModal", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "openPaywall", "openWinbackOffer", "openChatDifficultySelector", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatsRouter implements ReadingChatsRouterInput {
    private final WeakReference<ReadingChatsActivity> activity;

    public ReadingChatsRouter(WeakReference<ReadingChatsActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
    public void close() {
        ReadingChatsActivity readingChatsActivity = this.activity.get();
        if (readingChatsActivity != null) {
            readingChatsActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
    public void openChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ReadingChatsActivity readingChatsActivity = this.activity.get();
        if (readingChatsActivity != null) {
            Intent intent = new Intent(readingChatsActivity, (Class<?>) ChatPracticeActivity.class);
            intent.putExtra("CHAT_ID_EXTRA", chatId);
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty);
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, false);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS);
            readingChatsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
    public void openFeedbackModal(FeedbackDialogKind feedbackKind, int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(feedbackKind, "feedbackKind");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ReadingChatsActivity readingChatsActivity = this.activity.get();
        if (readingChatsActivity != null) {
            FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, feedbackKind, null, null, Integer.valueOf(chatId), null, null, chatDifficulty, null, null, null, null, null, 4022, null).show(readingChatsActivity.getSupportFragmentManager(), FeedbackFragment.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
    public void openPaywall() {
        ReadingChatsActivity readingChatsActivity = this.activity.get();
        if (readingChatsActivity != null) {
            Intent intent = new Intent(readingChatsActivity, (Class<?>) PaywallActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS);
            readingChatsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
    public void openWinbackOffer() {
        ReadingChatsActivity readingChatsActivity = this.activity.get();
        if (readingChatsActivity != null) {
            Intent intent = new Intent(readingChatsActivity, (Class<?>) WinbackOfferActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS);
            intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false);
            readingChatsActivity.startActivity(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput
    public void openChatDifficultySelector(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        ReadingChatsActivity readingChatsActivity = this.activity.get();
        if (readingChatsActivity != null) {
            ChatDifficultySelector.INSTANCE.newInstance(difficulty).show(readingChatsActivity.getSupportFragmentManager(), ChatDifficultySelector.TAG);
        }
    }
}
