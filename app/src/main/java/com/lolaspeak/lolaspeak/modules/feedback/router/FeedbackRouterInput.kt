package com.lolaspeak.lolaspeak.modules.feedback.router



interface FeedbackRouterInput {

    fun close(): Unit
    fun openEmailDialog(): Unit
}
