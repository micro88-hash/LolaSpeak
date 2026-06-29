package com.lolaspeak.lolaspeak.modules.journey.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyNetworking.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0002\u0010\bJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\bJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ(\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J \u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J \u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0096@¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020.H\u0096@¢\u0006\u0002\u0010/R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/networking/JourneyNetworking;", "Lcom/lolaspeak/lolaspeak/modules/journey/networking/JourneyNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "getJourneyFlowVersion", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyFlowData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getJourneysOldFlow", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyResponse;", "getJourneysNewFlow", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyResponseV4;", "sectionId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startStreakChallenge", "", "checkCourseIsCompleted", "Lcom/lolaspeak/lolaspeak/networking/model/progress/CourseCompletedInfo;", "courseId", "checkJourneyUpdates", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyUpdates;", "unitId", "currentItemType", "", "currentItemState", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendJourneyItemFeedback", "data", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/JourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/JourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNewJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyWordsState", "Lcom/lolaspeak/lolaspeak/networking/model/common/OkResponse;", "itemId", "request", "Lcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;", "(ILcom/lolaspeak/lolaspeak/networking/model/journey/JourneyWordsProgressRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyV3ItemProgress", "includeTips", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveJourneyItemType", "Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypeData;", "(Lcom/lolaspeak/lolaspeak/networking/model/journey_v4/JourneyItemTypeData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyNetworking implements JourneyNetworkingInput {
    private final NetworkApiService apiService;

    public JourneyNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getJourneyFlowVersion(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneyFlowVersion$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData$Companion r5 = (com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData.Companion) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L52
            goto L4b
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData$Companion r6 = com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData.INSTANCE     // Catch: java.lang.Exception -> L52
            com.lolaspeak.lolaspeak.networking.NetworkApiService r5 = r5.apiService     // Catch: java.lang.Exception -> L52
            r0.L$0 = r6     // Catch: java.lang.Exception -> L52
            r0.label = r3     // Catch: java.lang.Exception -> L52
            java.lang.Object r5 = r5.getJourneyFlowVersion(r0)     // Catch: java.lang.Exception -> L52
            if (r5 != r1) goto L48
            return r1
        L48:
            r4 = r6
            r6 = r5
            r5 = r4
        L4b:
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse r6 = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse) r6     // Catch: java.lang.Exception -> L52
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData r5 = r5.parse(r6)     // Catch: java.lang.Exception -> L52
            return r5
        L52:
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData r5 = new com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
            com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType r6 = com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType.UNDEFINED
            r5.<init>(r3, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneyFlowVersion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getJourneysOldFlow(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysOldFlow$1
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
            java.lang.Object r5 = r4.getJourneysV2(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse r5 = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneysOldFlow(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getJourneysNewFlow(kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$1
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
            java.lang.Object r5 = r4.getJourneysV4(r0)     // Catch: java.lang.Exception -> L43
            if (r5 != r1) goto L40
            return r1
        L40:
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4 r5 = (com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4) r5     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneysNewFlow(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getJourneysNewFlow(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$getJourneysNewFlow$2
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
            java.lang.Object r6 = r4.getJourneysV4(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4 r6 = (com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.getJourneysNewFlow(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object startStreakChallenge(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1
            if (r0 == 0) goto L14
            r0 = r5
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$startStreakChallenge$1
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
            java.lang.Object r4 = r4.startStreakChallenge(r0)     // Catch: java.lang.Exception -> L40
            if (r4 != r1) goto L40
            return r1
        L40:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.startStreakChallenge(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object checkCourseIsCompleted(int r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkCourseIsCompleted$1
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
            java.lang.Object r6 = r4.checkCourseIsCompleted(r5, r0)     // Catch: java.lang.Exception -> L47
            if (r6 != r1) goto L44
            return r1
        L44:
            com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo r6 = (com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo) r6     // Catch: java.lang.Exception -> L47
            return r6
        L47:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.checkCourseIsCompleted(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object checkJourneyUpdates(int r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1
            if (r0 == 0) goto L14
            r0 = r8
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$checkJourneyUpdates$1
            r0.<init>(r4, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            int r4 = r0.I$0
            java.lang.Object r4 = r0.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L5b
            goto L58
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L5b
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L5b
            r0.L$0 = r8     // Catch: java.lang.Exception -> L5b
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L5b
            r0.L$1 = r8     // Catch: java.lang.Exception -> L5b
            r0.I$0 = r5     // Catch: java.lang.Exception -> L5b
            r0.label = r3     // Catch: java.lang.Exception -> L5b
            java.lang.Object r8 = r4.checkJourneyUpdates(r5, r6, r7, r0)     // Catch: java.lang.Exception -> L5b
            if (r8 != r1) goto L58
            return r1
        L58:
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates r8 = (com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates) r8     // Catch: java.lang.Exception -> L5b
            return r8
        L5b:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.checkJourneyUpdates(int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendJourneyItemFeedback$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
            goto L4e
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
            java.lang.Object r4 = r4.sendJourneyItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4e
            return r1
        L4a:
            r4 = move-exception
            r4.printStackTrace()
        L4e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.sendJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        r4.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendNewJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$sendNewJourneyItemFeedback$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
            goto L4e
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
            java.lang.Object r4 = r4.sendNewJourneyItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4e
            return r1
        L4a:
            r4 = move-exception
            r4.printStackTrace()
        L4e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.sendNewJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveJourneyWordsState(int r5, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyWordsState$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.saveJourneyWordsState(int, com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveJourneyV3ItemProgress(int r5, boolean r6, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1
            if (r0 == 0) goto L14
            r0 = r7
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyV3ItemProgress$1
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
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L50
            goto L4d
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            com.lolaspeak.lolaspeak.networking.NetworkApiService r4 = r4.apiService     // Catch: java.lang.Exception -> L50
            com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest r7 = new com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest     // Catch: java.lang.Exception -> L50
            r7.<init>(r5, r6)     // Catch: java.lang.Exception -> L50
            r0.I$0 = r5     // Catch: java.lang.Exception -> L50
            r0.Z$0 = r6     // Catch: java.lang.Exception -> L50
            r0.label = r3     // Catch: java.lang.Exception -> L50
            java.lang.Object r7 = r4.saveJourneyV3ItemProgress(r7, r0)     // Catch: java.lang.Exception -> L50
            if (r7 != r1) goto L4d
            return r1
        L4d:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r7 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r7     // Catch: java.lang.Exception -> L50
            return r7
        L50:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.saveJourneyV3ItemProgress(int, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveJourneyItemType(com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData r5, kotlin.coroutines.Continuation<? super com.lolaspeak.lolaspeak.networking.model.common.OkResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1 r0 = (com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1 r0 = new com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking$saveJourneyItemType$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData r4 = (com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData) r4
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
            java.lang.Object r6 = r4.saveJourneyItemType(r5, r0)     // Catch: java.lang.Exception -> L4d
            if (r6 != r1) goto L4a
            return r1
        L4a:
            com.lolaspeak.lolaspeak.networking.model.common.OkResponse r6 = (com.lolaspeak.lolaspeak.networking.model.common.OkResponse) r6     // Catch: java.lang.Exception -> L4d
            return r6
        L4d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.networking.JourneyNetworking.saveJourneyItemType(com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
