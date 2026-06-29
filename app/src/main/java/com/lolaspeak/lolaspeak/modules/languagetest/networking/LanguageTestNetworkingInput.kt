package com.lolaspeak.lolaspeak.modules.languagetest.networking;

import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: LanguageTestNetworkingInput.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\u0004¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/networking/LanguageTestNetworkingInput;", "", "getVocabularyTestData", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestDataResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveVocabularyTestResult", "", "result", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestResult;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/VocabularyTestResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrammarTestData", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestDataResponse;", "getLexicalTestData", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestDataResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LanguageTestNetworkingInput {
    Object getGrammarTestData(Continuation<? super GrammarTestDataResponse> continuation);

    Object getLexicalTestData(Continuation<? super LexicalTestDataResponse> continuation);

    Object getVocabularyTestData(Continuation<? super VocabularyTestDataResponse> continuation);

    Object saveVocabularyTestResult(VocabularyTestResult vocabularyTestResult, Continuation<? super Unit> continuation);
}
