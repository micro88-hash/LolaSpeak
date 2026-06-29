package com.lolaspeak.lolaspeak.modules.practice.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PracticeNetworking.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/practice/networking/PracticeNetworking;", "Lcom/lolaspeak/lolaspeak/modules/practice/networking/PracticeNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getData", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeData;", "episodeId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unitId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pushPhraseProgress", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationProgressRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEpisodesProgress", "Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/practice/EpisodeProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PracticeNetworking implements PracticeNetworkingInput {
    private final NetworkApiService apiService;

    public PracticeNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getData(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$1 r0 = (com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$1 r0 = new com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$1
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
            java.lang.Object r6 = r4.getEpisode(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData r6 = (com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking.getData(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getData(int r5, int r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$3
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$3 r0 = (com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$3 r0 = new com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$getData$3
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
            java.lang.Object r7 = r4.getEpisodeFromJourney(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
            if (r7 != r1) goto L48
            return r1
        L48:
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData r7 = (com.lolaspeak.lolaspeak.networking.model.practice.EpisodeData) r7     // Catch: java.lang.Exception -> L4b
            return r7
        L4b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking.getData(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        android.util.Log.d("mtag", "pushPhraseProgress " + r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object pushPhraseProgress(com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$pushPhraseProgress$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$pushPhraseProgress$1 r0 = (com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$pushPhraseProgress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$pushPhraseProgress$1 r0 = new com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$pushPhraseProgress$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
            goto L5f
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L4a
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
            r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
            r0.label = r3     // Catch: java.lang.Exception -> L4a
            java.lang.Object r4 = r4.savePhraseProgress(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L5f
            return r1
        L4a:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "pushPhraseProgress "
            r5.<init>(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "mtag"
            android.util.Log.d(r5, r4)
        L5f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking.pushPhraseProgress(com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgressRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        android.util.Log.d("mtag", "saveEpisodesProgress " + r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveEpisodesProgress(com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$saveEpisodesProgress$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$saveEpisodesProgress$1 r0 = (com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$saveEpisodesProgress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$saveEpisodesProgress$1 r0 = new com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking$saveEpisodesProgress$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest r4 = (com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
            goto L5f
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L4a
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
            r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
            r0.label = r3     // Catch: java.lang.Exception -> L4a
            java.lang.Object r4 = r4.saveEpisodesProgress(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L5f
            return r1
        L4a:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "saveEpisodesProgress "
            r5.<init>(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "mtag"
            android.util.Log.d(r5, r4)
        L5f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.practice.networking.PracticeNetworking.saveEpisodesProgress(com.lolaspeak.lolaspeak.networking.model.practice.EpisodeProgressRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
