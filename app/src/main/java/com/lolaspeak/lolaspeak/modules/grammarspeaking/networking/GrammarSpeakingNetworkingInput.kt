package com.lolaspeak.lolaspeak.modules.grammarspeaking.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: GrammarSpeakingNetworkingInput.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\bJ \u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J \u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/networking/GrammarSpeakingNetworkingInput;", "", "getGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingResponse;", "id", "", "programId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "postGrammarSpeakingProgress", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressResponse;", "taskId", "request", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putGrammarSpeakingCompare", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGrammarHistory", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarSpeakingNetworkingInput {
    Object deleteGrammarSpeaking(int i, Continuation<? super OkResponse> continuation);

    Object getGrammarSpeaking(int i, int i2, Continuation<? super GrammarSpeakingResponse> continuation);

    Object getGrammarSpeaking(int i, Continuation<? super GrammarSpeakingResponse> continuation);

    Object postGrammarHistory(GrammarHistoryRequest grammarHistoryRequest, Continuation<? super OkResponse> continuation);

    Object postGrammarSpeakingProgress(int i, GrammarSpeakingProgressRequest grammarSpeakingProgressRequest, Continuation<? super GrammarSpeakingProgressResponse> continuation);

    Object putGrammarSpeakingCompare(int i, GrammarSpeakingCompareRequest grammarSpeakingCompareRequest, Continuation<? super GrammarSpeakingCompareResponse> continuation);
}
