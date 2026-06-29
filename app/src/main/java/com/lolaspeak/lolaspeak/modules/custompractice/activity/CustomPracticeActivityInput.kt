package com.lolaspeak.lolaspeak.modules.custompractice.activity;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CustomPracticeActivityInput.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH&J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\fH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0018\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0019H&J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019H&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0016\u0010%\u001a\u00020\u00032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0006H&J\u0016\u0010(\u001a\u00020\u00032\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0006H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u000eH&J\u0010\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u000eH&J\b\u0010.\u001a\u00020\u0003H&J\b\u0010/\u001a\u00020\u0003H&J\u0010\u00100\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00101\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00102\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00103\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00104\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00105\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u00106\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&¨\u00067À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/activity/CustomPracticeActivityInput;", "", "close", "", "displayHistoryItems", "historyItems", "", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "displayPaywall", "displayWinbackOffer", "displayChatPractice", "chatId", "", "chatDifficulty", "", "displayGrammarExercise", "aiContentId", "displayGrammarSpeaking", "displayPhrasePack", "packId", "displayWordsPractice", "selectedWords", "displayWordsToLearn", "displaySkeletonVisibility", "show", "", "displayGeneratedAiContentData", "data", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "displayGeneratedAiContentVisibility", "animate", "displaySendButtonVisibility", "displaySearchTypeIcon", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "displaySearchTypeTab", "displayTopPromptItems", "items", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "displayBottomPromptItems", "displayNotFoundVisibility", "displaySearchText", "text", "displaySearchNotFoundText", "searchTerm", "displayShowKeyboard", "displayHideKeyboard", "displayHistoryButtonVisibility", "displayHistoryItemsVisibility", "displayTopPromptsVisibility", "displayBottomPromptsVisibility", "displaySearchTypeVisibility", "displaySearchErrorState", "displayClearButtonVisibility", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CustomPracticeActivityInput {
    void close();

    void displayBottomPromptItems(List<SearchPromptItem> items);

    void displayBottomPromptsVisibility(boolean show);

    void displayChatPractice(int chatId, String chatDifficulty);

    void displayClearButtonVisibility(boolean show);

    void displayGeneratedAiContentData(AiContentDisplayData data, boolean available);

    void displayGeneratedAiContentVisibility(boolean show, boolean animate);

    void displayGrammarExercise(int aiContentId);

    void displayGrammarSpeaking(int aiContentId);

    void displayHideKeyboard();

    void displayHistoryButtonVisibility(boolean show);

    void displayHistoryItems(List<SearchHistoryItem> historyItems);

    void displayHistoryItemsVisibility(boolean show);

    void displayNotFoundVisibility(boolean show);

    void displayPaywall();

    void displayPhrasePack(int packId);

    void displaySearchErrorState(boolean show);

    void displaySearchNotFoundText(String searchTerm);

    void displaySearchText(String text);

    void displaySearchTypeIcon(AiTabLayoutItemType type);

    void displaySearchTypeTab(AiTabLayoutItemType type);

    void displaySearchTypeVisibility(boolean show);

    void displaySendButtonVisibility(boolean show);

    void displayShowKeyboard();

    void displaySkeletonVisibility(boolean show);

    void displayTopPromptItems(List<SearchPromptItem> items);

    void displayTopPromptsVisibility(boolean show);

    void displayWinbackOffer();

    void displayWordsPractice(List<Integer> selectedWords);

    void displayWordsToLearn(int aiContentId);
}
