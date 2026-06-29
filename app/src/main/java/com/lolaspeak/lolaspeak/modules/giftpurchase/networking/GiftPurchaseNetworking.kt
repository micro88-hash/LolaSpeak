package com.lolaspeak.lolaspeak.modules.giftpurchase.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchaseNetworking.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/networking/GiftPurchaseNetworking;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/networking/GiftPurchaseNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "generateGiftCode", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationResponse;", "purchaseId", "", "params", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftCodeGenerationParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseNetworking implements GiftPurchaseNetworkingInput {
    private final NetworkApiService apiService;

    public GiftPurchaseNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object generateGiftCode(java.lang.String r5, com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1 r0 = (com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1 r0 = new com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.L$1
            com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams r4 = (com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams) r4
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L57
            goto L54
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L57
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L57
            r0.L$0 = r7     // Catch: java.lang.Exception -> L57
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L57
            r0.L$1 = r7     // Catch: java.lang.Exception -> L57
            r0.label = r3     // Catch: java.lang.Exception -> L57
            java.lang.Object r7 = r4.generateGiftCode(r5, r6, r0)     // Catch: java.lang.Exception -> L57
            if (r7 != r1) goto L54
            return r1
        L54:
            com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse r7 = (com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse) r7     // Catch: java.lang.Exception -> L57
            return r7
        L57:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking.generateGiftCode(java.lang.String, com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
