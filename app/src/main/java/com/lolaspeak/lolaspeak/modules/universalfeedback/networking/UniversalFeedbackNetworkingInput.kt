package com.lolaspeak.lolaspeak.modules.universalfeedback.networking;

import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: UniversalFeedbackNetworkingInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/networking/UniversalFeedbackNetworkingInput;", "", "sendFeedback", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UniversalFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UniversalFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface UniversalFeedbackNetworkingInput {
    Object sendFeedback(UniversalFeedbackRequestData universalFeedbackRequestData, Continuation<? super Unit> continuation);
}
