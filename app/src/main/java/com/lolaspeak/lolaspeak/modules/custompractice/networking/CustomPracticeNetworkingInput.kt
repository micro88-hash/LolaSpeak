package com.lolaspeak.lolaspeak.modules.custompractice.networking;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: CustomPracticeNetworkingInput.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fH¦@¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012H¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/networking/CustomPracticeNetworkingInput;", "", "getAiSearchHistory", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiSearchHistoryResponse;", "page", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateAiContent", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateResponse;", "topic", "", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastGeneratedAiContent", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiContentSearchPrompts", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentSearchPromptsResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CustomPracticeNetworkingInput {
    Object generateAiContent(String str, AiTabLayoutItemType aiTabLayoutItemType, Continuation<? super AiContentGenerateResponse> continuation);

    Object getAiContentSearchPrompts(Continuation<? super AiContentSearchPromptsResponse> continuation);

    Object getAiSearchHistory(int i, Continuation<? super AiSearchHistoryResponse> continuation);

    Object getLastGeneratedAiContent(Continuation<? super GeneratedAiContentResponse> continuation);
}
