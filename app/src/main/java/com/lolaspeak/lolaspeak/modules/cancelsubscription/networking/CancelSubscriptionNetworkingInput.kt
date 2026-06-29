package com.lolaspeak.lolaspeak.modules.cancelsubscription.networking;

import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: CancelSubscriptionNetworkingInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/networking/CancelSubscriptionNetworkingInput;", "", "sendSubscriptionCancellationFeedback", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/cancelsubscription/CancelSubscriptionFeedbackData;", "(Lcom/lolaspeak/lolaspeak/networking/model/cancelsubscription/CancelSubscriptionFeedbackData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface CancelSubscriptionNetworkingInput {
    Object sendSubscriptionCancellationFeedback(CancelSubscriptionFeedbackData cancelSubscriptionFeedbackData, Continuation<? super Unit> continuation);
}
