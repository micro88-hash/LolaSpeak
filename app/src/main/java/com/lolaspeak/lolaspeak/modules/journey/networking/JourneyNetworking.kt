package com.lolaspeak.lolaspeak.modules.journey.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class JourneyNetworking : JourneyNetworkingInput {
    private var k: ,
    fun JourneyNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getJourneyFlowVersion(): Any {
        /*
        r5 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: JourneyNetworking$getJourneyFlowVersion$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: JourneyNetworking$getJourneyFlowVersion$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1
        r0.<init>(r5, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r5: Any = r0.L$0
        val r5: JourneyFlowData$Companion = (com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData.Companion) r5
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L52
        goto L4b
        L2e:
        val r5: IllegalStateException = java.lang.IllegalStateException
        val r6: String = "call to 'resume' before 'invoke' with coroutine"
        r5.<init>(r6)
        throw r5
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r6: JourneyFlowData$Companion = com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData.INSTANCE     // Catch: java.lang.Exception -> L52
        val r5: NetworkApiService = r5.apiService     // Catch: java.lang.Exception -> L52
        r0.L$0 = r6     // Catch: java.lang.Exception -> L52
        r0.label = r3     // Catch: java.lang.Exception -> L52
        val r5: Any = r5.getJourneyFlowVersion(r0)     // Catch: java.lang.Exception -> L52
        if (r5 != r1) goto L48
        return r1
        L48:
        r4 = r6
        r6 = r5
        r5 = r4
        L4b:
        val r6: JourneyFlowVersionResponse = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse) r6     // Catch: java.lang.Exception -> L52
        val r5: JourneyFlowData = r5.parse(r6)     // Catch: java.lang.Exception -> L52
        return r5
        L52:
        val r5: JourneyFlowData = com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
        val r6: JourneyFlowType = com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType.UNDEFINED
        r5.<init>(r3, r6)
        return r5
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneyFlowVersion(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getJourneysOldFlow(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: JourneyNetworking$getJourneysOldFlow$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: JourneyNetworking$getJourneysOldFlow$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1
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
        val r5: Any = r4.getJourneysV2(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: JourneyResponse = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneysOldFlow(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getJourneysNewFlow(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: JourneyNetworking$getJourneysNewFlow$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: JourneyNetworking$getJourneysNewFlow$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1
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
        val r5: Any = r4.getJourneysV4(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: JourneyResponseV4 = (com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneysNewFlow(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getJourneysNewFlow(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2
        if (r0 == 0) goto L14
        r0 = r6
        val r0: JourneyNetworking$getJourneysNewFlow$2 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: JourneyNetworking$getJourneysNewFlow$2 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2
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
        val r6: Any = r4.getJourneysV4(r5, r0)     // Catch: java.lang.Exception -> L47
        if (r6 != r1) goto L44
        return r1
        L44:
        val r6: JourneyResponseV4 = (com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4) r6     // Catch: java.lang.Exception -> L47
        return r6
        L47:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneysNewFlow(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun startStreakChallenge(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: JourneyNetworking$startStreakChallenge$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: JourneyNetworking$startStreakChallenge$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1
        r0.<init>(r4, r5)
        L19:
        val r5: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L32
        if (r2 != r3) goto L2a
        kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
        goto L40
        L2a:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L32:
        kotlin.ResultKt.throwOnFailure(r5)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L40
        r0.label = r3     // Catch: java.lang.Exception -> L40
        val r4: Any = r4.startStreakChallenge(r0)     // Catch: java.lang.Exception -> L40
        if (r4 != r1) goto L40
        return r1
        L40:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.startStreakChallenge(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun checkCourseIsCompleted(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: JourneyNetworking$checkCourseIsCompleted$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: JourneyNetworking$checkCourseIsCompleted$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.checkCourseIsCompleted(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun checkJourneyUpdates(r5: Int, r6: String, r7: String): Any {
        /*
        r4 = this
        val r0: Boolean = r8 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1
        if (r0 == 0) goto L14
        r0 = r8
        val r0: JourneyNetworking$checkJourneyUpdates$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r8: Int = r0.label
        val r8: Int = r8 - r2
        r0.label = r8
        goto L19
        L14:
        val r0: JourneyNetworking$checkJourneyUpdates$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1
        r0.<init>(r4, r8)
        L19:
        val r8: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L3c
        if (r2 != r3) goto L34
        val r4: Int = r0.I$0
        val r4: Any = r0.L$1
        val r4: String = (java.lang.String) r4
        val r4: Any = r0.L$0
        val r4: String = (java.lang.String) r4
        kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L5b
        goto L58
        L34:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L3c:
        kotlin.ResultKt.throwOnFailure(r8)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L5b
        val r8: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L5b
        r0.L$0 = r8     // Catch: java.lang.Exception -> L5b
        val r8: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L5b
        r0.L$1 = r8     // Catch: java.lang.Exception -> L5b
        r0.I$0 = r5     // Catch: java.lang.Exception -> L5b
        r0.label = r3     // Catch: java.lang.Exception -> L5b
        val r8: Any = r4.checkJourneyUpdates(r5, r6, r7, r0)     // Catch: java.lang.Exception -> L5b
        if (r8 != r1) goto L58
        return r1
        L58:
        val r8: JourneyUpdates = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates) r8     // Catch: java.lang.Exception -> L5b
        return r8
        L5b:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.checkJourneyUpdates(int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendJourneyItemFeedback(r5: JourneyItemFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: JourneyNetworking$sendJourneyItemFeedback$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: JourneyNetworking$sendJourneyItemFeedback$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: JourneyItemFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4e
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
        val r4: Any = r4.sendJourneyItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4e
        return r1
        L4a:
        r4 = move-exception
        r4.printStackTrace()
        L4e:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.sendJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendNewJourneyItemFeedback(r5: NewJourneyItemFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: JourneyNetworking$sendNewJourneyItemFeedback$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: JourneyNetworking$sendNewJourneyItemFeedback$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: NewJourneyItemFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4e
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
        val r4: Any = r4.sendNewJourneyItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4e
        return r1
        L4a:
        r4 = move-exception
        r4.printStackTrace()
        L4e:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.sendNewJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveJourneyWordsState(r5: Int, r6: JourneyWordsProgressRequest): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: JourneyNetworking$saveJourneyWordsState$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: JourneyNetworking$saveJourneyWordsState$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.saveJourneyWordsState(int, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveJourneyV3ItemProgress(r5: Int, r6: Boolean): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: JourneyNetworking$saveJourneyV3ItemProgress$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: JourneyNetworking$saveJourneyV3ItemProgress$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1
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
        val r7: JourneyItemProgressRequest = com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest     // Catch: java.lang.Exception -> L50
        r7.<init>(r5, r6)     // Catch: java.lang.Exception -> L50
        r0.I$0 = r5     // Catch: java.lang.Exception -> L50
        r0.Z$0 = r6     // Catch: java.lang.Exception -> L50
        r0.label = r3     // Catch: java.lang.Exception -> L50
        val r7: Any = r4.saveJourneyV3ItemProgress(r7, r0)     // Catch: java.lang.Exception -> L50
        if (r7 != r1) goto L4d
        return r1
        L4d:
        val r7: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L50
        return r7
        L50:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.saveJourneyV3ItemProgress(int, boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveJourneyItemType(r5: JourneyItemTypeData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: JourneyNetworking$saveJourneyItemType$1 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: JourneyNetworking$saveJourneyItemType$1 = com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: JourneyItemTypeData = (com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData) r4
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
        val r6: Any = r4.saveJourneyItemType(r5, r0)     // Catch: java.lang.Exception -> L4d
        if (r6 != r1) goto L4a
        return r1
        L4a:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L4d
        return r6
        L4d:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.saveJourneyItemType(com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
