package com.lolaspeak.lolaspeak.modules.practice.networking;

import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData;
import com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: PracticeNetworkingInput.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/practice/networking/PracticeNetworkingInput;", "", "getData", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;", "episodeId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unitId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPhraseProgress", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEpisodesProgress", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PracticeNetworkingInput {
    Object getData(int i, int i2, Continuation<? super EpisodeData> continuation);

    Object getData(int i, Continuation<? super EpisodeData> continuation);

    Object pushPhraseProgress(PronunciationProgressRequestData pronunciationProgressRequestData, Continuation<? super Unit> continuation);

    Object saveEpisodesProgress(EpisodeProgressRequest episodeProgressRequest, Continuation<? super Unit> continuation);
}
