package com.lolaspeak.lolaspeak.modules.wordspractice.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsPracticeNetworking.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ \u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ \u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020 H\u0096@¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/networking/WordsPracticeNetworking;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/networking/WordsPracticeNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getWordsPracticeData", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeDataResponse;", "request", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneyWordsPracticeData", "journeyItemId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiGrammarExercise", "grammarTopicId", "generateAiGrammarSpeaking", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiGenerateGrammarSpeakingResponse;", "getGrammarTopicPracticeData", "programId", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWordsPracticeResult", "", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeResultRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/WordsPracticeResultRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGrammarTopicProgress", "Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/words/practice/GrammarTopicResultRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyWordsState", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "itemId", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postGrammarHistory", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;", "(Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarHistoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticeNetworking implements WordsPracticeNetworkingInput {
    private final NetworkApiService apiService;

    public WordsPracticeNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getWordsPracticeData(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getWordsPracticeData$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest r4 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest) r4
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
            java.lang.Object r6 = r4.startWordsPractice(r5, r0)     // Catch: java.lang.Exception -> L4d
            if (r6 != r1) goto L4a
            return r1
        L4a:
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r6     // Catch: java.lang.Exception -> L4d
            return r6
        L4d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getWordsPracticeData(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getJourneyWordsPracticeData(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getJourneyWordsPracticeData$1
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
            java.lang.Object r6 = r4.getJourneyWordsPracticeData(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getJourneyWordsPracticeData(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAiGrammarExercise(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getAiGrammarExercise$1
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
            java.lang.Object r6 = r4.getAiGrammarExercise(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getAiGrammarExercise(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object generateAiGrammarSpeaking(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$generateAiGrammarSpeaking$1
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
            java.lang.Object r6 = r4.generateAiGrammarSpeaking(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse r6 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.generateAiGrammarSpeaking(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getGrammarTopicPracticeData(int r5, int r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$getGrammarTopicPracticeData$1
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
            java.lang.Object r7 = r4.getGrammarTopic(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
            if (r7 != r1) goto L48
            return r1
        L48:
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse r7 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse) r7     // Catch: java.lang.Exception -> L4b
            return r7
        L4b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.getGrammarTopicPracticeData(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveWordsPracticeResult(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveWordsPracticeResult$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest r4 = (com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
            goto L4a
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
            java.lang.Object r4 = r4.saveWordsPracticeResult(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.saveWordsPracticeResult(com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object postGrammarTopicProgress(com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarTopicProgress$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest r4 = (com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
            goto L4a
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
            java.lang.Object r4 = r4.postGrammarTopicProgress(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.postGrammarTopicProgress(com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveJourneyWordsState(int r5, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$saveJourneyWordsState$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.saveJourneyWordsState(int, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object postGrammarHistory(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1 r0 = (com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking$postGrammarHistory$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.networking.WordsPracticeNetworking.postGrammarHistory(com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
