package com.lolaspeak.lolaspeak.modules.englishlevel.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class EnglishLevelNetworking : EnglishLevelNetworkingInput {
    private var xi: ,
    fun EnglishLevelNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getUsersLevel(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking$getUsersLevel$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: EnglishLevelNetworking$getUsersLevel$1 = (com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking$getUsersLevel$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: EnglishLevelNetworking$getUsersLevel$1 = com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking$getUsersLevel$1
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
        val r5: Any = r4.getUsersLevel(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: UsersLevelResponse = (com.lolaspeak.lolaspeak.networking.model.users.UsersLevelResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking.getUsersLevel(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveUsersLevel(r5: String): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking$saveUsersLevel$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: EnglishLevelNetworking$saveUsersLevel$1 = (com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking$saveUsersLevel$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: EnglishLevelNetworking$saveUsersLevel$1 = com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking$saveUsersLevel$1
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
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4f
        goto L4f
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4f
        val r6: UsersLevelRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsersLevelRequest     // Catch: java.lang.Exception -> L4f
        r6.<init>(r5)     // Catch: java.lang.Exception -> L4f
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4f
        r0.L$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.saveUsersLevel(r6, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.englishlevel.networking.EnglishLevelNetworking.saveUsersLevel(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
