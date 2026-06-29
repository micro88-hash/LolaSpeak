package com.lolaspeak.lolaspeak.modules.readingchats.router;

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import kotlin.Metadata;

/* compiled from: ReadingChatsRouterInput.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/router/ReadingChatsRouterInput;", "", "close", "", "openChatPractice", "chatId", "", "chatDifficulty", "", "openFeedbackModal", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "openPaywall", "openWinbackOffer", "openChatDifficultySelector", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ReadingChatsRouterInput {
    void close();

    void openChatDifficultySelector(ChatDifficulty difficulty);

    void openChatPractice(int chatId, String chatDifficulty);

    void openFeedbackModal(FeedbackDialogKind feedbackKind, int chatId, String chatDifficulty);

    void openPaywall();

    void openWinbackOffer();
}
