package com.lolaspeak.lolaspeak.modules.chatpractice.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class ChatPracticeNetworking : ChatPracticeNetworkingInput {
    private var xi: ,
    fun ChatPracticeNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getChatDetails(r5: Int, r6: String): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$getChatDetails$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: ChatPracticeNetworking$getChatDetails$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$getChatDetails$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: ChatPracticeNetworking$getChatDetails$1 = com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$getChatDetails$1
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
        val r4: String = (java.lang.String) r4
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
        val r7: Any = r4.getChatDetails(r5, r6, r0)     // Catch: java.lang.Exception -> L51
        if (r7 != r1) goto L4e
        return r1
        L4e:
        val r7: ChatDetails = (com.lolaspeak.lolaspeak.networking.model.chatpractice.ChatDetails) r7     // Catch: java.lang.Exception -> L51
        return r7
        L51:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.getChatDetails(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteChat(r5: Int, r6: String): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$deleteChat$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: ChatPracticeNetworking$deleteChat$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$deleteChat$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: ChatPracticeNetworking$deleteChat$1 = com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$deleteChat$1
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
        val r4: String = (java.lang.String) r4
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
        val r7: Any = r4.deleteChat(r5, r6, r0)     // Catch: java.lang.Exception -> L51
        if (r7 != r1) goto L4e
        return r1
        L4e:
        val r7: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L51
        return r7
        L51:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.deleteChat(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveChatPhraseProgress(r17: RegularChatProgressRequestParams): Any {
        /*
        Method dump skipped, instructions count: 705
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.saveChatPhraseProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.RegularChatProgressRequestParams, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveFreeSpeakingProgress(r17: FreeSpeakingChatProgressRequestParams): Any {
        /*
        Method dump skipped, instructions count: 595
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.saveFreeSpeakingProgress(com.lolaspeak.lolaspeak.modules.chatpractice.model.FreeSpeakingChatProgressRequestParams, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getFreeSpeakingChatDetails(r5: Int, r6: Boolean): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$getFreeSpeakingChatDetails$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: ChatPracticeNetworking$getFreeSpeakingChatDetails$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$getFreeSpeakingChatDetails$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: ChatPracticeNetworking$getFreeSpeakingChatDetails$1 = com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$getFreeSpeakingChatDetails$1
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
        r0.Z$0 = r6     // Catch: java.lang.Exception -> L4b
        r0.label = r3     // Catch: java.lang.Exception -> L4b
        val r7: Any = r4.getFreeSpeakingChatDetails(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
        if (r7 != r1) goto L48
        return r1
        L48:
        val r7: FreeSpeakingChatDetails = (com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails) r7     // Catch: java.lang.Exception -> L4b
        return r7
        L4b:
        r4 = move-exception
        r4.printStackTrace()
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.getFreeSpeakingChatDetails(int, boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun deleteFreeSpeakingChat(r5: Int, r6: Boolean): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$deleteFreeSpeakingChat$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: ChatPracticeNetworking$deleteFreeSpeakingChat$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$deleteFreeSpeakingChat$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: ChatPracticeNetworking$deleteFreeSpeakingChat$1 = com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$deleteFreeSpeakingChat$1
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
        r0.Z$0 = r6     // Catch: java.lang.Exception -> L4b
        r0.label = r3     // Catch: java.lang.Exception -> L4b
        val r7: Any = r4.deleteFreeSpeakingChat(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
        if (r7 != r1) goto L48
        return r1
        L48:
        val r7: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L4b
        return r7
        L4b:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.deleteFreeSpeakingChat(int, boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun freeSpeakingTranslate(r5: FreeSpeakingTranslateRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$freeSpeakingTranslate$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: ChatPracticeNetworking$freeSpeakingTranslate$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$freeSpeakingTranslate$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: ChatPracticeNetworking$freeSpeakingTranslate$1 = com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$freeSpeakingTranslate$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: FreeSpeakingTranslateRequest = (com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest) r4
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
        val r6: Any = r4.freeSpeakingTranslate(r5, r0)     // Catch: java.lang.Exception -> L4d
        if (r6 != r1) goto L4a
        return r1
        L4a:
        val r6: StringResponse = (com.lolaspeak.lolaspeak.networking.model.common.StringResponse) r6     // Catch: java.lang.Exception -> L4d
        return r6
        L4d:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.freeSpeakingTranslate(com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingTranslateRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun freeSpeakingHint(r5: FreeSpeakingHintRequest, r6: Boolean): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$freeSpeakingHint$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: ChatPracticeNetworking$freeSpeakingHint$1 = (com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$freeSpeakingHint$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: ChatPracticeNetworking$freeSpeakingHint$1 = com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking$freeSpeakingHint$1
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
        val r4: FreeSpeakingHintRequest = (com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest) r4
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
        val r7: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L51
        r0.L$0 = r7     // Catch: java.lang.Exception -> L51
        r0.Z$0 = r6     // Catch: java.lang.Exception -> L51
        r0.label = r3     // Catch: java.lang.Exception -> L51
        val r7: Any = r4.freeSpeakingHint(r5, r6, r0)     // Catch: java.lang.Exception -> L51
        if (r7 != r1) goto L4e
        return r1
        L4e:
        val r7: StringResponse = (com.lolaspeak.lolaspeak.networking.model.common.StringResponse) r7     // Catch: java.lang.Exception -> L51
        return r7
        L51:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.networking.ChatPracticeNetworking.freeSpeakingHint(com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingHintRequest, boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
