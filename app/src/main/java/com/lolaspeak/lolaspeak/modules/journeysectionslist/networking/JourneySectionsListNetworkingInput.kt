package com.lolaspeak.lolaspeak.modules.journeysectionslist.networking;

import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: JourneySectionsListNetworkingInput.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journeysectionslist/networking/JourneySectionsListNetworkingInput;", "", "getJourneySections", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneySectionsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface JourneySectionsListNetworkingInput {
    Object getJourneySections(Continuation<? super JourneySectionsResponse> continuation);
}
