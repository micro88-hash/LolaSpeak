package com.lolaspeak.lolaspeak.modules.readingchats.activity;

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: ReadingChatsActivityInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J&\u0010\u000b\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0010H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J \u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0006H&J\b\u0010 \u001a\u00020\u0003H&¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/activity/ReadingChatsActivityInput;", "", "close", "", "displayLoaderState", "visible", "", "displayChatPartners", "chatPartners", "", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "displaySelectedPartnerPreviews", "chatPreviews", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPreviewItem;", "animateChatPreviews", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "displayChatPractice", "chatId", "", "chatDifficulty", "", "displaySelectedChatDifficulty", "displayChatDifficultySelector", "displayFeedbackModal", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "displayPaywall", "displayWinbackOffer", "displayStartChatButton", "buttonTextKey", "available", "displayChatDifficultyTooltip", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ReadingChatsActivityInput {
    void close();

    void displayChatDifficultySelector(ChatDifficulty difficulty);

    void displayChatDifficultyTooltip();

    void displayChatPartners(List<ChatPartnerItem> chatPartners);

    void displayChatPractice(int chatId, String chatDifficulty);

    void displayFeedbackModal(FeedbackDialogKind feedbackKind, int chatId, String chatDifficulty);

    void displayLoaderState(boolean visible);

    void displayPaywall();

    void displaySelectedChatDifficulty(ChatDifficulty chatDifficulty);

    void displaySelectedPartnerPreviews(List<ChatPreviewItem> chatPreviews, boolean animateChatPreviews, ChatDifficulty difficulty);

    void displayStartChatButton(int buttonTextKey, boolean available);

    void displayWinbackOffer();
}
