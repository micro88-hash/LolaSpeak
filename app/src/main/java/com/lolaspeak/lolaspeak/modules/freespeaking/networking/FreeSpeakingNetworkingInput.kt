package com.lolaspeak.lolaspeak.modules.freespeaking.networking;

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: FreeSpeakingNetworkingInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/networking/FreeSpeakingNetworkingInput;", "", "getFreeSpeakingByTopics", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingByTopicsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFreeSpeakingProgram", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingNetworkingInput {
    Object getFreeSpeakingByTopics(Continuation<? super FreeSpeakingByTopicsResponse> continuation);

    Object getFreeSpeakingProgram(Continuation<? super FreeSpeakingProgramResponse> continuation);
}
