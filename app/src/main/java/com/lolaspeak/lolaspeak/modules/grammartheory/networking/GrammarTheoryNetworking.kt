package com.lolaspeak.lolaspeak.modules.grammartheory.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class GrammarTheoryNetworking : GrammarTheoryNetworkingInput {
    private var xi: ,
    fun GrammarTheoryNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getGrammarTheoryById(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryById$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: GrammarTheoryNetworking$getGrammarTheoryById$1 = (com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryById$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: GrammarTheoryNetworking$getGrammarTheoryById$1 = com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryById$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L34
        if (r2 != r3) goto L2c
        val r4: Int = r0.I$0
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L47
        goto L44
        L2c:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L34:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L47
        r0.I$0 = r5     // Catch: java.lang.Exception -> L47
        r0.label = r3     // Catch: java.lang.Exception -> L47
        val r6: Any = r4.getGrammarTheoryById(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: GrammarTheoryResponse = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking.getGrammarTheoryById(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getGrammarTheoryByIdAndProgramId(r5: Int, r6: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1 = (com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1 = com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryByIdAndProgramId$1
        r0.<init>(r4, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Int = r0.I$1
        val r4: Int = r0.I$0
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L4b
        goto L48
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4b
        r0.I$0 = r5     // Catch: java.lang.Exception -> L4b
        r0.I$1 = r6     // Catch: java.lang.Exception -> L4b
        r0.label = r3     // Catch: java.lang.Exception -> L4b
        val r7: Any = r4.getGrammarTheoryByIdAndProgramId(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
        if (r7 != r1) goto L48
        return r1
        L48:
        val r7: GrammarTheoryResponse = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse) r7     // Catch: java.lang.Exception -> L4b
        return r7
        L4b:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking.getGrammarTheoryByIdAndProgramId(int, int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getGrammarTheoryByAiContentId(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryByAiContentId$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: GrammarTheoryNetworking$getGrammarTheoryByAiContentId$1 = (com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryByAiContentId$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: GrammarTheoryNetworking$getGrammarTheoryByAiContentId$1 = com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$getGrammarTheoryByAiContentId$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L34
        if (r2 != r3) goto L2c
        val r4: Int = r0.I$0
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L47
        goto L44
        L2c:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L34:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L47
        r0.I$0 = r5     // Catch: java.lang.Exception -> L47
        r0.label = r3     // Catch: java.lang.Exception -> L47
        val r6: Any = r4.getGrammarTheoryByAiContentId(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: GrammarTheoryResponse = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking.getGrammarTheoryByAiContentId(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun postGrammarTheoryProgress(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$postGrammarTheoryProgress$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: GrammarTheoryNetworking$postGrammarTheoryProgress$1 = (com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$postGrammarTheoryProgress$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: GrammarTheoryNetworking$postGrammarTheoryProgress$1 = com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$postGrammarTheoryProgress$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L34
        if (r2 != r3) goto L2c
        val r4: Int = r0.I$0
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L47
        goto L44
        L2c:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L34:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L47
        r0.I$0 = r5     // Catch: java.lang.Exception -> L47
        r0.label = r3     // Catch: java.lang.Exception -> L47
        val r6: Any = r4.postGrammarTheoryProgress(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking.postGrammarTheoryProgress(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun postGrammarHistory(r5: GrammarHistoryRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$postGrammarHistory$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: GrammarTheoryNetworking$postGrammarHistory$1 = (com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$postGrammarHistory$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: GrammarTheoryNetworking$postGrammarHistory$1 = com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking$postGrammarHistory$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: GrammarHistoryRequest = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4d
        goto L4a
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4d
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4d
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4d
        r0.label = r3     // Catch: java.lang.Exception -> L4d
        val r6: Any = r4.postGrammarHistory(r5, r0)     // Catch: java.lang.Exception -> L4d
        if (r6 != r1) goto L4a
        return r1
        L4a:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L4d
        return r6
        L4d:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammartheory.networking.GrammarTheoryNetworking.postGrammarHistory(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
