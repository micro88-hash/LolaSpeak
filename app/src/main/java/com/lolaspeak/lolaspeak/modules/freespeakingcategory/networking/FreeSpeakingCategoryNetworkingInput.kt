package com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking;

import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategoryTopicsResponse;
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiChatListResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: FreeSpeakingCategoryNetworkingInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeakingcategory/networking/FreeSpeakingCategoryNetworkingInput;", "", "getFreeSpeakingTopics", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingCategoryTopicsResponse;", "categoryId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGeneratedAiChatList", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiChatListResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FreeSpeakingCategoryNetworkingInput {
    Object getFreeSpeakingTopics(int i, Continuation<? super FreeSpeakingCategoryTopicsResponse> continuation);

    Object getGeneratedAiChatList(Continuation<? super GeneratedAiChatListResponse> continuation);
}
