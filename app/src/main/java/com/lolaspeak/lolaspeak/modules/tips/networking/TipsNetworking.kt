package com.lolaspeak.lolaspeak.modules.tips.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class TipsNetworking : TipsNetworkingInput {
    private var xi: ,
    fun TipsNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getEpisodeTips(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getEpisodeTips$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: TipsNetworking$getEpisodeTips$1 = (com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getEpisodeTips$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: TipsNetworking$getEpisodeTips$1 = com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getEpisodeTips$1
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
        val r6: Any = r4.getEpisodeTips(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: TipsData = (com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking.getEpisodeTips(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getEpisodeTipsFromJourney(r5: Int, r6: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getEpisodeTipsFromJourney$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: TipsNetworking$getEpisodeTipsFromJourney$1 = (com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getEpisodeTipsFromJourney$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: TipsNetworking$getEpisodeTipsFromJourney$1 = com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getEpisodeTipsFromJourney$1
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
        val r7: Any = r4.getEpisodeTipsFromJourney(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
        if (r7 != r1) goto L48
        return r1
        L48:
        val r7: TipsData = (com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData) r7     // Catch: java.lang.Exception -> L4b
        return r7
        L4b:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking.getEpisodeTipsFromJourney(int, int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getTip(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getTip$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: TipsNetworking$getTip$1 = (com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getTip$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: TipsNetworking$getTip$1 = com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getTip$1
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
        val r6: Any = r4.getTip(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: TipsData = (com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking.getTip(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getWatchVideo(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getWatchVideo$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: TipsNetworking$getWatchVideo$1 = (com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getWatchVideo$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: TipsNetworking$getWatchVideo$1 = com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$getWatchVideo$1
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
        val r6: Any = r4.getWatchVideo(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: TipsData = (com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking.getWatchVideo(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveTipProgress(r5: TipsProgressRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$saveTipProgress$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: TipsNetworking$saveTipProgress$1 = (com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$saveTipProgress$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: TipsNetworking$saveTipProgress$1 = com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$saveTipProgress$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: TipsProgressRequestData = (com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L5f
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
        val r4: Any = r4.saveTipProgress(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L5f
        return r1
        L4a:
        r4 = move-exception
        val r5: StringBuilder = java.lang.StringBuilder
        val r6: String = "saveTipProgress "
        r5.<init>(r6)
        val r4: StringBuilder = r5.append(r4)
        val r4: String = r4.toString()
        val r5: String = "mtag"
        android.util.Log.d(r5, r4)
        L5f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking.saveTipProgress(com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveWatchProgress(r5: WatchVideoProgressRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$saveWatchProgress$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: TipsNetworking$saveWatchProgress$1 = (com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$saveWatchProgress$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: TipsNetworking$saveWatchProgress$1 = com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking$saveWatchProgress$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: WatchVideoProgressRequestData = (com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L5f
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
        val r4: Any = r4.saveWatchVideoProgress(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L5f
        return r1
        L4a:
        r4 = move-exception
        val r5: StringBuilder = java.lang.StringBuilder
        val r6: String = "saveWatchProgress "
        r5.<init>(r6)
        val r4: StringBuilder = r5.append(r4)
        val r4: String = r4.toString()
        val r5: String = "mtag"
        android.util.Log.d(r5, r4)
        L5f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.tips.networking.TipsNetworking.saveWatchProgress(com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
