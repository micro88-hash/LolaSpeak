package com.lolaspeak.lolaspeak.modules.studybuddy.networking

import com.facebook.login.LoginLogger
import com.lolaspeak.lolaspeak.networking.NetworkApiService
class StudyBuddyNetworking : StudyBuddyNetworkingInput {
    private var xi: ,
    fun StudyBuddyNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getStudyBuddyData(r5: Boolean): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: StudyBuddyNetworking$getStudyBuddyData$1 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: StudyBuddyNetworking$getStudyBuddyData$1 = com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Int = r0.I$0
        val r4: Boolean = r0.Z$0
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4b
        goto L48
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4b
        r0.Z$0 = r5     // Catch: java.lang.Exception -> L4b
        r0.I$0 = r5     // Catch: java.lang.Exception -> L4b
        r0.label = r3     // Catch: java.lang.Exception -> L4b
        val r6: Any = r4.getStudyBuddyData(r5, r0)     // Catch: java.lang.Exception -> L4b
        if (r6 != r1) goto L48
        return r1
        L48:
        val r6: StudyBuddyDataResponse = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse) r6     // Catch: java.lang.Exception -> L4b
        return r6
        L4b:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyData(boolean, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getStudyBuddyVoiceOvers(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: StudyBuddyNetworking$getStudyBuddyVoiceOvers$1 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: StudyBuddyNetworking$getStudyBuddyVoiceOvers$1 = com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1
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
        val r5: Any = r4.getStudyBuddyVoiceOvers(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: StudyBuddyVoiceOversResponse = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyVoiceOvers(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveStudyBuddyPhraseStatistics(r5: Int, r6: Boolean, r7: Boolean, r8: Integer): Any {
        /*
        r4 = this
        val r0: Boolean = r9 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1
        if (r0 == 0) goto L14
        r0 = r9
        val r0: StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r9: Int = r0.label
        val r9: Int = r9 - r2
        r0.label = r9
        goto L19
        L14:
        val r0: StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1 = com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1
        r0.<init>(r4, r9)
        L19:
        val r9: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L3c
        if (r2 != r3) goto L34
        val r4: Boolean = r0.Z$1
        val r4: Boolean = r0.Z$0
        val r4: Int = r0.I$0
        val r4: Any = r0.L$0
        val r4: Integer = (java.lang.Integer) r4
        kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L62
        goto L62
        L34:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L3c:
        kotlin.ResultKt.throwOnFailure(r9)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L62
        val r9: StudyBuddyPhraseStatisticsRequest = com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhraseStatisticsRequest     // Catch: java.lang.Exception -> L62
        if (r6 == 0) goto L48
        val r2: String = "skip"
        goto L4a
        L48:
        val r2: String = "practice"
        L4a:
        r9.<init>(r5, r2, r7, r8)     // Catch: java.lang.Exception -> L62
        val r8: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> L62
        r0.L$0 = r8     // Catch: java.lang.Exception -> L62
        r0.I$0 = r5     // Catch: java.lang.Exception -> L62
        r0.Z$0 = r6     // Catch: java.lang.Exception -> L62
        r0.Z$1 = r7     // Catch: java.lang.Exception -> L62
        r0.label = r3     // Catch: java.lang.Exception -> L62
        val r4: Any = r4.saveStudyBuddyPhraseStatistics(r9, r0)     // Catch: java.lang.Exception -> L62
        if (r4 != r1) goto L62
        return r1
        L62:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.saveStudyBuddyPhraseStatistics(int, boolean, boolean, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getStudyBuddyIsAvailable(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: StudyBuddyNetworking$getStudyBuddyIsAvailable$1 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: StudyBuddyNetworking$getStudyBuddyIsAvailable$1 = com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1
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
        val r5: Any = r4.getStudyBuddyIsAvailable(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: StudyBuddyIsAvailableResponse = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyIsAvailable(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun notifyStudyBuddyFinished(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: StudyBuddyNetworking$notifyStudyBuddyFinished$1 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: StudyBuddyNetworking$notifyStudyBuddyFinished$1 = com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1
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
        val r4: Any = r4.notifyStudyBuddyFinished(r0)     // Catch: java.lang.Exception -> L40
        if (r4 != r1) goto L40
        return r1
        L40:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.notifyStudyBuddyFinished(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getStudyBuddyLanguages(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: StudyBuddyNetworking$getStudyBuddyLanguages$1 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: StudyBuddyNetworking$getStudyBuddyLanguages$1 = com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1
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
        val r5: Any = r4.getStudyBuddyLanguages(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: SupportedLanguagesResponse = (com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyLanguages(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
