package com.lolaspeak.lolaspeak.modules.firstlaunch.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class FirstLaunchNetworking : FirstLaunchNetworkingInput {
    private var k: ,
    fun FirstLaunchNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun getData(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getData$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: FirstLaunchNetworking$getData$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getData$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: FirstLaunchNetworking$getData$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getData$1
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
        val r5: Any = r4.getFirstLaunchData(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: FirstLaunchResponse = (com.lolaspeak.lolaspeak.networking.model.firstlaunch.FirstLaunchResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.getData(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getFirstLaunchHows(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getFirstLaunchHows$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: FirstLaunchNetworking$getFirstLaunchHows$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getFirstLaunchHows$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: FirstLaunchNetworking$getFirstLaunchHows$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getFirstLaunchHows$1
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
        val r5: Any = r4.getFirstLaunchHows(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: HowsResponse = (com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.getFirstLaunchHows(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getFirstLaunchWhys(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getFirstLaunchWhys$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: FirstLaunchNetworking$getFirstLaunchWhys$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getFirstLaunchWhys$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: FirstLaunchNetworking$getFirstLaunchWhys$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getFirstLaunchWhys$1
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
        val r5: Any = r4.getFirstLaunchWhys(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: WhysResponse = (com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.getFirstLaunchWhys(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getStruggles(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getStruggles$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: FirstLaunchNetworking$getStruggles$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getStruggles$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: FirstLaunchNetworking$getStruggles$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getStruggles$1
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
        val r5: Any = r4.getStruggles(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: StruggleResponse = (com.lolaspeak.lolaspeak.networking.model.firstlaunch.StruggleResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.getStruggles(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun getHowDidYouFindAndAge(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getHowDidYouFindAndAge$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: FirstLaunchNetworking$getHowDidYouFindAndAge$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getHowDidYouFindAndAge$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: FirstLaunchNetworking$getHowDidYouFindAndAge$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$getHowDidYouFindAndAge$1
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
        val r5: Any = r4.getHowDidYouFindAndAge(r0)     // Catch: java.lang.Exception -> L43
        if (r5 != r1) goto L40
        return r1
        L40:
        val r5: HowDidYouFindAndAgeResponse = (com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindAndAgeResponse) r5     // Catch: java.lang.Exception -> L43
        return r5
        L43:
        r4 = 0
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.getHowDidYouFindAndAge(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveUsername(r5: String): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUsername$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveUsername$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUsername$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveUsername$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUsername$1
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
        val r6: UsernameRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.UsernameRequest     // Catch: java.lang.Exception -> L4f
        r6.<init>(r5)     // Catch: java.lang.Exception -> L4f
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4f
        r0.L$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.saveUsername(r6, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveUsername(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveNotifications(r5: Boolean, r6: String): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveNotifications$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: FirstLaunchNetworking$saveNotifications$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveNotifications$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveNotifications$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveNotifications$1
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
        val r4: String = (java.lang.String) r4
        kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L53
        goto L53
        L30:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L38:
        kotlin.ResultKt.throwOnFailure(r7)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L53
        val r7: NotificationRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest     // Catch: java.lang.Exception -> L53
        r7.<init>(r5, r6)     // Catch: java.lang.Exception -> L53
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L53
        r0.L$0 = r6     // Catch: java.lang.Exception -> L53
        r0.Z$0 = r5     // Catch: java.lang.Exception -> L53
        r0.label = r3     // Catch: java.lang.Exception -> L53
        val r4: Any = r4.saveNotifications(r7, r0)     // Catch: java.lang.Exception -> L53
        if (r4 != r1) goto L53
        return r1
        L53:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveNotifications(boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveUsersLevel(r5: String): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUsersLevel$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveUsersLevel$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUsersLevel$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveUsersLevel$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUsersLevel$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveUsersLevel(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveFavoriteTopics(r5: List<Integer>): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFavoriteTopics$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveFavoriteTopics$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFavoriteTopics$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveFavoriteTopics$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFavoriteTopics$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: List = (java.util.List) r4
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
        val r6: TopicsRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.TopicsRequest     // Catch: java.lang.Exception -> L4f
        r6.<init>(r5)     // Catch: java.lang.Exception -> L4f
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4f
        r0.L$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.saveFavoriteTopics(r6, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveFavoriteTopics(java.util.List, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun savePracticeGoal(r5: String): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$savePracticeGoal$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$savePracticeGoal$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$savePracticeGoal$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$savePracticeGoal$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$savePracticeGoal$1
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
        val r6: PracticeGoalRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.PracticeGoalRequest     // Catch: java.lang.Exception -> L4f
        r6.<init>(r5)     // Catch: java.lang.Exception -> L4f
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4f
        r0.L$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.savePracticeGoal(r6, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.savePracticeGoal(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveUserStruggles(r5: List<Integer>): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUserStruggles$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveUserStruggles$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUserStruggles$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveUserStruggles$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveUserStruggles$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: List = (java.util.List) r4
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
        val r6: StrugglesRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.StrugglesRequest     // Catch: java.lang.Exception -> L4f
        r6.<init>(r5)     // Catch: java.lang.Exception -> L4f
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4f
        r0.L$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.saveUserStruggles(r6, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveUserStruggles(java.util.List, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveFirstLaunchHows(r5: List<Integer>): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFirstLaunchHows$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveFirstLaunchHows$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFirstLaunchHows$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveFirstLaunchHows$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFirstLaunchHows$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: List = (java.util.List) r4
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
        val r6: HowsRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowsRequest     // Catch: java.lang.Exception -> L4f
        r6.<init>(r5)     // Catch: java.lang.Exception -> L4f
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4f
        r0.L$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.saveFirstLaunchHows(r6, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveFirstLaunchHows(java.util.List, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveFirstLaunchWhys(r5: List<Integer>): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFirstLaunchWhys$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveFirstLaunchWhys$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFirstLaunchWhys$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveFirstLaunchWhys$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveFirstLaunchWhys$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: List = (java.util.List) r4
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
        val r6: WhysRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.WhysRequest     // Catch: java.lang.Exception -> L4f
        r6.<init>(r5)     // Catch: java.lang.Exception -> L4f
        val r5: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4f
        r0.L$0 = r5     // Catch: java.lang.Exception -> L4f
        r0.label = r3     // Catch: java.lang.Exception -> L4f
        val r4: Any = r4.saveFirstLaunchWhys(r6, r0)     // Catch: java.lang.Exception -> L4f
        if (r4 != r1) goto L4f
        return r1
        L4f:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveFirstLaunchWhys(java.util.List, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveHowYouFind(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveHowYouFind$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveHowYouFind$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveHowYouFind$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveHowYouFind$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveHowYouFind$1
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
        val r6: HowDidYouFindRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.HowDidYouFindRequest     // Catch: java.lang.Exception -> L49
        r6.<init>(r5)     // Catch: java.lang.Exception -> L49
        r0.I$0 = r5     // Catch: java.lang.Exception -> L49
        r0.label = r3     // Catch: java.lang.Exception -> L49
        val r4: Any = r4.saveHowDidYouFind(r6, r0)     // Catch: java.lang.Exception -> L49
        if (r4 != r1) goto L49
        return r1
        L49:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveHowYouFind(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveAge(r5: Int): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveAge$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FirstLaunchNetworking$saveAge$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveAge$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FirstLaunchNetworking$saveAge$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveAge$1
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
        val r6: AgeRequest = com.lolaspeak.lolaspeak.networking.model.firstlaunch.AgeRequest     // Catch: java.lang.Exception -> L49
        r6.<init>(r5)     // Catch: java.lang.Exception -> L49
        r0.I$0 = r5     // Catch: java.lang.Exception -> L49
        r0.label = r3     // Catch: java.lang.Exception -> L49
        val r4: Any = r4.saveAge(r6, r0)     // Catch: java.lang.Exception -> L49
        if (r4 != r1) goto L49
        return r1
        L49:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveAge(int, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveOnboardingFinished(r7: String): Any {
        /*
        r6 = this
        val r0: String = "saveOnboardingFinished sent, id: "
        val r1: Boolean = r8 instanceof com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveOnboardingFinished$1
        if (r1 == 0) goto L16
        r1 = r8
        val r1: FirstLaunchNetworking$saveOnboardingFinished$1 = (com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveOnboardingFinished$1) r1
        val r2: Int = r1.label
        r3 = -2147483648(0xffffffff80000000, float:-0.0)
        r2 = r2 & r3
        if (r2 == 0) goto L16
        val r8: Int = r1.label
        val r8: Int = r8 - r3
        r1.label = r8
        goto L1b
        L16:
        val r1: FirstLaunchNetworking$saveOnboardingFinished$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking$saveOnboardingFinished$1
        r1.<init>(r6, r8)
        L1b:
        val r8: Any = r1.result
        val r2: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r3: Int = r1.label
        val r4: String = ">>>>>"
        r5 = 1
        if (r3 == 0) goto L3b
        if (r3 != r5) goto L33
        val r6: Any = r1.L$0
        r7 = r6
        val r7: String = (java.lang.String) r7
        kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L6c
        goto L4b
        L33:
        val r6: IllegalStateException = java.lang.IllegalStateException
        val r7: String = "call to 'resume' before 'invoke' with coroutine"
        r6.<init>(r7)
        throw r6
        L3b:
        kotlin.ResultKt.throwOnFailure(r8)
        val r6: NetworkApiService = r6.apiService     // Catch: java.lang.Exception -> L6c
        r1.L$0 = r7     // Catch: java.lang.Exception -> L6c
        r1.label = r5     // Catch: java.lang.Exception -> L6c
        val r8: Any = r6.saveOnboardingFinished(r1)     // Catch: java.lang.Exception -> L6c
        if (r8 != r2) goto L4b
        return r2
        L4b:
        val r8: OkResponse = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r8     // Catch: java.lang.Exception -> L6c
        val r6: Boolean = r8.getOk()     // Catch: java.lang.Exception -> L6c
        val r1: StringBuilder = java.lang.StringBuilder     // Catch: java.lang.Exception -> L6c
        r1.<init>(r0)     // Catch: java.lang.Exception -> L6c
        val r0: StringBuilder = r1.append(r7)     // Catch: java.lang.Exception -> L6c
        val r1: String = ", ok: "
        val r0: StringBuilder = r0.append(r1)     // Catch: java.lang.Exception -> L6c
        val r6: StringBuilder = r0.append(r6)     // Catch: java.lang.Exception -> L6c
        val r6: String = r6.toString()     // Catch: java.lang.Exception -> L6c
        android.util.Log.d(r4, r6)     // Catch: java.lang.Exception -> L6c
        return r8
        L6c:
        r6 = move-exception
        val r8: String = r6.getMessage()
        val r0: StringBuilder = java.lang.StringBuilder
        val r1: String = "saveOnboardingFinished failed, id: "
        r0.<init>(r1)
        val r7: StringBuilder = r0.append(r7)
        val r0: String = ", exception: "
        val r7: StringBuilder = r7.append(r0)
        val r7: StringBuilder = r7.append(r8)
        val r7: String = r7.toString()
        android.util.Log.d(r4, r7)
        r6.printStackTrace()
        r6 = 0
        return r6
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.networking.FirstLaunchNetworking.saveOnboardingFinished(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
