package com.lolaspeak.lolaspeak.modules.wordstolearn.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsToLearnNetworking.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096@¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworking;", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/networking/WordsToLearnNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getWordsToLearn", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordsToLearnDataResponse;", "useWordFromWidget", "", "model", "Lcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;", "(ZLcom/lolaspeak/lolaspeak/services/analytics/internal_v2/model/NewOldTestVariant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneyWordsToLearn", "itemId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiWordsToLearn", "aiContentId", "saveJourneyWordsState", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSelectedWords", "", "words", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/WordSelectionAnswer;", "prepareBatch", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDailyWordsWidgetData", "Lcom/lolaspeak/lolaspeak/networking/model/words/wordstolearn/DailyWordsWidgetDataResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsToLearnNetworking implements WordsToLearnNetworkingInput {
    private final NetworkApiService apiService;

    public WordsToLearnNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getWordsToLearn(boolean r5, com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1 r0 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1 r0 = new com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getWordsToLearn$1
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
            com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant r4 = (com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant) r4
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L55
            goto L52
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L55
            java.lang.String r7 = r6.toString()     // Catch: java.lang.Exception -> L55
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L55
            r0.L$0 = r6     // Catch: java.lang.Exception -> L55
            r0.Z$0 = r5     // Catch: java.lang.Exception -> L55
            r0.label = r3     // Catch: java.lang.Exception -> L55
            java.lang.Object r7 = r4.getWordsToLearn(r5, r7, r0)     // Catch: java.lang.Exception -> L55
            if (r7 != r1) goto L52
            return r1
        L52:
            com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse r7 = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse) r7     // Catch: java.lang.Exception -> L55
            return r7
        L55:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getWordsToLearn(boolean, com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getJourneyWordsToLearn(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1 r0 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1 r0 = new com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getJourneyWordsToLearn$1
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
            java.lang.Object r6 = r4.getJourneyWordsToLearn(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getJourneyWordsToLearn(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAiWordsToLearn(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1 r0 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1 r0 = new com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getAiWordsToLearn$1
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
            java.lang.Object r6 = r4.getAiWordsList(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getAiWordsToLearn(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveJourneyWordsState(int r5, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1 r0 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1 r0 = new com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveJourneyWordsState$1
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
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest r4 = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest) r4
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
            java.lang.Object r7 = r4.saveJourneyWordsState(r5, r6, r0)     // Catch: java.lang.Exception -> L51
            if (r7 != r1) goto L4e
            return r1
        L4e:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r7 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L51
            return r7
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.saveJourneyWordsState(int, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveSelectedWords(java.util.List<com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordSelectionAnswer> r5, boolean r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1 r0 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1 r0 = new com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$saveSelectedWords$1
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
            java.util.List r4 = (java.util.List) r4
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
            com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest r7 = new com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest     // Catch: java.lang.Exception -> L53
            r7.<init>(r5, r6)     // Catch: java.lang.Exception -> L53
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L53
            r0.L$0 = r5     // Catch: java.lang.Exception -> L53
            r0.Z$0 = r6     // Catch: java.lang.Exception -> L53
            r0.label = r3     // Catch: java.lang.Exception -> L53
            java.lang.Object r4 = r4.saveSelectedWords(r7, r0)     // Catch: java.lang.Exception -> L53
            if (r4 != r1) goto L53
            return r1
        L53:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.saveSelectedWords(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getDailyWordsWidgetData(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1 r0 = (com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1 r0 = new com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking$getDailyWordsWidgetData$1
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
            java.lang.Object r5 = r4.getDailyWordsWidgetData(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse r5 = (com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking.getDailyWordsWidgetData(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
