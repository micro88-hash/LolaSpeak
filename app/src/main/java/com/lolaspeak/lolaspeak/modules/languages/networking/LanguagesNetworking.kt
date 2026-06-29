package com.lolaspeak.lolaspeak.modules.languages.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguagesNetworking.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworking;", "Lcom/lolaspeak/lolaspeak/modules/languages/networking/LanguagesNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getSupportedLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SupportedLanguagesResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SelectedLanguagesResponse;", "saveLanguage", "", "currentLanguageId", "", "isFirstStart", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSecondLanguage", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSecondLanguage", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguagesNetworking implements LanguagesNetworkingInput {
    private final NetworkApiService apiService;

    public LanguagesNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getSupportedLanguages(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1 r0 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1 r0 = new com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSupportedLanguages$1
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
            java.lang.Object r5 = r4.getSupportedLanguages(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse r5 = (com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.getSupportedLanguages(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getSelectedLanguages(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1 r0 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1 r0 = new com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$getSelectedLanguages$1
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
            java.lang.Object r5 = r4.getSelectedLanguages(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse r5 = (com.lolaspeak.lolaspeak.networking.model.languages.SelectedLanguagesResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.getSelectedLanguages(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveLanguage(int r5, boolean r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1 r0 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1 r0 = new com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveLanguage$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            boolean r4 = r0.Z$0
            int r4 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L4f
            goto L4f
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L4f
            com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest r7 = new com.lolaspeak.lolaspeak.networking.model.languages.LanguageRequest     // Catch: java.lang.Exception -> L4f
            r2 = r6 ^ 1
            r7.<init>(r5, r2)     // Catch: java.lang.Exception -> L4f
            r0.I$0 = r5     // Catch: java.lang.Exception -> L4f
            r0.Z$0 = r6     // Catch: java.lang.Exception -> L4f
            r0.label = r3     // Catch: java.lang.Exception -> L4f
            java.lang.Object r4 = r4.saveLanguage(r7, r0)     // Catch: java.lang.Exception -> L4f
            if (r4 != r1) goto L4f
            return r1
        L4f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.saveLanguage(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveSecondLanguage(int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1 r0 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1 r0 = new com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$saveSecondLanguage$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            int r4 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L49
            goto L49
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L49
            com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest r6 = new com.lolaspeak.lolaspeak.networking.model.languages.SecondLanguageRequest     // Catch: java.lang.Exception -> L49
            r6.<init>(r5)     // Catch: java.lang.Exception -> L49
            r0.I$0 = r5     // Catch: java.lang.Exception -> L49
            r0.label = r3     // Catch: java.lang.Exception -> L49
            java.lang.Object r4 = r4.saveSecondLanguage(r6, r0)     // Catch: java.lang.Exception -> L49
            if (r4 != r1) goto L49
            return r1
        L49:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.saveSecondLanguage(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteSecondLanguage(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1 r0 = (com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1 r0 = new com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking$deleteSecondLanguage$1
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
            java.lang.Object r5 = r4.deleteSecondLanguage(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r5 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.languages.networking.LanguagesNetworking.deleteSecondLanguage(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
