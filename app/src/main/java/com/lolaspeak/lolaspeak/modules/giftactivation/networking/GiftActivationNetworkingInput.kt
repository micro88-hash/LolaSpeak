package com.lolaspeak.lolaspeak.modules.giftactivation.networking;

import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeActivationResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: GiftActivationNetworkingInput.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftactivation/networking/GiftActivationNetworkingInput;", "", "activateGiftCode", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeActivationResponse;", "code", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GiftActivationNetworkingInput {
    Object activateGiftCode(String str, Continuation<? super GiftCodeActivationResponse> continuation);
}
