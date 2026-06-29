package com.lolaspeak.lolaspeak.modules.feedback.networking

import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface FeedbackNetworkingInput {

    suspend fun sendChatFeedback(chatFeedbackRequestData: ChatFeedbackRequestData): Any
    suspend fun sendCourseFeedback(courseFeedbackRequestData: CourseFeedbackRequestData): Any
    suspend fun sendEmail(usersEmailRequestData: UsersEmailRequestData): Any
    suspend fun sendEpisodeFeedback(episodeFeedbackRequestData: EpisodeFeedbackRequestData): Any
    suspend fun sendIssue(issueRequestData: IssueRequestData): Any
    suspend fun sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData: NewJourneyItemFeedbackRequestData): Any
}
