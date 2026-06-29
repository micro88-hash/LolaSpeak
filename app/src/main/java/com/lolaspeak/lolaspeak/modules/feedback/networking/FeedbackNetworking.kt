package com.lolaspeak.lolaspeak.modules.feedback.networking;

import com.lolaspeak.lolaspeak.networking.NetworkApiService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackNetworking.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/networking/FeedbackNetworking;", "Lcom/lolaspeak/lolaspeak/modules/feedback/networking/FeedbackNetworkingInput;", "apiService", "Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;", "<init>", "(Lcom/lolaspeak/lolaspeak/networking/NetworkApiService;)V", "sendIssue", "", "body", "Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmail", "Lcom/lolaspeak/lolaspeak/networking/model/users/UsersEmailRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/users/UsersEmailRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEpisodeFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/EpisodeFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/EpisodeFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCourseFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendChatFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNewJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FeedbackNetworking implements FeedbackNetworkingInput {
    private final NetworkApiService apiService;

    public FeedbackNetworking(NetworkApiService apiService) {
        Intrinsics.checkNotNullParameter(apiService, "apiService");
        this.apiService = apiService;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendIssue(com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1 r0 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1 r0 = new com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData) r4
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
            java.lang.Object r4 = r4.sendIssue(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendIssue(com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendEmail(com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1 r0 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1 r0 = new com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData) r4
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
            java.lang.Object r4 = r4.sendEmail(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendEmail(com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendEpisodeFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1 r0 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1 r0 = new com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData) r4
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
            java.lang.Object r4 = r4.sendEpisodeFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendEpisodeFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendCourseFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1 r0 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1 r0 = new com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData) r4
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
            java.lang.Object r4 = r4.sendCourseFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendCourseFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendChatFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1 r0 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1 r0 = new com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData r4 = (com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData) r4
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
            java.lang.Object r4 = r4.sendChatFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendChatFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|24|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworkingInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendNewJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1 r0 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1 r0 = new com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1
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
            java.lang.Object r4 = r4.sendNewJourneyItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
            if (r4 != r1) goto L4a
            return r1
        L4a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendNewJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
