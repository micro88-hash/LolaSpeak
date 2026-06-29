package com.lolaspeak.lolaspeak.modules.languages.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class LanguagesNetworking : LanguagesNetworkingInput {
    private var xi: ,
    fun LanguagesNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getSupportedLanguages(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LanguagesNetworking$getSupportedLanguages$1 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LanguagesNetworking$getSupportedLanguages$1 = com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1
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
        val r5: Any = r4.getSupportedLanguages(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: SupportedLanguagesResponse = (com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.getSupportedLanguages(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getSelectedLanguages(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LanguagesNetworking$getSelectedLanguages$1 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LanguagesNetworking$getSelectedLanguages$1 = com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1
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
        val r5: Any = r4.getSelectedLanguages(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: SelectedLanguagesResponse = (com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.getSelectedLanguages(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveLanguage(r5: Int, r6: Boolean): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: LanguagesNetworking$saveLanguage$1 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: LanguagesNetworking$saveLanguage$1 = com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1
        r0.<init>(r4, r7)
        L19:
        val r7: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Boolean = r0.Z$0
        val r4: Int = r0.I$0
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L4f
        goto L4f
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4f
        val r7: LanguageRequest = com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest     // Catch: java.lang.Exception -> L4f
        r2 = r6 ^ 1
        r7.<init>(r5, r2)     // Catch: java.lang.Exception -> L4f
        r0.I$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.Z$0 = r6     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.saveLanguage(r7, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.saveLanguage(int, boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveSecondLanguage(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: LanguagesNetworking$saveSecondLanguage$1 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: LanguagesNetworking$saveSecondLanguage$1 = com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1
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
        goto L49
        L2c:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L34:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L49
        val r6: SecondLanguageRequest = com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest     // Catch: java.lang.Exception -> L49
        r6.<init>(r5)     // Catch: java.lang.Exception -> L49
        r0.I$0 = r5     // Catch: java.lang.Exception -> L49
        r0.label = r3     // Catch: java.lang.Exception -> L49
        val r4: Any = r4.saveSecondLanguage(r6, r0)     // Catch: java.lang.Exception -> L49
        if (r4 != r1) goto L49
        return r1
        L49:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.saveSecondLanguage(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteSecondLanguage(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LanguagesNetworking$deleteSecondLanguage$1 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LanguagesNetworking$deleteSecondLanguage$1 = com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1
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
        val r5: Any = r4.deleteSecondLanguage(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.deleteSecondLanguage(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
