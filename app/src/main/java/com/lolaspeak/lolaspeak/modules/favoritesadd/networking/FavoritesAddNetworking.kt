package com.lolaspeak.lolaspeak.modules.favoritesadd.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class FavoritesAddNetworking : FavoritesAddNetworkingInput {
    private var xi: ,
    fun FavoritesAddNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun addWordToFavorites(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$addWordToFavorites$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FavoritesAddNetworking$addWordToFavorites$1 = (com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$addWordToFavorites$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FavoritesAddNetworking$addWordToFavorites$1 = com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$addWordToFavorites$1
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
        val r6: Any = r4.addWordToFavorites(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking.addWordToFavorites(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun addWordToCollection(r5: Int, r6: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$addWordToCollection$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: FavoritesAddNetworking$addWordToCollection$1 = (com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$addWordToCollection$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: FavoritesAddNetworking$addWordToCollection$1 = com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$addWordToCollection$1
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
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L50
        goto L4d
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L50
        val r7: AddWordToCollectionRequest = com.lolaspeak.lolaspeak.networking.model.favorites.AddWordToCollectionRequest     // Catch: java.lang.Exception -> L50
        r7.<init>(r6)     // Catch: java.lang.Exception -> L50
        r0.I$0 = r5     // Catch: java.lang.Exception -> L50
        r0.I$1 = r6     // Catch: java.lang.Exception -> L50
        r0.label = r3     // Catch: java.lang.Exception -> L50
        val r7: Any = r4.addWordToCollection(r5, r7, r0)     // Catch: java.lang.Exception -> L50
        if (r7 != r1) goto L4d
        return r1
        L4d:
        val r7: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L50
        return r7
        L50:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking.addWordToCollection(int, int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteWordFromFavorites(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$deleteWordFromFavorites$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FavoritesAddNetworking$deleteWordFromFavorites$1 = (com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$deleteWordFromFavorites$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FavoritesAddNetworking$deleteWordFromFavorites$1 = com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$deleteWordFromFavorites$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking.deleteWordFromFavorites(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteWordFromCollection(r5: Int, r6: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$deleteWordFromCollection$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: FavoritesAddNetworking$deleteWordFromCollection$1 = (com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$deleteWordFromCollection$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: FavoritesAddNetworking$deleteWordFromCollection$1 = com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$deleteWordFromCollection$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking.deleteWordFromCollection(int, int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sentenceToWords(r5: String, r6: Integer, r7: String): Any {
        /*
        r4 = this
        val r0: Boolean = r8 instanceof com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$sentenceToWords$1
        if (r0 == 0) goto L14
        r0 = r8
        val r0: FavoritesAddNetworking$sentenceToWords$1 = (com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$sentenceToWords$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r8: Int = r0.label
        val r8: Int = r8 - r2
        r0.label = r8
        goto L19
        L14:
        val r0: FavoritesAddNetworking$sentenceToWords$1 = com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking$sentenceToWords$1
        r0.<init>(r4, r8)
        L19:
        val r8: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L3e
        if (r2 != r3) goto L36
        val r4: Any = r0.L$2
        val r4: String = (java.lang.String) r4
        val r4: Any = r0.L$1
        val r4: Integer = (java.lang.Integer) r4
        val r4: Any = r0.L$0
        val r4: String = (java.lang.String) r4
        kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L66
        goto L63
        L36:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L3e:
        kotlin.ResultKt.throwOnFailure(r8)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L66
        val r8: SentenceToWordsRequest = com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsRequest     // Catch: java.lang.Exception -> L66
        r8.<init>(r5, r6, r7)     // Catch: java.lang.Exception -> L66
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L66
        r0.L$0 = r5     // Catch: java.lang.Exception -> L66
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L66
        r0.L$1 = r5     // Catch: java.lang.Exception -> L66
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L66
        r0.L$2 = r5     // Catch: java.lang.Exception -> L66
        r0.label = r3     // Catch: java.lang.Exception -> L66
        val r8: Any = r4.sentenceToWords(r8, r0)     // Catch: java.lang.Exception -> L66
        if (r8 != r1) goto L63
        return r1
        L63:
        val r8: SentenceToWordsResponse = (com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse) r8     // Catch: java.lang.Exception -> L66
        return r8
        L66:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking.sentenceToWords(java.lang.String, java.lang.Integer, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
