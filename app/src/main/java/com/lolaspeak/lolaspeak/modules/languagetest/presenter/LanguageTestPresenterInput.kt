package com.lolaspeak.lolaspeak.modules.languagetest.presenter;

import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem;
import java.util.List;
import kotlin.Metadata;

/* compiled from: LanguageTestPresenterInput.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH&J\b\u0010\u0011\u001a\u00020\u0003H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H&J\b\u0010\u0014\u001a\u00020\u0003H&J\b\u0010\u0015\u001a\u00020\u0003H&J\u0016\u0010\u0016\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\tH&J\b\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001a\u001a\u00020\u0003H&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H&J\u0016\u0010\"\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\tH&J\b\u0010%\u001a\u00020\u0003H&J\b\u0010&\u001a\u00020\u0003H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\b\u0010(\u001a\u00020\u0003H&J \u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020\rH&¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/presenter/LanguageTestPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentVocabularyPages", "vocabularyPages", "", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "presentVocabularyPage", "index", "", "presentVocabularyTestResult", "vocabSizeToday", "vocabSizeNext", "presentVocabularyTestResultHidden", "presentStartPracticeAfterResult", "startPracticeAfter", "presentTestCompletedActivityResult", "presentPrepareScreen", "presentGrammarPages", "grammarPages", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItem;", "presentGrammarTestInvitation", "presentGrammarTest", "presentGrammarTestHidden", "presentGrammarTestResultHidden", "presentGrammarPage", "presentGrammarTestResult", "levelToday", "", "levelNext", "presentLexicalPages", "lexicalPages", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "presentLexicalTestInvitation", "presentLexicalTest", "presentLexicalPage", "presentStopLexicalTestTimer", "presentLexicalTestResult", "quality", "percentage", "seconds", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LanguageTestPresenterInput {
    void close();

    void presentGrammarPage(int index);

    void presentGrammarPages(List<GrammarTestItem> grammarPages);

    void presentGrammarTest();

    void presentGrammarTestHidden();

    void presentGrammarTestInvitation();

    void presentGrammarTestResult(String levelToday, String levelNext);

    void presentGrammarTestResultHidden();

    void presentLexicalPage(int index);

    void presentLexicalPages(List<LexicalTestItem> lexicalPages);

    void presentLexicalTest();

    void presentLexicalTestInvitation();

    void presentLexicalTestResult(int quality, String percentage, int seconds);

    void presentLoaderState(boolean visible);

    void presentPrepareScreen();

    void presentStartPracticeAfterResult(boolean startPracticeAfter);

    void presentStopLexicalTestTimer();

    void presentTestCompletedActivityResult();

    void presentVocabularyPage(int index);

    void presentVocabularyPages(List<VocabularyTestPage> vocabularyPages);

    void presentVocabularyTestResult(int vocabSizeToday, int vocabSizeNext);

    void presentVocabularyTestResultHidden();
}
