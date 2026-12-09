package com.lolaspeak.lolaspeak.modules.feedback.networking

import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData

interface FeedbackNetworkingInput {
    suspend fun sendIssue(body: IssueRequestData)
    suspend fun sendEmail(body: UsersEmailRequestData)
    suspend fun sendEpisodeFeedback(body: EpisodeFeedbackRequestData)
    suspend fun sendCourseFeedback(body: CourseFeedbackRequestData)
    suspend fun sendChatFeedback(body: ChatFeedbackRequestData)
    suspend fun sendNewJourneyItemFeedback(body: NewJourneyItemFeedbackRequestData)
}
