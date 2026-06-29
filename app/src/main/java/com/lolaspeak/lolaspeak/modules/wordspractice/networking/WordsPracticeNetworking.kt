package com.lolaspeak.lolaspeak.modules.wordspractice.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class WordsPracticeNetworking : WordsPracticeNetworkingInput {
    private var xi: ,
    fun WordsPracticeNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getWordsPracticeData(r5: WordsPracticeRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsPracticeNetworking$getWordsPracticeData$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsPracticeNetworking$getWordsPracticeData$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: WordsPracticeRequest = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest) r4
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
        val r6: Any = r4.startWordsPractice(r5, r0)     // Catch: java.lang.Exception -> L4d
        if (r6 != r1) goto L4a
        return r1
        L4a:
        val r6: WordsPracticeDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r6     // Catch: java.lang.Exception -> L4d
        return r6
        L4d:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getWordsPracticeData(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getJourneyWordsPracticeData(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsPracticeNetworking$getJourneyWordsPracticeData$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsPracticeNetworking$getJourneyWordsPracticeData$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1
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
        val r6: Any = r4.getJourneyWordsPracticeData(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: WordsPracticeDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getJourneyWordsPracticeData(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getAiGrammarExercise(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsPracticeNetworking$getAiGrammarExercise$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsPracticeNetworking$getAiGrammarExercise$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1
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
        val r6: Any = r4.getAiGrammarExercise(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: WordsPracticeDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getAiGrammarExercise(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun generateAiGrammarSpeaking(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsPracticeNetworking$generateAiGrammarSpeaking$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsPracticeNetworking$generateAiGrammarSpeaking$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1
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
        val r6: Any = r4.generateAiGrammarSpeaking(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: AiGenerateGrammarSpeakingResponse = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.generateAiGrammarSpeaking(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getGrammarTopicPracticeData(r5: Int, r6: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsPracticeNetworking$getGrammarTopicPracticeData$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsPracticeNetworking$getGrammarTopicPracticeData$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1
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
        val r7: Any = r4.getGrammarTopic(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
        if (r7 != r1) goto L48
        return r1
        L48:
        val r7: WordsPracticeDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r7     // Catch: java.lang.Exception -> L4b
        return r7
        L4b:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getGrammarTopicPracticeData(int, int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveWordsPracticeResult(r5: WordsPracticeResultRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsPracticeNetworking$saveWordsPracticeResult$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsPracticeNetworking$saveWordsPracticeResult$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: WordsPracticeResultRequest = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest) r4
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
        val r4: Any = r4.saveWordsPracticeResult(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.saveWordsPracticeResult(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun postGrammarTopicProgress(r5: GrammarTopicResultRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsPracticeNetworking$postGrammarTopicProgress$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsPracticeNetworking$postGrammarTopicProgress$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: GrammarTopicResultRequest = (com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest) r4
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
        val r4: Any = r4.postGrammarTopicProgress(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.postGrammarTopicProgress(com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveJourneyWordsState(r5: Int, r6: JourneyWordsProgressRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsPracticeNetworking$saveJourneyWordsState$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsPracticeNetworking$saveJourneyWordsState$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.saveJourneyWordsState(int, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun postGrammarHistory(r5: GrammarHistoryRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsPracticeNetworking$postGrammarHistory$1 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsPracticeNetworking$postGrammarHistory$1 = com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.postGrammarHistory(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
