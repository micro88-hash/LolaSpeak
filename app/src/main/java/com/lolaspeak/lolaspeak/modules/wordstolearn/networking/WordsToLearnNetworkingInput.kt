package com.lolaspeak.lolaspeak.modules.wordstolearn.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer;
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse;
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: WordsToLearnNetworkingInput.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ$\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\u0013J \u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cH¦@¢\u0006\u0002\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;", "", "getWordsToLearn", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnDataResponse;", "useWordFromWidget", "", "model", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;", "(ZLcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSelectedWords", "", "words", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordSelectionAnswer;", "prepareBatch", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneyWordsToLearn", "itemId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiWordsToLearn", "aiContentId", "saveJourneyWordsState", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDailyWordsWidgetData", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/DailyWordsWidgetDataResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsToLearnNetworkingInput {
    Object getAiWordsToLearn(int i, Continuation<? super WordsToLearnDataResponse> continuation);

    Object getDailyWordsWidgetData(Continuation<? super DailyWordsWidgetDataResponse> continuation);

    Object getJourneyWordsToLearn(int i, Continuation<? super WordsToLearnDataResponse> continuation);

    Object getWordsToLearn(boolean z, NewOldTestVariant newOldTestVariant, Continuation<? super WordsToLearnDataResponse> continuation);

    Object saveJourneyWordsState(int i, JourneyWordsProgressRequest journeyWordsProgressRequest, Continuation<? super OkResponse> continuation);

    Object saveSelectedWords(List<WordSelectionAnswer> list, boolean z, Continuation<? super Unit> continuation);
}
