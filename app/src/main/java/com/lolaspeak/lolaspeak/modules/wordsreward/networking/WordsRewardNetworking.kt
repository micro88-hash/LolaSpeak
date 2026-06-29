package com.lolaspeak.lolaspeak.modules.wordsreward.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsRewardNetworking.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/networking/WordsRewardNetworking;", "Lcom/lolaspeak/lolaspeak/modules/wordsreward/networking/WordsRewardNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "retrieveWordsPracticeStatistics", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeStatisticsResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeStatisticsRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeStatisticsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsRewardNetworking implements WordsRewardNetworkingInput {
    private final NetworkApiService apiService;

    public WordsRewardNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object retrieveWordsPracticeStatistics(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking$retrieveWordsPracticeStatistics$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking$retrieveWordsPracticeStatistics$1 r0 = (com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking$retrieveWordsPracticeStatistics$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking$retrieveWordsPracticeStatistics$1 r0 = new com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking$retrieveWordsPracticeStatistics$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest r4 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest) r4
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
            java.lang.Object r6 = r4.retrieveWordsPracticeStatistics(r5, r0)     // Catch: java.lang.Exception -> L4d
            if (r6 != r1) goto L4a
            return r1
        L4a:
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse) r6     // Catch: java.lang.Exception -> L4d
            return r6
        L4d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordsreward.networking.WordsRewardNetworking.retrieveWordsPracticeStatistics(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
