package com.lolaspeak.lolaspeak.modules.feedback.interactor

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji

interface FeedbackInteractorInput {
    fun initialize()
    fun sendFeedback(selectedReaction: FeedbackEmoji?, message: String, closeOnComplete: Boolean)
    fun skipFeedback(selectedReaction: FeedbackEmoji?, message: String)
    fun close()
}
