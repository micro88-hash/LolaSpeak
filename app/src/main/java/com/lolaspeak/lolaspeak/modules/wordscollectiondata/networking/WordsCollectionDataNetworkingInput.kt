package com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking;

import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest;
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: WordsCollectionDataNetworkingInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/networking/WordsCollectionDataNetworkingInput;", "", "createWordsUserPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWordsUserPack", "packId", "", "(ILcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WordsCollectionDataNetworkingInput {
    Object createWordsUserPack(WordsUserPackDataRequest wordsUserPackDataRequest, Continuation<? super WordsUserPackDataResponse> continuation);

    Object updateWordsUserPack(int i, WordsUserPackDataRequest wordsUserPackDataRequest, Continuation<? super WordsUserPackDataResponse> continuation);
}
