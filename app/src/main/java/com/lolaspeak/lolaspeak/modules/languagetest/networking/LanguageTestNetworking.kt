package com.lolaspeak.lolaspeak.modules.languagetest.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class LanguageTestNetworking : LanguageTestNetworkingInput {
    private var xi: ,
    fun LanguageTestNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getVocabularyTestData(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getVocabularyTestData$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LanguageTestNetworking$getVocabularyTestData$1 = (com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getVocabularyTestData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LanguageTestNetworking$getVocabularyTestData$1 = com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getVocabularyTestData$1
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
        val r5: Any = r4.getVocabularyTestData(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: VocabularyTestDataResponse = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestDataResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking.getVocabularyTestData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveVocabularyTestResult(r5: VocabularyTestResult): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$saveVocabularyTestResult$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: LanguageTestNetworking$saveVocabularyTestResult$1 = (com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$saveVocabularyTestResult$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: LanguageTestNetworking$saveVocabularyTestResult$1 = com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$saveVocabularyTestResult$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: VocabularyTestResult = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult) r4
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
        val r4: Any = r4.saveVocabularyTestResult(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking.saveVocabularyTestResult(com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.VocabularyTestResult, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getGrammarTestData(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getGrammarTestData$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LanguageTestNetworking$getGrammarTestData$1 = (com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getGrammarTestData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LanguageTestNetworking$getGrammarTestData$1 = com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getGrammarTestData$1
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
        val r5: Any = r4.getGrammarTestData(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: GrammarTestDataResponse = (com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestDataResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking.getGrammarTestData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getLexicalTestData(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getLexicalTestData$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LanguageTestNetworking$getLexicalTestData$1 = (com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getLexicalTestData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LanguageTestNetworking$getLexicalTestData$1 = com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking$getLexicalTestData$1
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
        val r5: Any = r4.getLexicalTestData(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: LexicalTestDataResponse = (com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestDataResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking.getLexicalTestData(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
