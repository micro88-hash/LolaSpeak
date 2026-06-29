package com.lolaspeak.lolaspeak.modules.freespeaking.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class FreeSpeakingNetworking : FreeSpeakingNetworkingInput {
    private var xi: ,
    fun FreeSpeakingNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getFreeSpeakingByTopics(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: FreeSpeakingNetworking$getFreeSpeakingByTopics$1 = (com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: FreeSpeakingNetworking$getFreeSpeakingByTopics$1 = com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L43
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L43
        r0.label = r3     // Catch: java.lang.Exception -> L43
        val r5: Any = r4.getFreeSpeakingByTopics(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: FreeSpeakingByTopicsResponse = (com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking.getFreeSpeakingByTopics(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getFreeSpeakingProgram(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: FreeSpeakingNetworking$getFreeSpeakingProgram$1 = (com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: FreeSpeakingNetworking$getFreeSpeakingProgram$1 = com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L43
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L43
        r0.label = r3     // Catch: java.lang.Exception -> L43
        val r5: Any = r4.getFreeSpeakingProgram(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: FreeSpeakingProgramResponse = (com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking.getFreeSpeakingProgram(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
