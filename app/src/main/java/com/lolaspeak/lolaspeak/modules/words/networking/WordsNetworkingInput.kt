package com.lolaspeak.lolaspeak.modules.words.networking;

import com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: WordsNetworkingInput.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/networking/WordsNetworkingInput;", "", "getWordsData", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsDataResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWordsUpdateData", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUpdateDataResponse;", "saveDailyWordsCount", "", "wordsCount", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUnspeakableItemFeedback", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsNetworkingInput {
    Object getWordsData(Continuation<? super WordsDataResponse> continuation);

    Object getWordsUpdateData(Continuation<? super WordsUpdateDataResponse> continuation);

    Object saveDailyWordsCount(int i, Continuation<? super Boolean> continuation);

    Object sendUnspeakableItemFeedback(UnspeakableItemFeedbackRequestData unspeakableItemFeedbackRequestData, Continuation<? super Unit> continuation);
}
