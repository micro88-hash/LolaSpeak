package com.lolaspeak.lolaspeak.modules.giftpurchase.networking;

import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: GiftPurchaseNetworkingInput.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/networking/GiftPurchaseNetworkingInput;", "", "generateGiftCode", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationResponse;", "purchaseId", "", "params", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GiftPurchaseNetworkingInput {
    Object generateGiftCode(String str, GiftCodeGenerationParams giftCodeGenerationParams, Continuation<? super GiftCodeGenerationResponse> continuation);
}
