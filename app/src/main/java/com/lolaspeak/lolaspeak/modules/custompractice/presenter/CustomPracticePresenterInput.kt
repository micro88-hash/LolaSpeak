package com.lolaspeak.lolaspeak.modules.custompractice.presenter;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CustomPracticePresenterInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH&J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0019H&J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0016\u0010%\u001a\u00020\u00032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0006H&J\u0016\u0010(\u001a\u00020\u00032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0006H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u000eH&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u000eH&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00101\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00102\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00104\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00105\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00106\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&¨\u00067À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/presenter/CustomPracticePresenterInput;", "", "close", "", "presentHistoryItems", "historyItems", "", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "presentPaywall", "presentWinbackOffer", "presentChatPractice", "chatId", "", "chatDifficulty", "", "presentGrammarExercise", "aiContentId", "presentGrammarSpeaking", "presentPhrasePack", "packId", "presentWordsPractice", "selectedWords", "presentWordsToLearn", "presentSkeletonVisibility", "show", "", "presentGeneratedAiContentData", "data", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "presentGeneratedAiContentVisibility", "animate", "presentSendButtonVisibility", "presentSearchTypeIcon", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "presentSearchTypeTab", "presentTopPromptItems", "items", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "presentBottomPromptItems", "presentNotFoundVisibility", "presentSearchText", "text", "presentSearchNotFoundText", "searchTerm", "presentShowKeyboard", "presentHideKeyboard", "presentHistoryButtonVisibility", "presentHistoryItemsVisibility", "presentTopPromptsVisibility", "presentBottomPromptsVisibility", "presentSearchTypeVisibility", "presentSearchErrorState", "presentClearButtonVisibility", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CustomPracticePresenterInput {
    void close();

    void presentBottomPromptItems(List<SearchPromptItem> items);

    void presentBottomPromptsVisibility(boolean show);

    void presentChatPractice(int chatId, String chatDifficulty);

    void presentClearButtonVisibility(boolean show);

    void presentGeneratedAiContentData(AiContentDisplayData data, boolean available);

    void presentGeneratedAiContentVisibility(boolean show, boolean animate);

    void presentGrammarExercise(int aiContentId);

    void presentGrammarSpeaking(int aiContentId);

    void presentHideKeyboard();

    void presentHistoryButtonVisibility(boolean show);

    void presentHistoryItems(List<SearchHistoryItem> historyItems);

    void presentHistoryItemsVisibility(boolean show);

    void presentNotFoundVisibility(boolean show);

    void presentPaywall();

    void presentPhrasePack(int packId);

    void presentSearchErrorState(boolean show);

    void presentSearchNotFoundText(String searchTerm);

    void presentSearchText(String text);

    void presentSearchTypeIcon(AiTabLayoutItemType type);

    void presentSearchTypeTab(AiTabLayoutItemType type);

    void presentSearchTypeVisibility(boolean show);

    void presentSendButtonVisibility(boolean show);

    void presentShowKeyboard();

    void presentSkeletonVisibility(boolean show);

    void presentTopPromptItems(List<SearchPromptItem> items);

    void presentTopPromptsVisibility(boolean show);

    void presentWinbackOffer();

    void presentWordsPractice(List<Integer> selectedWords);

    void presentWordsToLearn(int aiContentId);
}
