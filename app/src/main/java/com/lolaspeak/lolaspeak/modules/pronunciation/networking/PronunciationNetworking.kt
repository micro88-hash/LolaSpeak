package com.lolaspeak.lolaspeak.modules.pronunciation.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class PronunciationNetworking : PronunciationNetworkingInput {
    private var xi: ,
    fun PronunciationNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getPhrasesByPack(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getPhrasesByPack$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: PronunciationNetworking$getPhrasesByPack$1 = (com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getPhrasesByPack$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: PronunciationNetworking$getPhrasesByPack$1 = com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getPhrasesByPack$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L34
        if (r2 != r3) goto L2c
        val r4: Int = r0.I$0
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L49
        goto L46
        L2c:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L34:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L49
        val r6: PhrasesPackSource = com.lolaspeak.lolaspeak.networking.model.pronunciation.PhrasesPackSource.SPEAK     // Catch: java.lang.Exception -> L49
        r0.I$0 = r5     // Catch: java.lang.Exception -> L49
        r0.label = r3     // Catch: java.lang.Exception -> L49
        val r6: Any = r4.getPhrasesByPack(r5, r6, r0)     // Catch: java.lang.Exception -> L49
        if (r6 != r1) goto L46
        return r1
        L46:
        val r6: PronunciationPhrasesData = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData) r6     // Catch: java.lang.Exception -> L49
        return r6
        L49:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking.getPhrasesByPack(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getPhrasesByEpisode(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getPhrasesByEpisode$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: PronunciationNetworking$getPhrasesByEpisode$1 = (com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getPhrasesByEpisode$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: PronunciationNetworking$getPhrasesByEpisode$1 = com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getPhrasesByEpisode$1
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
        val r6: Any = r4.getPhrasesByEpisode(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: PronunciationPhrasesData = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking.getPhrasesByEpisode(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getAiPronunciationList(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getAiPronunciationList$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: PronunciationNetworking$getAiPronunciationList$1 = (com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getAiPronunciationList$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: PronunciationNetworking$getAiPronunciationList$1 = com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$getAiPronunciationList$1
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
        val r6: Any = r4.getAiPronunciationList(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: PronunciationPhrasesData = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrasesData) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking.getAiPronunciationList(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun savePhraseProgress(r5: PronunciationProgressRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$savePhraseProgress$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: PronunciationNetworking$savePhraseProgress$1 = (com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$savePhraseProgress$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: PronunciationNetworking$savePhraseProgress$1 = com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking$savePhraseProgress$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: PronunciationProgressRequestData = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4a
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
        val r4: Any = r4.savePhraseProgress(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.pronunciation.networking.PronunciationNetworking.savePhraseProgress(com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
