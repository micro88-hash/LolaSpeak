package com.lolaspeak.lolaspeak.modules.languagetest.presenter;

import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguageTestPresenter.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\u0016\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u000eH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\bH\u0016J\b\u0010!\u001a\u00020\bH\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016J\u0016\u0010'\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u000eH\u0016J\b\u0010*\u001a\u00020\bH\u0016J\b\u0010+\u001a\u00020\bH\u0016J\u0010\u0010,\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010-\u001a\u00020\bH\u0016J \u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020%2\u0006\u00101\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/presenter/LanguageTestPresenter;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/presenter/LanguageTestPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/activity/LanguageTestActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentVocabularyPages", "vocabularyPages", "", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "presentVocabularyPage", "index", "", "presentVocabularyTestResult", "vocabSizeToday", "vocabSizeNext", "presentVocabularyTestResultHidden", "presentStartPracticeAfterResult", "startPracticeAfter", "presentTestCompletedActivityResult", "presentPrepareScreen", "presentGrammarPages", "grammarPages", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItem;", "presentGrammarTestInvitation", "presentGrammarTest", "presentGrammarTestHidden", "presentGrammarTestResultHidden", "presentGrammarPage", "presentGrammarTestResult", "levelToday", "", "levelNext", "presentLexicalPages", "lexicalPages", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "presentLexicalTestInvitation", "presentLexicalTest", "presentLexicalPage", "presentStopLexicalTestTimer", "presentLexicalTestResult", "quality", "percentage", "seconds", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageTestPresenter implements LanguageTestPresenterInput {
    private final WeakReference<LanguageTestActivityInput> activity;

    public LanguageTestPresenter(WeakReference<LanguageTestActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void close() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentLoaderState(boolean visible) {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentVocabularyPages(List<VocabularyTestPage> vocabularyPages) {
        Intrinsics.checkNotNullParameter(vocabularyPages, "vocabularyPages");
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayVocabularyPages(vocabularyPages);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentVocabularyPage(int index) {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayVocabularyPage(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentVocabularyTestResult(int vocabSizeToday, int vocabSizeNext) {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayVocabularyTestResult(vocabSizeToday, vocabSizeNext);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentVocabularyTestResultHidden() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayVocabularyTestResultHidden();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentStartPracticeAfterResult(boolean startPracticeAfter) {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayStartPracticeAfterResult(startPracticeAfter);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentTestCompletedActivityResult() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayTestCompletedActivityResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentPrepareScreen() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayPrepareScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentGrammarPages(List<GrammarTestItem> grammarPages) {
        Intrinsics.checkNotNullParameter(grammarPages, "grammarPages");
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayGrammarPages(grammarPages);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentGrammarTestInvitation() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayGrammarTestInvitation();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentGrammarTest() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayGrammarTest();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentGrammarTestHidden() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayGrammarTestHidden();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentGrammarTestResultHidden() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayGrammarTestResultHidden();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentGrammarPage(int index) {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayGrammarPage(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentGrammarTestResult(String levelToday, String levelNext) {
        Intrinsics.checkNotNullParameter(levelToday, "levelToday");
        Intrinsics.checkNotNullParameter(levelNext, "levelNext");
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayGrammarTestResult(levelToday, levelNext);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentLexicalPages(List<LexicalTestItem> lexicalPages) {
        Intrinsics.checkNotNullParameter(lexicalPages, "lexicalPages");
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayLexicalPages(lexicalPages);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentLexicalTestInvitation() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayLexicalTestInvitation();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentLexicalTest() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayLexicalTest();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentLexicalPage(int index) {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayLexicalPage(index);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentStopLexicalTestTimer() {
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayStopLexicalTestTimer();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenterInput
    public void presentLexicalTestResult(int quality, String percentage, int seconds) {
        Intrinsics.checkNotNullParameter(percentage, "percentage");
        LanguageTestActivityInput languageTestActivityInput = this.activity.get();
        if (languageTestActivityInput != null) {
            languageTestActivityInput.displayLexicalTestResult(quality, percentage, seconds);
        }
    }
}
