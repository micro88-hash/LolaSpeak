package com.lolaspeak.lolaspeak.modules.settings.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsNetworking.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/networking/SettingsNetworking;", "Lcom/lolaspeak/lolaspeak/modules/settings/networking/SettingsNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "deleteAccount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveNotifications", "enabled", "", "time", "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsNetworking implements SettingsNetworkingInput {
    private final NetworkApiService apiService;

    public SettingsNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteAccount(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1 r0 = (com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1 r0 = new com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$deleteAccount$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L40
            r0.label = r3     // Catch: java.lang.Exception -> L40
            java.lang.Object r4 = r4.deleteAccount(r0)     // Catch: java.lang.Exception -> L40
            if (r4 != r1) goto L40
            return r1
        L40:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking.deleteAccount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveNotifications(boolean r5, java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1 r0 = (com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1 r0 = new com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking$saveNotifications$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            boolean r4 = r0.Z$0
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L53
            goto L53
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L53
            com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest r7 = new com.lolaspeak.lolaspeak.networking.model.firstlaunch.NotificationRequest     // Catch: java.lang.Exception -> L53
            r7.<init>(r5, r6)     // Catch: java.lang.Exception -> L53
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L53
            r0.L$0 = r6     // Catch: java.lang.Exception -> L53
            r0.Z$0 = r5     // Catch: java.lang.Exception -> L53
            r0.label = r3     // Catch: java.lang.Exception -> L53
            java.lang.Object r4 = r4.saveNotifications(r7, r0)     // Catch: java.lang.Exception -> L53
            if (r4 != r1) goto L53
            return r1
        L53:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.settings.networking.SettingsNetworking.saveNotifications(boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
