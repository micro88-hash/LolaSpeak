package com.lolaspeak.lolaspeak.modules.chatpractice.networking;

import com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams;
import com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatPhraseProgressResponse;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingProgressResponse;
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest;
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.common.StringResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: ChatPracticeNetworkingInput.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ \u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J \u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH¦@¢\u0006\u0002\u0010\u001fJ \u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\"¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/networking/ChatPracticeNetworkingInput;", "", "getChatDetails", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatDetails;", "chatId", "", "chatDifficulty", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteChat", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "saveChatPhraseProgress", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/ChatPhraseProgressResponse;", "requestParams", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatProgressRequestParams;", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/RegularChatProgressRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFreeSpeakingChatDetails", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingChatDetails;", "topicId", "isUserGenerated", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFreeSpeakingChat", "saveFreeSpeakingProgress", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingProgressResponse;", "Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingChatProgressRequestParams;", "(Lcom/lolaspeak/lolaspeak/modules/chatpractice/model/FreeSpeakingChatProgressRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeSpeakingTranslate", "Lcom/lolaspeak/lolaspeak/networking/model/common/StringResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingTranslateRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingTranslateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "freeSpeakingHint", "Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/chatpractice/FreeSpeakingHintRequest;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChatPracticeNetworkingInput {
    Object deleteChat(int i, String str, Continuation<? super OkResponse> continuation);

    Object deleteFreeSpeakingChat(int i, boolean z, Continuation<? super OkResponse> continuation);

    Object freeSpeakingHint(FreeSpeakingHintRequest freeSpeakingHintRequest, boolean z, Continuation<? super StringResponse> continuation);

    Object freeSpeakingTranslate(FreeSpeakingTranslateRequest freeSpeakingTranslateRequest, Continuation<? super StringResponse> continuation);

    Object getChatDetails(int i, String str, Continuation<? super ChatDetails> continuation);

    Object getFreeSpeakingChatDetails(int i, boolean z, Continuation<? super FreeSpeakingChatDetails> continuation);

    Object saveChatPhraseProgress(RegularChatProgressRequestParams regularChatProgressRequestParams, Continuation<? super ChatPhraseProgressResponse> continuation);

    Object saveFreeSpeakingProgress(FreeSpeakingChatProgressRequestParams freeSpeakingChatProgressRequestParams, Continuation<? super FreeSpeakingProgressResponse> continuation);
}
