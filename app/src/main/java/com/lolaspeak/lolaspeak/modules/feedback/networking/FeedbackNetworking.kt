package com.lolaspeak.lolaspeak.modules.feedback.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.feedbacks.ChatFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.CourseFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.EpisodeFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.issues.IssueRequestData
import com.lolaspeak.lolaspeak.networking.model.users.UsersEmailRequestData

class FeedbackNetworking(
    private val apiService: NetworkApiService
) : FeedbackNetworkingInput {

    override suspend fun sendIssue(body: IssueRequestData) {
        try {
            apiService.sendIssue(body)
        } catch (_: Exception) {
        }
    }

    override suspend fun sendEmail(body: UsersEmailRequestData) {
        try {
            apiService.sendEmail(body)
        } catch (_: Exception) {
        }
    }

    override suspend fun sendEpisodeFeedback(body: EpisodeFeedbackRequestData) {
        try {
            apiService.sendEpisodeFeedback(body)
        } catch (_: Exception) {
        }
    }

    override suspend fun sendCourseFeedback(body: CourseFeedbackRequestData) {
        try {
            apiService.sendCourseFeedback(body)
        } catch (_: Exception) {
        }
    }

    override suspend fun sendChatFeedback(body: ChatFeedbackRequestData) {
        try {
            apiService.sendChatFeedback(body)
        } catch (_: Exception) {
        }
    }

    override suspend fun sendNewJourneyItemFeedback(body: NewJourneyItemFeedbackRequestData) {
        try {
            apiService.sendNewJourneyItemFeedback(body)
        } catch (_: Exception) {
        }
    }
}
