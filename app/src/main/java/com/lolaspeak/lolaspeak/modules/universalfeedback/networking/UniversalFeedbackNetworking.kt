package com.lolaspeak.lolaspeak.modules.universalfeedback.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class UniversalFeedbackNetworking : UniversalFeedbackNetworkingInput {
    private var xi: ,
    fun UniversalFeedbackNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun sendFeedback(r5: UniversalFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking$sendFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: UniversalFeedbackNetworking$sendFeedback$1 = (com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking$sendFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: UniversalFeedbackNetworking$sendFeedback$1 = com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking$sendFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: UniversalFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4e
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4a
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
        r0.label = r3     // Catch: java.lang.Exception -> L4a
        val r4: Any = r4.sendUniversalFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4e
        return r1
        L4a:
        r4 = move-exception
        r4.printStackTrace()
        L4e:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworking.sendFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
