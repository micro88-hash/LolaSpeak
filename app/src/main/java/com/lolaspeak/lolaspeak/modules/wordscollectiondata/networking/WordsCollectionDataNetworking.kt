package com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsCollectionDataNetworking.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/networking/WordsCollectionDataNetworking;", "Lcom/lolaspeak/lolaspeak/modules/wordscollectiondata/networking/WordsCollectionDataNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "createWordsUserPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWordsUserPack", "packId", "", "(ILcom/lolaspeak/lolaspeak/networking/model/words/main/WordsUserPackDataRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsCollectionDataNetworking implements WordsCollectionDataNetworkingInput {
    private final NetworkApiService apiService;

    public WordsCollectionDataNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createWordsUserPack(com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$createWordsUserPack$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$createWordsUserPack$1 r0 = (com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$createWordsUserPack$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$createWordsUserPack$1 r0 = new com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$createWordsUserPack$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest r4 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest) r4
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
            java.lang.Object r6 = r4.createWordsUserPack(r5, r0)     // Catch: java.lang.Exception -> L4d
            if (r6 != r1) goto L4a
            return r1
        L4a:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse) r6     // Catch: java.lang.Exception -> L4d
            return r6
        L4d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking.createWordsUserPack(com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateWordsUserPack(int r5, com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$updateWordsUserPack$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$updateWordsUserPack$1 r0 = (com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$updateWordsUserPack$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$updateWordsUserPack$1 r0 = new com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking$updateWordsUserPack$1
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
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest r4 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest) r4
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
            java.lang.Object r7 = r4.updateWordsUserPack(r5, r6, r0)     // Catch: java.lang.Exception -> L51
            if (r7 != r1) goto L4e
            return r1
        L4e:
            com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse r7 = (com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse) r7     // Catch: java.lang.Exception -> L51
            return r7
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordscollectiondata.networking.WordsCollectionDataNetworking.updateWordsUserPack(int, com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
