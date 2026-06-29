package com.lolaspeak.lolaspeak.services.leaderboard

import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.networking.LeaderboardNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpData
import java.lang.ref.WeakReference
class LeaderboardMyXpService : LeaderboardMyXpServiceInput {
    private var xi: ,
    private val activity: WeakReference<LocalizedActivity>
    private val leaderboardNetworking: LeaderboardNetworkingInput
    fun LeaderboardMyXpService(activity: WeakReference<LocalizedActivity>, leaderboardNetworking: LeaderboardNetworkingInput): public {
        activity = activity
        leaderboardNetworking = leaderboardNetworking
    }
    fun getMyXpData(): LeaderboardMyXpData {
        return myXpData
    }
    fun setMyXpData(leaderboardMyXpData: LeaderboardMyXpData): Unit {
        myXpData = leaderboardMyXpData
    }
    override suspend fun checkXpChange(): Any {
        /*
        r12 = this
        val r0: Boolean = r13 instanceof com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1
        if (r0 == 0) goto L14
        r0 = r13
        val r0: LeaderboardMyXpService$checkXpChange$1 = (com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r13: Int = r0.label
        val r13: Int = r13 - r2
        r0.label = r13
        goto L19
        L14:
        val r0: LeaderboardMyXpService$checkXpChange$1 = com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$1
        r0.<init>(r12, r13)
        L19:
        val r13: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 2
        r4 = 1
        if (r2 == 0) goto L4b
        if (r2 == r4) goto L47
        if (r2 != r3) goto L3f
        val r1: Int = r0.I$1
        val r1: Int = r0.I$0
        val r1: Any = r0.L$2
        val r1: Ref$BooleanRef = (kotlin.jvm.internal.Ref.BooleanRef) r1
        val r2: Any = r0.L$1
        val r2: LocalizedActivity = (com.lolaspeak.lolaspeak.components.LocalizedActivity) r2
        val r0: Any = r0.L$0
        val r0: LeaderboardMyXpResponse = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse) r0
        kotlin.ResultKt.throwOnFailure(r13)
        r6 = r12
        goto Lc6
        L3f:
        val r12: IllegalStateException = java.lang.IllegalStateException
        val r13: String = "call to 'resume' before 'invoke' with coroutine"
        r12.<init>(r13)
        throw r12
        L47:
        kotlin.ResultKt.throwOnFailure(r13)
        goto L59
        L4b:
        kotlin.ResultKt.throwOnFailure(r13)
        val r13: LeaderboardNetworkingInput = r12.leaderboardNetworking
        r0.label = r4
        val r13: Any = r13.getLeaderboardMyXp(r0)
        if (r13 != r1) goto L59
        goto Lc3
        L59:
        val r13: LeaderboardMyXpResponse = (com.lolaspeak.lolaspeak.networking.model.leaderboard.LeaderboardMyXpResponse) r13
        val r2: WeakReference<LocalizedActivity> = r12.activity
        val r2: Any = r2.get()
        r9 = r2
        val r9: LocalizedActivity = (com.lolaspeak.lolaspeak.components.LocalizedActivity) r9
        if (r9 == 0) goto Ldb
        if (r13 == 0) goto Ldb
        val r2: Boolean = r13.getAssigned()
        if (r2 != r4) goto Ldb
        val r2: LeaderboardMyXpData = r13.getData()
        if (r2 == 0) goto Ldb
        val r7: Ref$BooleanRef = kotlin.jvm.internal.Ref$BooleanRef
        r7.<init>()
        val r2: LeaderboardMyXpData = r12.getMyXpData()
        if (r2 == 0) goto Lc9
        val r2: LeaderboardMyXpData = r13.getData()
        val r2: Int = r2.getUserXp()
        val r4: LeaderboardMyXpData = r12.getMyXpData()
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        val r4: Int = r4.getUserXp()
        val r10: Int = r2 - r4
        if (r10 <= 0) goto Lc9
        val r2: LeaderboardMyXpData = r13.getData()
        val r8: Int = r2.getUserPosition()
        val r2: MainCoroutineDispatcher = kotlinx.coroutines.Dispatchers.getMain()
        val r2: CoroutineContext = (kotlin.coroutines.CoroutineContext) r2
        val r5: LeaderboardMyXpService$checkXpChange$2 = com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService$checkXpChange$2
        r11 = 0
        r6 = r12
        r5.<init>(r6, r7, r8, r9, r10, r11)
        val r5: Function2 = (kotlin.jvm.functions.Function2) r5
        r0.L$0 = r13
        val r12: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
        r0.L$1 = r12
        r0.L$2 = r7
        r0.I$0 = r10
        r0.I$1 = r8
        r0.label = r3
        val r12: Any = kotlinx.coroutines.withContext(r2, r5, r0)
        if (r12 != r1) goto Lc4
        Lc3:
        return r1
        Lc4:
        r0 = r13
        r1 = r7
        Lc6:
        r13 = r0
        r7 = r1
        goto Lca
        Lc9:
        r6 = r12
        Lca:
        val r12: LeaderboardMyXpData = r6.getMyXpData()
        if (r12 == 0) goto Ld4
        val r12: Boolean = r7.element
        if (r12 == 0) goto Ldb
        Ld4:
        val r12: LeaderboardMyXpData = r13.getData()
        r6.setMyXpData(r12)
        Ldb:
        val r12: Unit = kotlin.Unit
        return r12
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpService.checkXpChange(kotlin.coroutines.Continuation):java.lang.Object")
    }
}
