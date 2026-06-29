package com.lolaspeak.lolaspeak.modules.wordslist.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class WordsListNetworking : WordsListNetworkingInput {
    private var xi: ,
    fun WordsListNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getInProgressWords(r5: SortKind): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsListNetworking$getInProgressWords$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsListNetworking$getInProgressWords$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: SortKind = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L51
        goto L4e
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L51
        val r6: String = r5.getValue()     // Catch: java.lang.Exception -> L51
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L51
        r0.L$0 = r5     // Catch: java.lang.Exception -> L51
        r0.label = r3     // Catch: java.lang.Exception -> L51
        val r6: Any = r4.getInProgressWords(r6, r0)     // Catch: java.lang.Exception -> L51
        if (r6 != r1) goto L4e
        return r1
        L4e:
        val r6: WordsInProgressPackResponse = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse) r6     // Catch: java.lang.Exception -> L51
        return r6
        L51:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getInProgressWords(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getCompletedWords(r5: SortKind): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsListNetworking$getCompletedWords$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsListNetworking$getCompletedWords$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: SortKind = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L51
        goto L4e
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L51
        val r6: String = r5.getValue()     // Catch: java.lang.Exception -> L51
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L51
        r0.L$0 = r5     // Catch: java.lang.Exception -> L51
        r0.label = r3     // Catch: java.lang.Exception -> L51
        val r6: Any = r4.getCompletedWords(r6, r0)     // Catch: java.lang.Exception -> L51
        if (r6 != r1) goto L4e
        return r1
        L4e:
        val r6: WordsCompletedPackResponse = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse) r6     // Catch: java.lang.Exception -> L51
        return r6
        L51:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getCompletedWords(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getBuiltInWordsPack(r5: Int, r6: SortKind): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsListNetworking$getBuiltInWordsPack$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsListNetworking$getBuiltInWordsPack$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1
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
        val r4: SortKind = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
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
        val r7: String = r6.getValue()     // Catch: java.lang.Exception -> L55
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L55
        r0.L$0 = r6     // Catch: java.lang.Exception -> L55
        r0.I$0 = r5     // Catch: java.lang.Exception -> L55
        r0.label = r3     // Catch: java.lang.Exception -> L55
        val r7: Any = r4.getBuiltInWordsPack(r5, r7, r0)     // Catch: java.lang.Exception -> L55
        if (r7 != r1) goto L52
        return r1
        L52:
        val r7: WordsBuiltInPackResponse = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse) r7     // Catch: java.lang.Exception -> L55
        return r7
        L55:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getBuiltInWordsPack(int, com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getFavoriteWordsPack(r5: SortKind): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsListNetworking$getFavoriteWordsPack$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsListNetworking$getFavoriteWordsPack$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: SortKind = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L51
        goto L4e
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L51
        val r6: String = r5.getValue()     // Catch: java.lang.Exception -> L51
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L51
        r0.L$0 = r5     // Catch: java.lang.Exception -> L51
        r0.label = r3     // Catch: java.lang.Exception -> L51
        val r6: Any = r4.getFavoriteWordsPack(r6, r0)     // Catch: java.lang.Exception -> L51
        if (r6 != r1) goto L4e
        return r1
        L4e:
        val r6: WordsUserPackResponse = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse) r6     // Catch: java.lang.Exception -> L51
        return r6
        L51:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getFavoriteWordsPack(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getUserWordsPack(r5: Int, r6: SortKind): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsListNetworking$getUserWordsPack$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsListNetworking$getUserWordsPack$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1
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
        val r4: SortKind = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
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
        val r7: String = r6.getValue()     // Catch: java.lang.Exception -> L55
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L55
        r0.L$0 = r6     // Catch: java.lang.Exception -> L55
        r0.I$0 = r5     // Catch: java.lang.Exception -> L55
        r0.label = r3     // Catch: java.lang.Exception -> L55
        val r7: Any = r4.getUserWordsPack(r5, r7, r0)     // Catch: java.lang.Exception -> L55
        if (r7 != r1) goto L52
        return r1
        L52:
        val r7: WordsUserPackResponse = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse) r7     // Catch: java.lang.Exception -> L55
        return r7
        L55:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getUserWordsPack(int, com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendUnspeakableItemFeedback(r5: UnspeakableItemFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsListNetworking$sendUnspeakableItemFeedback$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsListNetworking$sendUnspeakableItemFeedback$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: UnspeakableItemFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData) r4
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
        val r4: Any = r4.sendUnspeakableItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.sendUnspeakableItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteWordFromFavorites(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsListNetworking$deleteWordFromFavorites$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsListNetworking$deleteWordFromFavorites$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1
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
        val r6: Any = r4.deleteWordFromFavorites(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.deleteWordFromFavorites(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteWordFromCollection(r5: Int, r6: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: WordsListNetworking$deleteWordFromCollection$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: WordsListNetworking$deleteWordFromCollection$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1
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
        val r7: Any = r4.deleteWordFromCollection(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
        if (r7 != r1) goto L48
        return r1
        L48:
        val r7: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L4b
        return r7
        L4b:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.deleteWordFromCollection(int, int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteCollection(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: WordsListNetworking$deleteCollection$1 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: WordsListNetworking$deleteCollection$1 = com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1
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
        val r6: Any = r4.deleteCollection(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.deleteCollection(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
