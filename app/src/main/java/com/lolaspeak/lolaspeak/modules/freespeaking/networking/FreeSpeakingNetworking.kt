package com.lolaspeak.lolaspeak.modules.freespeaking.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FreeSpeakingNetworking.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/freespeaking/networking/FreeSpeakingNetworking;", "Lcom/lolaspeak/lolaspeak/modules/freespeaking/networking/FreeSpeakingNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getFreeSpeakingByTopics", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingByTopicsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFreeSpeakingProgram", "Lcom/lolaspeak/lolaspeak/networking/model/speak/FreeSpeakingProgramResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FreeSpeakingNetworking implements FreeSpeakingNetworkingInput {
    private final NetworkApiService apiService;

    public FreeSpeakingNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getFreeSpeakingByTopics(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1 r0 = (com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1 r0 = new com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingByTopics$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L43
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L43
            r0.label = r3     // Catch: java.lang.Exception -> L43
            java.lang.Object r5 = r4.getFreeSpeakingByTopics(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse r5 = (com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingByTopicsResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking.getFreeSpeakingByTopics(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getFreeSpeakingProgram(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1 r0 = (com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1 r0 = new com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking$getFreeSpeakingProgram$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L43
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L43
            r0.label = r3     // Catch: java.lang.Exception -> L43
            java.lang.Object r5 = r4.getFreeSpeakingProgram(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse r5 = (com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.freespeaking.networking.FreeSpeakingNetworking.getFreeSpeakingProgram(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
