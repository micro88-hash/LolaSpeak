package com.lolaspeak.lolaspeak.modules.feedback.interactor;

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji;
import kotlin.Metadata;

/* compiled from: FeedbackInteractorInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\"\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\f\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/interactor/FeedbackInteractorInput;", "", "close", "", "initialize", "sendFeedback", "selectedReaction", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackEmoji;", "message", "", "closeOnComplete", "", "skipFeedback", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FeedbackInteractorInput {
    void close();

    void initialize();

    void sendFeedback(FeedbackEmoji selectedReaction, String message, boolean closeOnComplete);

    void skipFeedback(FeedbackEmoji selectedReaction, String message);
}
