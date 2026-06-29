package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class MainNetworking : MainNetworkingInput {
    private var xi: ,
    fun MainNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun healthCheck(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$healthCheck$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: MainNetworking$healthCheck$1 = (com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$healthCheck$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: MainNetworking$healthCheck$1 = com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$healthCheck$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L34
        if (r2 != r3) goto L2c
        val r4: Int = r0.I$0
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L53
        goto L50
        L2c:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L34:
        kotlin.ResultKt.throwOnFailure(r5)
        val r5: ZonedDateTime = java.time.ZonedDateTime.now()     // Catch: java.lang.Exception -> L53
        val r5: ZoneOffset = r5.getOffset()     // Catch: java.lang.Exception -> L53
        val r5: Int = r5.getTotalSeconds()     // Catch: java.lang.Exception -> L53
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L53
        r0.I$0 = r5     // Catch: java.lang.Exception -> L53
        r0.label = r3     // Catch: java.lang.Exception -> L53
        val r5: Any = r4.healthCheck(r5, r0)     // Catch: java.lang.Exception -> L53
        if (r5 != r1) goto L50
        return r1
        L50:
        val r5: HealthCheckResponse = (com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse) r5     // Catch: java.lang.Exception -> L53
        return r5
        L53:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking.healthCheck(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun prepareUnspeakable(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$prepareUnspeakable$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: MainNetworking$prepareUnspeakable$1 = (com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$prepareUnspeakable$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: MainNetworking$prepareUnspeakable$1 = com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$prepareUnspeakable$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L40
        r0.label = r3     // Catch: java.lang.Exception -> L40
        val r4: Any = r4.prepareUnspeakable(r0)     // Catch: java.lang.Exception -> L40
        if (r4 != r1) goto L40
        return r1
        L40:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking.prepareUnspeakable(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getShowWinbackOffer(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$getShowWinbackOffer$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: MainNetworking$getShowWinbackOffer$1 = (com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$getShowWinbackOffer$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: MainNetworking$getShowWinbackOffer$1 = com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking$getShowWinbackOffer$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L47
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L47
        r0.label = r3     // Catch: java.lang.Exception -> L47
        val r5: Any = r4.getSubscriptionCancellationState(r0)     // Catch: java.lang.Exception -> L47
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: SubscriptionCancellationState = (com.lolaspeak.lolaspeak.networking.model.cancelsubscription.SubscriptionCancellationState) r5     // Catch: java.lang.Exception -> L47
        val r4: Boolean = r5.getState()     // Catch: java.lang.Exception -> L47
        goto L48
        L47:
        r4 = 0
        L48:
        val r4: Boolean = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.main.networking.MainNetworking.getShowWinbackOffer(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
