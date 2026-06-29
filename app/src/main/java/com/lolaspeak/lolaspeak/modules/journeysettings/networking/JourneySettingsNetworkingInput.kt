package com.lolaspeak.lolaspeak.modules.journeysettings.networking;

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypesResponse;
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySaveItemTypesRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: JourneySettingsNetworkingInput.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysettings/networking/JourneySettingsNetworkingInput;", "", "getJourneyItemTypes", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypesResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyItemTypes", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySaveItemTypesRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySaveItemTypesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface JourneySettingsNetworkingInput {
    Object getJourneyItemTypes(Continuation<? super JourneyItemTypesResponse> continuation);

    Object saveJourneyItemTypes(JourneySaveItemTypesRequest journeySaveItemTypesRequest, Continuation<? super OkResponse> continuation);
}
