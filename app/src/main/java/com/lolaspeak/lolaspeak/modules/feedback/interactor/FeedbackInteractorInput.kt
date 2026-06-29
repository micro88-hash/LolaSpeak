package com.lolaspeak.lolaspeak.modules.feedback.interactor

import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackEmoji
interface FeedbackInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun sendFeedback(selectedReaction: FeedbackEmoji, message: String, closeOnComplete: Boolean): Unit
    fun skipFeedback(selectedReaction: FeedbackEmoji, message: String): Unit
}
