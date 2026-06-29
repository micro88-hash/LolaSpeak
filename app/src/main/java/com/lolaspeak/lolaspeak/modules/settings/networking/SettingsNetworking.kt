package com.lolaspeak.lolaspeak.modules.settings.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class SettingsNetworking : SettingsNetworkingInput {
    private var xi: ,
    fun SettingsNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun deleteAccount(): Any {
        /*
        r4 = this
        val r0: Boolean = r5 instanceof com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1
        if (r0 == 0) goto L14
        r0 = r5
        val r0: SettingsNetworking$deleteAccount$1 = (com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r5: Int = r0.label
        val r5: Int = r5 - r2
        r0.label = r5
        goto L19
        L14:
        val r0: SettingsNetworking$deleteAccount$1 = com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1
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
        val r4: Any = r4.deleteAccount(r0)     // Catch: java.lang.Exception -> L40
        if (r4 != r1) goto L40
        return r1
        L40:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking.deleteAccount(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun saveNotifications(r5: Boolean, r6: String): Any {
        /*
        r4 = this
        val r0: Boolean = r7 instanceof com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1
        if (r0 == 0) goto L14
        r0 = r7
        val r0: SettingsNetworking$saveNotifications$1 = (com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r7: Int = r0.label
        val r7: Int = r7 - r2
        r0.label = r7
        goto L19
        L14:
        val r0: SettingsNetworking$saveNotifications$1 = com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking.saveNotifications(boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
