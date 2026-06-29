package com.lolaspeak.lolaspeak.modules.languagetest.interactor;

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LanguageTestInteractorInput.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u001e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000fH&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/interactor/LanguageTestInteractorInput;", "", "initialize", "", "requestToClose", "onSelectionChanged", "level", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestWordsLevel;", "items", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchListItem;", "requestNextPage", "requestSkipPage", "onGrammarResultReceived", "itemId", "", "result", "", "onLexicalResultReceived", "requestLexicalTestResult", "seconds", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LanguageTestInteractorInput {
    void initialize();

    void onGrammarResultReceived(int itemId, boolean result);

    void onLexicalResultReceived(int itemId, boolean result);

    void onSelectionChanged(VocabularyTestWordsLevel level, List<FirstLaunchListItem> items);

    void requestLexicalTestResult(int seconds);

    void requestNextPage();

    void requestSkipPage();

    void requestToClose();
}
