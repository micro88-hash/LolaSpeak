package com.lolaspeak.lolaspeak.modules.grammarspeaking.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingNetworking.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\fJ \u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/networking/GrammarSpeakingNetworking;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/networking/GrammarSpeakingNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingResponse;", "id", "", "programId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "postGrammarSpeakingProgress", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressResponse;", "taskId", "request", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putGrammarSpeakingCompare", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareResponse;", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingCompareRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGrammarHistory", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingNetworking implements GrammarSpeakingNetworkingInput {
    private final NetworkApiService apiService;

    public GrammarSpeakingNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getGrammarSpeaking(int r5, int r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$1 r0 = (com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$1 r0 = new com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            int r4 = r0.I$1
            int r4 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L4b
            goto L48
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L4b
            r0.I$0 = r5     // Catch: java.lang.Exception -> L4b
            r0.I$1 = r6     // Catch: java.lang.Exception -> L4b
            r0.label = r3     // Catch: java.lang.Exception -> L4b
            java.lang.Object r7 = r4.getGrammarSpeaking(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
            if (r7 != r1) goto L48
            return r1
        L48:
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse r7 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse) r7     // Catch: java.lang.Exception -> L4b
            return r7
        L4b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking.getGrammarSpeaking(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getGrammarSpeaking(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$3
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$3 r0 = (com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$3 r0 = new com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$getGrammarSpeaking$3
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            int r4 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L47
            goto L44
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L47
            r0.I$0 = r5     // Catch: java.lang.Exception -> L47
            r0.label = r3     // Catch: java.lang.Exception -> L47
            java.lang.Object r6 = r4.getGrammarSpeaking(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse r6 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking.getGrammarSpeaking(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteGrammarSpeaking(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$deleteGrammarSpeaking$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$deleteGrammarSpeaking$1 r0 = (com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$deleteGrammarSpeaking$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$deleteGrammarSpeaking$1 r0 = new com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$deleteGrammarSpeaking$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            int r4 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L47
            goto L44
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L47
            r0.I$0 = r5     // Catch: java.lang.Exception -> L47
            r0.label = r3     // Catch: java.lang.Exception -> L47
            java.lang.Object r6 = r4.deleteGrammarSpeaking(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking.deleteGrammarSpeaking(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object postGrammarSpeakingProgress(int r5, com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarSpeakingProgress$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarSpeakingProgress$1 r0 = (com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarSpeakingProgress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarSpeakingProgress$1 r0 = new com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarSpeakingProgress$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r4 = r0.I$0
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest r4 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L51
            goto L4e
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L51
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L51
            r0.L$0 = r7     // Catch: java.lang.Exception -> L51
            r0.I$0 = r5     // Catch: java.lang.Exception -> L51
            r0.label = r3     // Catch: java.lang.Exception -> L51
            java.lang.Object r7 = r4.postGrammarSpeakingProgress(r5, r6, r0)     // Catch: java.lang.Exception -> L51
            if (r7 != r1) goto L4e
            return r1
        L4e:
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse r7 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse) r7     // Catch: java.lang.Exception -> L51
            return r7
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking.postGrammarSpeakingProgress(int, com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object putGrammarSpeakingCompare(int r5, com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$putGrammarSpeakingCompare$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$putGrammarSpeakingCompare$1 r0 = (com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$putGrammarSpeakingCompare$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$putGrammarSpeakingCompare$1 r0 = new com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$putGrammarSpeakingCompare$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r4 = r0.I$0
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest r4 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L51
            goto L4e
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L51
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L51
            r0.L$0 = r7     // Catch: java.lang.Exception -> L51
            r0.I$0 = r5     // Catch: java.lang.Exception -> L51
            r0.label = r3     // Catch: java.lang.Exception -> L51
            java.lang.Object r7 = r4.putGrammarSpeakingCompare(r5, r6, r0)     // Catch: java.lang.Exception -> L51
            if (r7 != r1) goto L4e
            return r1
        L4e:
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse r7 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse) r7     // Catch: java.lang.Exception -> L51
            return r7
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking.putGrammarSpeakingCompare(int, com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object postGrammarHistory(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarHistory$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarHistory$1 r0 = (com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarHistory$1 r0 = new com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking$postGrammarHistory$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest r4 = (com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4d
            goto L4a
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L4d
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4d
            r0.L$0 = r6     // Catch: java.lang.Exception -> L4d
            r0.label = r3     // Catch: java.lang.Exception -> L4d
            java.lang.Object r6 = r4.postGrammarHistory(r5, r0)     // Catch: java.lang.Exception -> L4d
            if (r6 != r1) goto L4a
            return r1
        L4a:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L4d
            return r6
        L4d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.grammarspeaking.networking.GrammarSpeakingNetworking.postGrammarHistory(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
