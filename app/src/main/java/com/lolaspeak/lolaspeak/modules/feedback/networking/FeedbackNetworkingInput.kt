package com.lolaspeak.lolaspeak.modules.feedback.networking;

import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData;
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData;
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: FeedbackNetworkingInput.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/feedback/networking/FeedbackNetworkingInput;", "", "sendIssue", "", "body", "Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/issues/IssueRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEmail", "Lcom/lolaspeak/lolaspeak/networking/model/users/UsersEmailRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/users/UsersEmailRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEpisodeFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/EpisodeFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/EpisodeFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCourseFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/CourseFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendChatFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/ChatFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendNewJourneyItemFeedback", "Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;", "(Lcom/lolaspeak/lolaspeak/networking/model/feedbacks/NewJourneyItemFeedbackRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FeedbackNetworkingInput {
    Object sendChatFeedback(ChatFeedbackRequestData chatFeedbackRequestData, Continuation<? super Unit> continuation);

    Object sendCourseFeedback(CourseFeedbackRequestData courseFeedbackRequestData, Continuation<? super Unit> continuation);

    Object sendEmail(UsersEmailRequestData usersEmailRequestData, Continuation<? super Unit> continuation);

    Object sendEpisodeFeedback(EpisodeFeedbackRequestData episodeFeedbackRequestData, Continuation<? super Unit> continuation);

    Object sendIssue(IssueRequestData issueRequestData, Continuation<? super Unit> continuation);

    Object sendNewJourneyItemFeedback(NewJourneyItemFeedbackRequestData newJourneyItemFeedbackRequestData, Continuation<? super Unit> continuation);
}
