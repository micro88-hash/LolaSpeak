package com.lolaspeak.lolaspeak.modules.episodeinfo.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class EpisodeInfoNetworking : EpisodeInfoNetworkingInput {
    private var xi: ,
    fun EpisodeInfoNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getEpisodeInfo(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking$getEpisodeInfo$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: EpisodeInfoNetworking$getEpisodeInfo$1 = (com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking$getEpisodeInfo$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: EpisodeInfoNetworking$getEpisodeInfo$1 = com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking$getEpisodeInfo$1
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
        val r6: Any = r4.getEpisodeInfo(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: EpisodeInfoData = (com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking.getEpisodeInfo(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun checkCourseIsCompleted(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking$checkCourseIsCompleted$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: EpisodeInfoNetworking$checkCourseIsCompleted$1 = (com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking$checkCourseIsCompleted$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: EpisodeInfoNetworking$checkCourseIsCompleted$1 = com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking$checkCourseIsCompleted$1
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
        val r6: Any = r4.checkCourseIsCompleted(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: CourseCompletedInfo = (com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.episodeinfo.networking.EpisodeInfoNetworking.checkCourseIsCompleted(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
