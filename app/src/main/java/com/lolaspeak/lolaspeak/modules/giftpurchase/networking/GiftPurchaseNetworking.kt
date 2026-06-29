package com.lolaspeak.lolaspeak.modules.giftpurchase.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class GiftPurchaseNetworking : GiftPurchaseNetworkingInput {
    private var xi: ,
    fun GiftPurchaseNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun generateGiftCode(r5: String, r6: GiftCodeGenerationParams): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: GiftPurchaseNetworking$generateGiftCode$1 = (com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: GiftPurchaseNetworking$generateGiftCode$1 = com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking$generateGiftCode$1
        r0.<init>(r4, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L3a
        if (r2 != r3) goto L32
        val r4: Any = r0.L$1
        val r4: GiftCodeGenerationParams = (com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams) r4
        val r4: Any = r0.L$0
        val r4: String = (java.lang.String) r4
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L57
        goto L54
        L32:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L3a:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L57
        val r7: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L57
        r0.L$0 = r7     // Catch: java.lang.Exception -> L57
        val r7: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L57
        r0.L$1 = r7     // Catch: java.lang.Exception -> L57
        r0.label = r3     // Catch: java.lang.Exception -> L57
        val r7: Any = r4.generateGiftCode(r5, r6, r0)     // Catch: java.lang.Exception -> L57
        if (r7 != r1) goto L54
        return r1
        L54:
        val r7: GiftCodeGenerationResponse = (com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationResponse) r7     // Catch: java.lang.Exception -> L57
        return r7
        L57:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.giftpurchase.networking.GiftPurchaseNetworking.generateGiftCode(java.lang.String, com.lolaspeak.lolaspeak.networking.model.gift.GiftCodeGenerationParams, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
