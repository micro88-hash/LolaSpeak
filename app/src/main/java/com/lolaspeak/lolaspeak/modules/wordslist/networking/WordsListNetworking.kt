package com.lolaspeak.lolaspeak.modules.wordslist.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsListNetworking.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ \u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ \u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/networking/WordsListNetworking;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/networking/WordsListNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getInProgressWords", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsInProgressPackResponse;", "sortKind", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;", "(Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompletedWords", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsCompletedPackResponse;", "getBuiltInWordsPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsBuiltInPackResponse;", "packId", "", "(ILcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavoriteWordsPack", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsUserPackResponse;", "getUserWordsPack", "sendUnspeakableItemFeedback", "", "data", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/UnspeakableItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWordFromFavorites", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "wordId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWordFromCollection", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCollection", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListNetworking implements WordsListNetworkingInput {
    private final NetworkApiService apiService;

    public WordsListNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getInProgressWords(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getInProgressWords$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r4 = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L51
            goto L4e
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L51
            java.lang.String r6 = r5.getValue()     // Catch: java.lang.Exception -> L51
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L51
            r0.L$0 = r5     // Catch: java.lang.Exception -> L51
            r0.label = r3     // Catch: java.lang.Exception -> L51
            java.lang.Object r6 = r4.getInProgressWords(r6, r0)     // Catch: java.lang.Exception -> L51
            if (r6 != r1) goto L4e
            return r1
        L4e:
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse) r6     // Catch: java.lang.Exception -> L51
            return r6
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getInProgressWords(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getCompletedWords(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getCompletedWords$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r4 = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L51
            goto L4e
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L51
            java.lang.String r6 = r5.getValue()     // Catch: java.lang.Exception -> L51
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L51
            r0.L$0 = r5     // Catch: java.lang.Exception -> L51
            r0.label = r3     // Catch: java.lang.Exception -> L51
            java.lang.Object r6 = r4.getCompletedWords(r6, r0)     // Catch: java.lang.Exception -> L51
            if (r6 != r1) goto L4e
            return r1
        L4e:
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse) r6     // Catch: java.lang.Exception -> L51
            return r6
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getCompletedWords(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBuiltInWordsPack(int r5, com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getBuiltInWordsPack$1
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
            com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r4 = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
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
            java.lang.String r7 = r6.getValue()     // Catch: java.lang.Exception -> L55
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L55
            r0.L$0 = r6     // Catch: java.lang.Exception -> L55
            r0.I$0 = r5     // Catch: java.lang.Exception -> L55
            r0.label = r3     // Catch: java.lang.Exception -> L55
            java.lang.Object r7 = r4.getBuiltInWordsPack(r5, r7, r0)     // Catch: java.lang.Exception -> L55
            if (r7 != r1) goto L52
            return r1
        L52:
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse r7 = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse) r7     // Catch: java.lang.Exception -> L55
            return r7
        L55:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getBuiltInWordsPack(int, com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getFavoriteWordsPack(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getFavoriteWordsPack$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r4 = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L51
            goto L4e
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L51
            java.lang.String r6 = r5.getValue()     // Catch: java.lang.Exception -> L51
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L51
            r0.L$0 = r5     // Catch: java.lang.Exception -> L51
            r0.label = r3     // Catch: java.lang.Exception -> L51
            java.lang.Object r6 = r4.getFavoriteWordsPack(r6, r0)     // Catch: java.lang.Exception -> L51
            if (r6 != r1) goto L4e
            return r1
        L4e:
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse r6 = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse) r6     // Catch: java.lang.Exception -> L51
            return r6
        L51:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getFavoriteWordsPack(com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getUserWordsPack(int r5, com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$getUserWordsPack$1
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
            com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind r4 = (com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind) r4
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
            java.lang.String r7 = r6.getValue()     // Catch: java.lang.Exception -> L55
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L55
            r0.L$0 = r6     // Catch: java.lang.Exception -> L55
            r0.I$0 = r5     // Catch: java.lang.Exception -> L55
            r0.label = r3     // Catch: java.lang.Exception -> L55
            java.lang.Object r7 = r4.getUserWordsPack(r5, r7, r0)     // Catch: java.lang.Exception -> L55
            if (r7 != r1) goto L52
            return r1
        L52:
            com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse r7 = (com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse) r7     // Catch: java.lang.Exception -> L55
            return r7
        L55:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.getUserWordsPack(int, com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendUnspeakableItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$sendUnspeakableItemFeedback$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData) r4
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
            java.lang.Object r4 = r4.sendUnspeakableItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.sendUnspeakableItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.UnspeakableItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteWordFromFavorites(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromFavorites$1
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
            java.lang.Object r6 = r4.deleteWordFromFavorites(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.deleteWordFromFavorites(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteWordFromCollection(int r5, int r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteWordFromCollection$1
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
            java.lang.Object r7 = r4.deleteWordFromCollection(r5, r6, r0)     // Catch: java.lang.Exception -> L4b
            if (r7 != r1) goto L48
            return r1
        L48:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r7 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L4b
            return r7
        L4b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.deleteWordFromCollection(int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteCollection(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1 r0 = (com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1 r0 = new com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking$deleteCollection$1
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
            java.lang.Object r6 = r4.deleteCollection(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking.deleteCollection(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
