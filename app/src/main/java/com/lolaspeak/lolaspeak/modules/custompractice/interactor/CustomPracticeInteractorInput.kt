package com.lolaspeak.lolaspeak.modules.custompractice.interactor;

import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CustomPracticeInteractorInput.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0016\u0010\f\u001a\u00020\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0007H&J\b\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u001bH&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&J\b\u0010\u001f\u001a\u00020\u0003H&¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/interactor/CustomPracticeInteractorInput;", "", "initialize", "", "close", "checkNewPageNeeded", "lastVisibleItemPosition", "", "requestCurrentPageUpdate", "requestSearchHistoryItem", "item", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "requestSelectedWordsPractice", "wordsToLearnList", "", "requestGrammarNextPractice", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "updateAfterPaywall", "searchTextChanged", "text", "", "requestSearchQuerySubmit", "selectedTabChanged", "position", "requestLastGeneratedAiContent", "onPromptItemClicked", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "requestClearText", "onKeyboardShown", "onHistoryScrolledUp", "onHistoryButtonClicked", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CustomPracticeInteractorInput {
    void checkNewPageNeeded(int lastVisibleItemPosition);

    void close();

    void initialize();

    void onHistoryButtonClicked();

    void onHistoryScrolledUp();

    void onKeyboardShown();

    void onPromptItemClicked(SearchPromptItem item);

    void requestClearText();

    void requestCurrentPageUpdate();

    void requestGrammarNextPractice(GrammarNextPractice nextPractice);

    void requestLastGeneratedAiContent();

    void requestSearchHistoryItem(SearchHistoryItem item);

    void requestSearchQuerySubmit(String text);

    void requestSelectedWordsPractice(List<Integer> wordsToLearnList);

    void searchTextChanged(String text);

    void selectedTabChanged(int position);

    void updateAfterPaywall();
}
