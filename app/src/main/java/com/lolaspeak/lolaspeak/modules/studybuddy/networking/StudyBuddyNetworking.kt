package com.lolaspeak.lolaspeak.modules.studybuddy.networking;

import com.facebook.login.LoginLogger;
import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyNetworking.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010\rJ0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0002\u0010\rJ\u000e\u0010\u0018\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworking;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/networking/StudyBuddyNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getStudyBuddyData", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyDataResponse;", "collaborative", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStudyBuddyVoiceOvers", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyVoiceOversResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveStudyBuddyPhraseStatistics", "", "phraseId", "", "skipped", "correct", "attempts", "(IZZLjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStudyBuddyIsAvailable", "Lcom/lolaspeak/lolaspeak/networking/model/studybuddy/StudyBuddyIsAvailableResponse;", "notifyStudyBuddyFinished", "getStudyBuddyLanguages", "Lcom/lolaspeak/lolaspeak/networking/model/languages/SupportedLanguagesResponse;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyNetworking implements StudyBuddyNetworkingInput {
    private final NetworkApiService apiService;

    public StudyBuddyNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getStudyBuddyData(boolean r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1 r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1 r0 = new com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyData$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            int r4 = r0.I$0
            boolean r4 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4b
            goto L48
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L4b
            r0.Z$0 = r5     // Catch: java.lang.Exception -> L4b
            r0.I$0 = r5     // Catch: java.lang.Exception -> L4b
            r0.label = r3     // Catch: java.lang.Exception -> L4b
            java.lang.Object r6 = r4.getStudyBuddyData(r5, r0)     // Catch: java.lang.Exception -> L4b
            if (r6 != r1) goto L48
            return r1
        L48:
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse r6 = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse) r6     // Catch: java.lang.Exception -> L4b
            return r6
        L4b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyData(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getStudyBuddyVoiceOvers(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1 r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1 r0 = new com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyVoiceOvers$1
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
            java.lang.Object r5 = r4.getStudyBuddyVoiceOvers(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse r5 = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyVoiceOvers(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(5:19|20|(1:22)(1:26)|23|(1:25))|12|13|14))|28|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveStudyBuddyPhraseStatistics(int r5, boolean r6, boolean r7, java.lang.Integer r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1
            if (r0 == 0) goto L14
            r0 = r9
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1 r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1 r0 = new com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$saveStudyBuddyPhraseStatistics$1
            r0.<init>(r4, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r4 = r0.Z$1
            boolean r4 = r0.Z$0
            int r4 = r0.I$0
            java.lang.Object r4 = r0.L$0
            java.lang.Integer r4 = (java.lang.Integer) r4
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L62
            goto L62
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L62
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhraseStatisticsRequest r9 = new com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhraseStatisticsRequest     // Catch: java.lang.Exception -> L62
            if (r6 == 0) goto L48
            java.lang.String r2 = "skip"
            goto L4a
        L48:
            java.lang.String r2 = "practice"
        L4a:
            r9.<init>(r5, r2, r7, r8)     // Catch: java.lang.Exception -> L62
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Exception -> L62
            r0.L$0 = r8     // Catch: java.lang.Exception -> L62
            r0.I$0 = r5     // Catch: java.lang.Exception -> L62
            r0.Z$0 = r6     // Catch: java.lang.Exception -> L62
            r0.Z$1 = r7     // Catch: java.lang.Exception -> L62
            r0.label = r3     // Catch: java.lang.Exception -> L62
            java.lang.Object r4 = r4.saveStudyBuddyPhraseStatistics(r9, r0)     // Catch: java.lang.Exception -> L62
            if (r4 != r1) goto L62
            return r1
        L62:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.saveStudyBuddyPhraseStatistics(int, boolean, boolean, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getStudyBuddyIsAvailable(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1 r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1 r0 = new com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyIsAvailable$1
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
            java.lang.Object r5 = r4.getStudyBuddyIsAvailable(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse r5 = (com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyIsAvailable(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object notifyStudyBuddyFinished(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1 r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1 r0 = new com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$notifyStudyBuddyFinished$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L40
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L40
            r0.label = r3     // Catch: java.lang.Exception -> L40
            java.lang.Object r4 = r4.notifyStudyBuddyFinished(r0)     // Catch: java.lang.Exception -> L40
            if (r4 != r1) goto L40
            return r1
        L40:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.notifyStudyBuddyFinished(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getStudyBuddyLanguages(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1 r0 = (com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1 r0 = new com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking$getStudyBuddyLanguages$1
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
            java.lang.Object r5 = r4.getStudyBuddyLanguages(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse r5 = (com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.studybuddy.networking.StudyBuddyNetworking.getStudyBuddyLanguages(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
