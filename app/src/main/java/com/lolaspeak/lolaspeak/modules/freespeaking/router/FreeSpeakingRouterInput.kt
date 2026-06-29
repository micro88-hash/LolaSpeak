package com.lolaspeak.lolaspeak.modules.freespeaking.router;

import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem;
import kotlin.Metadata;

/* compiled from: FreeSpeakingRouterInput.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/router/FreeSpeakingRouterInput;", "", "close", "", "openCategoryTopicItemsList", "category", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/model/FreeSpeakingCategoryItem;", "openMyTopicItemsList", "openFeedbackModal", "topicId", "", "openChatPractice", "chatId", "chatDifficulty", "", "openPaywall", "openWinbackOffer", "openLockedContentHint", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingRouterInput {
    void close();

    void openCategoryTopicItemsList(FreeSpeakingCategoryItem category);

    void openChatPractice(int chatId, String chatDifficulty);

    void openFeedbackModal(int topicId);

    void openLockedContentHint();

    void openMyTopicItemsList();

    void openPaywall();

    void openWinbackOffer();
}
