package com.lolaspeak.lolaspeak.modules.grammartheory.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: GrammarTheoryNetworkingInput.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammartheory/networking/GrammarTheoryNetworkingInput;", "", "getGrammarTheoryById", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarTheoryResponse;", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrammarTheoryByIdAndProgramId", "programId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGrammarTheoryByAiContentId", "postGrammarTheoryProgress", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "postGrammarHistory", "request", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GrammarTheoryNetworkingInput {
    Object getGrammarTheoryByAiContentId(int i, Continuation<? super GrammarTheoryResponse> continuation);

    Object getGrammarTheoryById(int i, Continuation<? super GrammarTheoryResponse> continuation);

    Object getGrammarTheoryByIdAndProgramId(int i, int i2, Continuation<? super GrammarTheoryResponse> continuation);

    Object postGrammarHistory(GrammarHistoryRequest grammarHistoryRequest, Continuation<? super OkResponse> continuation);

    Object postGrammarTheoryProgress(int i, Continuation<? super OkResponse> continuation);
}
