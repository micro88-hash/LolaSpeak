package com.lolaspeak.lolaspeak.modules.wordspractice.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse;
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: WordsPracticeNetworkingInput.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ \u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0017H¦@¢\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u001cH¦@¢\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0004\u001a\u00020\u001fH¦@¢\u0006\u0002\u0010 ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/networking/WordsPracticeNetworkingInput;", "", "getWordsPracticeData", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeDataResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneyWordsPracticeData", "journeyItemId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiGrammarExercise", "grammarTopicId", "generateAiGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiGenerateGrammarSpeakingResponse;", "getGrammarTopicPracticeData", "programId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWordsPracticeResult", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeResultRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeResultRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGrammarTopicProgress", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyWordsState", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "itemId", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGrammarHistory", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsPracticeNetworkingInput {
    Object generateAiGrammarSpeaking(int i, Continuation<? super AiGenerateGrammarSpeakingResponse> continuation);

    Object getAiGrammarExercise(int i, Continuation<? super WordsPracticeDataResponse> continuation);

    Object getGrammarTopicPracticeData(int i, int i2, Continuation<? super WordsPracticeDataResponse> continuation);

    Object getJourneyWordsPracticeData(int i, Continuation<? super WordsPracticeDataResponse> continuation);

    Object getWordsPracticeData(WordsPracticeRequest wordsPracticeRequest, Continuation<? super WordsPracticeDataResponse> continuation);

    Object postGrammarHistory(GrammarHistoryRequest grammarHistoryRequest, Continuation<? super OkResponse> continuation);

    Object postGrammarTopicProgress(GrammarTopicResultRequest grammarTopicResultRequest, Continuation<? super Unit> continuation);

    Object saveJourneyWordsState(int i, JourneyWordsProgressRequest journeyWordsProgressRequest, Continuation<? super OkResponse> continuation);

    Object saveWordsPracticeResult(WordsPracticeResultRequest wordsPracticeResultRequest, Continuation<? super Unit> continuation);
}
