package com.lolaspeak.lolaspeak.modules.custompractice.networking;

import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomPracticeNetworking.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/networking/CustomPracticeNetworking;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/networking/CustomPracticeNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getAiSearchHistory", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiSearchHistoryResponse;", "page", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateAiContent", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentGenerateResponse;", "topic", "", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "(Ljava/lang/String;Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLastGeneratedAiContent", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/GeneratedAiContentResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAiContentSearchPrompts", "Lcom/lolaspeak/lolaspeak/networking/model/speak/aicontent/AiContentSearchPromptsResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomPracticeNetworking implements CustomPracticeNetworkingInput {
    private final NetworkApiService apiService;

    /* compiled from: CustomPracticeNetworking.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiTabLayoutItemType.values().length];
            try {
                iArr[AiTabLayoutItemType.AI_CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiTabLayoutItemType.ACCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiTabLayoutItemType.GRAMMAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiTabLayoutItemType.WORDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CustomPracticeNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAiSearchHistory(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1 r0 = (com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1 r0 = new com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiSearchHistory$1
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
            java.lang.Object r6 = r4.getAiSearchHistory(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse r6 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiSearchHistoryResponse) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.getAiSearchHistory(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x011c, code lost:
    
        if (r1 == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    @Override // com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object generateAiContent(java.lang.String r19, com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType r20, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentGenerateResponse> r21) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.generateAiContent(java.lang.String, com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getLastGeneratedAiContent(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1 r0 = (com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1 r0 = new com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getLastGeneratedAiContent$1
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
            java.lang.Object r5 = r4.getLastGeneratedAiContent(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse r5 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.GeneratedAiContentResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.getLastGeneratedAiContent(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAiContentSearchPrompts(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1 r0 = (com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1 r0 = new com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking$getAiContentSearchPrompts$1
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
            java.lang.Object r5 = r4.getAiContentSearchPrompts(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse r5 = (com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiContentSearchPromptsResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking.getAiContentSearchPrompts(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
