package com.lolaspeak.lolaspeak.modules.wordstolearn.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class WordsToLearnNetworking : WordsToLearnNetworkingInput {
    private var xi: ,
    fun WordsToLearnNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getWordsToLearn(r5: Boolean, r6: NewOldTestVariant): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsToLearnNetworking$getWordsToLearn$1 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsToLearnNetworking$getWordsToLearn$1 = com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1
        r0.<init>(r4, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L38
        if (r2 != r3) goto L30
        val r4: Boolean = r0.Z$0
        val r4: Any = r0.L$0
        val r4: NewOldTestVariant = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant) r4
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L55
        goto L52
        L30:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L38:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L55
        val r7: String = r6.toString()     // Catch: java.lang.Exception -> L55
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L55
        r0.L$0 = r6     // Catch: java.lang.Exception -> L55
        r0.Z$0 = r5     // Catch: java.lang.Exception -> L55
        r0.label = r3     // Catch: java.lang.Exception -> L55
        val r7: Any = r4.getWordsToLearn(r5, r7, r0)     // Catch: java.lang.Exception -> L55
        if (r7 != r1) goto L52
        return r1
        L52:
        val r7: WordsToLearnDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse) r7     // Catch: java.lang.Exception -> L55
        return r7
        L55:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getWordsToLearn(boolean, com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getJourneyWordsToLearn(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsToLearnNetworking$getJourneyWordsToLearn$1 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsToLearnNetworking$getJourneyWordsToLearn$1 = com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1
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
        val r6: Any = r4.getJourneyWordsToLearn(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: WordsToLearnDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getJourneyWordsToLearn(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getAiWordsToLearn(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsToLearnNetworking$getAiWordsToLearn$1 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsToLearnNetworking$getAiWordsToLearn$1 = com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1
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
        val r6: Any = r4.getAiWordsList(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: WordsToLearnDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getAiWordsToLearn(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveJourneyWordsState(r5: Int, r6: JourneyWordsProgressRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsToLearnNetworking$saveJourneyWordsState$1 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsToLearnNetworking$saveJourneyWordsState$1 = com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1
        r0.<init>(r4, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L38
        if (r2 != r3) goto L30
        val r4: Int = r0.I$0
        val r4: Any = r0.L$0
        val r4: JourneyWordsProgressRequest = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest) r4
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L51
        goto L4e
        L30:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L38:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L51
        val r7: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L51
        r0.L$0 = r7     // Catch: java.lang.Exception -> L51
        r0.I$0 = r5     // Catch: java.lang.Exception -> L51
        r0.label = r3     // Catch: java.lang.Exception -> L51
        val r7: Any = r4.saveJourneyWordsState(r5, r6, r0)     // Catch: java.lang.Exception -> L51
        if (r7 != r1) goto L4e
        return r1
        L4e:
        val r7: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L51
        return r7
        L51:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.saveJourneyWordsState(int, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveSelectedWords(r5: List<WordSelectionAnswer>, r6: Boolean): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsToLearnNetworking$saveSelectedWords$1 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsToLearnNetworking$saveSelectedWords$1 = com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1
        r0.<init>(r4, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L38
        if (r2 != r3) goto L30
        val r4: Boolean = r0.Z$0
        val r4: Any = r0.L$0
        val r4: List = (java.util.List) r4
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L53
        goto L53
        L30:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L38:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L53
        val r7: SelectWordsRequest = com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest     // Catch: java.lang.Exception -> L53
        r7.<init>(r5, r6)     // Catch: java.lang.Exception -> L53
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L53
        r0.L$0 = r5     // Catch: java.lang.Exception -> L53
        r0.Z$0 = r6     // Catch: java.lang.Exception -> L53
        r0.label = r3     // Catch: java.lang.Exception -> L53
        val r4: Any = r4.saveSelectedWords(r7, r0)     // Catch: java.lang.Exception -> L53
        if (r4 != r1) goto L53
        return r1
        L53:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.saveSelectedWords(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getDailyWordsWidgetData(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: WordsToLearnNetworking$getDailyWordsWidgetData$1 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: WordsToLearnNetworking$getDailyWordsWidgetData$1 = com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1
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
        val r5: Any = r4.getDailyWordsWidgetData(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: DailyWordsWidgetDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getDailyWordsWidgetData(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
