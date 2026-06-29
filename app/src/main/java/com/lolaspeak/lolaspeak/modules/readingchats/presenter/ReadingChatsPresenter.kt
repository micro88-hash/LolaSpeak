package com.lolaspeak.lolaspeak.modules.readingchats.presenter;

import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReadingChatsPresenter.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J&\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J \u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000bH\u0016J\b\u0010%\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/presenter/ReadingChatsPresenter;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/presenter/ReadingChatsPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/activity/ReadingChatsActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentChatPartners", "chatPartners", "", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "presentSelectedPartnerPreviews", "chatPreviews", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPreviewItem;", "animateChatPreviews", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "presentChatPractice", "chatId", "", "chatDifficulty", "", "presentSelectedChatDifficulty", "presentChatDifficultySelector", "presentFeedbackModal", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "presentPaywall", "presentWinbackOffer", "presentStartChatButton", "available", "started", "presentChatDifficultyTooltip", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatsPresenter implements ReadingChatsPresenterInput {
    private final WeakReference<ReadingChatsActivityInput> activity;

    public ReadingChatsPresenter(WeakReference<ReadingChatsActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void close() {
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentLoaderState(boolean visible) {
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentChatPartners(List<ChatPartnerItem> chatPartners) {
        Intrinsics.checkNotNullParameter(chatPartners, "chatPartners");
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayChatPartners(chatPartners);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentSelectedPartnerPreviews(List<ChatPreviewItem> chatPreviews, boolean animateChatPreviews, ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(chatPreviews, "chatPreviews");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displaySelectedPartnerPreviews(chatPreviews, animateChatPreviews, difficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayChatPractice(chatId, chatDifficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentSelectedChatDifficulty(ChatDifficulty chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displaySelectedChatDifficulty(chatDifficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentChatDifficultySelector(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayChatDifficultySelector(difficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentFeedbackModal(FeedbackDialogKind feedbackKind, int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(feedbackKind, "feedbackKind");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayFeedbackModal(feedbackKind, chatId, chatDifficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentPaywall() {
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentWinbackOffer() {
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayWinbackOffer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentStartChatButton(boolean available, boolean started) {
        int i;
        if (!available) {
            i = R.string.screen_journey_unlock;
        } else if (started) {
            i = R.string.common_continue;
        } else {
            i = R.string.screen_chats_action_button_label;
        }
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayStartChatButton(i, available);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.presenter.ReadingChatsPresenterInput
    public void presentChatDifficultyTooltip() {
        ReadingChatsActivityInput readingChatsActivityInput = this.activity.get();
        if (readingChatsActivityInput != null) {
            readingChatsActivityInput.displayChatDifficultyTooltip();
        }
    }
}
