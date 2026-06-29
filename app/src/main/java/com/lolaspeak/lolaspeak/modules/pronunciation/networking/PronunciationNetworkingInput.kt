package com.lolaspeak.lolaspeak.modules.pronunciation.networking;

import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: PronunciationNetworkingInput.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/networking/PronunciationNetworkingInput;", "", "getPhrasesByPack", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrasesData;", "packId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhrasesByEpisode", "episodeId", "getAiPronunciationList", "savePhraseProgress", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PronunciationNetworkingInput {
    Object getAiPronunciationList(int i, Continuation<? super PronunciationPhrasesData> continuation);

    Object getPhrasesByEpisode(int i, Continuation<? super PronunciationPhrasesData> continuation);

    Object getPhrasesByPack(int i, Continuation<? super PronunciationPhrasesData> continuation);

    Object savePhraseProgress(PronunciationProgressRequestData pronunciationProgressRequestData, Continuation<? super Unit> continuation);
}
