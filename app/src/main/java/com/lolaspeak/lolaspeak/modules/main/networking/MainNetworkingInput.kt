package com.lolaspeak.lolaspeak.modules.main.networking;

import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: MainNetworkingInput.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0004¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/main/networking/MainNetworkingInput;", "", "healthCheck", "Lcom/lolaspeak/lolaspeak/networking/model/main/HealthCheckResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareUnspeakable", "", "getShowWinbackOffer", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface MainNetworkingInput {
    Object getShowWinbackOffer(Continuation<? super Boolean> continuation);

    Object healthCheck(Continuation<? super HealthCheckResponse> continuation);

    Object prepareUnspeakable(Continuation<? super Unit> continuation);
}
