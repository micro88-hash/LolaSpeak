package com.lolaspeak.lolaspeak.modules.custompractice.networking

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.networking.NetworkApiService
class CustomPracticeNetworking : CustomPracticeNetworkingInput {
    private var xi: ,
    override suspend fun getAiSearchHistory(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: CustomPracticeNetworking$getAiSearchHistory$1 = (com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: CustomPracticeNetworking$getAiSearchHistory$1 = com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1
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
        val r6: Any = r4.getAiSearchHistory(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: AiSearchHistoryResponse = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.getAiSearchHistory(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun generateAiContent(r19: String, r20: AiTabLayoutItemType): Any {
        /*
        Method dump skipped, instructions count: 292
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.generateAiContent(java.lang.String, com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getLastGeneratedAiContent(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: CustomPracticeNetworking$getLastGeneratedAiContent$1 = (com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: CustomPracticeNetworking$getLastGeneratedAiContent$1 = com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1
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
        val r5: Any = r4.getLastGeneratedAiContent(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: GeneratedAiContentResponse = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.getLastGeneratedAiContent(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getAiContentSearchPrompts(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: CustomPracticeNetworking$getAiContentSearchPrompts$1 = (com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: CustomPracticeNetworking$getAiContentSearchPrompts$1 = com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1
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
        val r5: Any = r4.getAiContentSearchPrompts(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: AiContentSearchPromptsResponse = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.getAiContentSearchPrompts(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
