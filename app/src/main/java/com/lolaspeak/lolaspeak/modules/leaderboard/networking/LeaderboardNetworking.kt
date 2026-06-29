package com.lolaspeak.lolaspeak.modules.leaderboard.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import io.sentry.protocol.User
class LeaderboardNetworking : LeaderboardNetworkingInput {
    private var xi: ,
    fun LeaderboardNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getLeaderboard(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$getLeaderboard$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LeaderboardNetworking$getLeaderboard$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$getLeaderboard$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LeaderboardNetworking$getLeaderboard$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$getLeaderboard$1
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
        val r5: Any = r4.getLeaderboard(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: LeaderboardResponse = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.getLeaderboard(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getLeaderboardMyXp(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$getLeaderboardMyXp$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LeaderboardNetworking$getLeaderboardMyXp$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$getLeaderboardMyXp$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LeaderboardNetworking$getLeaderboardMyXp$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$getLeaderboardMyXp$1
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
        val r5: Any = r4.getLeaderboardMyXp(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: LeaderboardMyXpResponse = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.getLeaderboardMyXp(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun generateLeaderboardAvatar(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$generateLeaderboardAvatar$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LeaderboardNetworking$generateLeaderboardAvatar$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$generateLeaderboardAvatar$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LeaderboardNetworking$generateLeaderboardAvatar$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$generateLeaderboardAvatar$1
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
        val r5: Any = r4.generateLeaderboardAvatar(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: LeaderboardAvatarResponse = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.generateLeaderboardAvatar(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun generateLeaderboardUsername(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$generateLeaderboardUsername$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LeaderboardNetworking$generateLeaderboardUsername$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$generateLeaderboardUsername$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LeaderboardNetworking$generateLeaderboardUsername$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$generateLeaderboardUsername$1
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
        val r5: Any = r4.generateLeaderboardUsername(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: LeaderboardUsernameResponse = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.generateLeaderboardUsername(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveLeaderboardAvatar(r5: String): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$saveLeaderboardAvatar$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: LeaderboardNetworking$saveLeaderboardAvatar$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$saveLeaderboardAvatar$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: LeaderboardNetworking$saveLeaderboardAvatar$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$saveLeaderboardAvatar$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: String = (java.lang.String) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L52
        goto L4f
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L52
        val r6: LeaderboardAvatarRequest = com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardAvatarRequest     // Catch: java.lang.Exception -> L52
        r6.<init>(r5)     // Catch: java.lang.Exception -> L52
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L52
        r0.L$0 = r5     // Catch: java.lang.Exception -> L52
        r0.label = r3     // Catch: java.lang.Exception -> L52
        val r6: Any = r4.saveLeaderboardAvatar(r6, r0)     // Catch: java.lang.Exception -> L52
        if (r6 != r1) goto L4f
        return r1
        L4f:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L52
        return r6
        L52:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.saveLeaderboardAvatar(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveLeaderboardUsername(r5: String): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$saveLeaderboardUsername$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: LeaderboardNetworking$saveLeaderboardUsername$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$saveLeaderboardUsername$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: LeaderboardNetworking$saveLeaderboardUsername$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$saveLeaderboardUsername$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: String = (java.lang.String) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L52
        goto L4f
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L52
        val r6: LeaderboardUsernameRequest = com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardUsernameRequest     // Catch: java.lang.Exception -> L52
        r6.<init>(r5)     // Catch: java.lang.Exception -> L52
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L52
        r0.L$0 = r5     // Catch: java.lang.Exception -> L52
        r0.label = r3     // Catch: java.lang.Exception -> L52
        val r6: Any = r4.saveLeaderboardUsername(r6, r0)     // Catch: java.lang.Exception -> L52
        if (r6 != r1) goto L4f
        return r1
        L4f:
        val r6: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L52
        return r6
        L52:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.saveLeaderboardUsername(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun startLeaderboardCompetition(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$startLeaderboardCompetition$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LeaderboardNetworking$startLeaderboardCompetition$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$startLeaderboardCompetition$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LeaderboardNetworking$startLeaderboardCompetition$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$startLeaderboardCompetition$1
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
        val r5: Any = r4.startLeaderboardCompetition(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.startLeaderboardCompetition(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun checkLeaderboardResult(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$checkLeaderboardResult$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LeaderboardNetworking$checkLeaderboardResult$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$checkLeaderboardResult$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LeaderboardNetworking$checkLeaderboardResult$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$checkLeaderboardResult$1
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
        val r5: Any = r4.checkLeaderboardResult(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: LeaderboardResultResponse = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardResultResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.checkLeaderboardResult(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun notifyLeaderboardResultSeen(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$notifyLeaderboardResultSeen$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: LeaderboardNetworking$notifyLeaderboardResultSeen$1 = (com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$notifyLeaderboardResultSeen$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: LeaderboardNetworking$notifyLeaderboardResultSeen$1 = com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking$notifyLeaderboardResultSeen$1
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
        val r5: Any = r4.notifyLeaderboardResultSeen(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworking.notifyLeaderboardResultSeen(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
