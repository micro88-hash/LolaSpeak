package com.lolaspeak.lolaspeak.modules.feedback.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
class FeedbackNetworking : FeedbackNetworkingInput {
    private var xi: ,
    fun FeedbackNetworking(apiService: NetworkApiService): public {
        apiService = apiService
    }
    override suspend fun sendIssue(r5: IssueRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FeedbackNetworking$sendIssue$1 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FeedbackNetworking$sendIssue$1 = com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendIssue$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: IssueRequestData = (com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4a
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4a
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
        r0.label = r3     // Catch: java.lang.Exception -> L4a
        val r4: Any = r4.sendIssue(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendIssue(com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendEmail(r5: UsersEmailRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FeedbackNetworking$sendEmail$1 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FeedbackNetworking$sendEmail$1 = com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEmail$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: UsersEmailRequestData = (com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4a
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4a
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
        r0.label = r3     // Catch: java.lang.Exception -> L4a
        val r4: Any = r4.sendEmail(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendEmail(com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendEpisodeFeedback(r5: EpisodeFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FeedbackNetworking$sendEpisodeFeedback$1 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FeedbackNetworking$sendEpisodeFeedback$1 = com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendEpisodeFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: EpisodeFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4a
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4a
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
        r0.label = r3     // Catch: java.lang.Exception -> L4a
        val r4: Any = r4.sendEpisodeFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendEpisodeFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendCourseFeedback(r5: CourseFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FeedbackNetworking$sendCourseFeedback$1 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FeedbackNetworking$sendCourseFeedback$1 = com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendCourseFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: CourseFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4a
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4a
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
        r0.label = r3     // Catch: java.lang.Exception -> L4a
        val r4: Any = r4.sendCourseFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendCourseFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendChatFeedback(r5: ChatFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FeedbackNetworking$sendChatFeedback$1 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FeedbackNetworking$sendChatFeedback$1 = com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendChatFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: ChatFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4a
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4a
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
        r0.label = r3     // Catch: java.lang.Exception -> L4a
        val r4: Any = r4.sendChatFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendChatFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun sendNewJourneyItemFeedback(r5: NewJourneyItemFeedbackRequestData): Any {
        /*
        r4 = this
        val r0: Boolean = r6 instanceof com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1
        if (r0 == 0) goto L14
        r0 = r6
        val r0: FeedbackNetworking$sendNewJourneyItemFeedback$1 = (com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r6: Int = r0.label
        val r6: Int = r6 - r2
        r0.label = r6
        goto L19
        L14:
        val r0: FeedbackNetworking$sendNewJourneyItemFeedback$1 = com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking$sendNewJourneyItemFeedback$1
        r0.<init>(r4, r6)
        L19:
        val r6: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        if (r2 == 0) goto L36
        if (r2 != r3) goto L2e
        val r4: Any = r0.L$0
        val r4: NewJourneyItemFeedbackRequestData = (com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData) r4
        kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L4a
        goto L4a
        L2e:
        val r4: IllegalStateException = java.lang.IllegalStateException
        val r5: String = "call to 'resume' before 'invoke' with coroutine"
        r4.<init>(r5)
        throw r4
        L36:
        kotlin.ResultKt.throwOnFailure(r6)
        val r4: NetworkApiService = r4.apiService     // Catch: java.lang.Exception -> L4a
        val r6: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)     // Catch: java.lang.Exception -> L4a
        r0.L$0 = r6     // Catch: java.lang.Exception -> L4a
        r0.label = r3     // Catch: java.lang.Exception -> L4a
        val r4: Any = r4.sendNewJourneyItemFeedback(r5, r0)     // Catch: java.lang.Exception -> L4a
        if (r4 != r1) goto L4a
        return r1
        L4a:
        val r4: Unit = kotlin.Unit
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.feedback.networking.FeedbackNetworking.sendNewJourneyItemFeedback(com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
