package com.lolaspeak.lolaspeak.modules.grammarreward.router



interface GrammarRewardRouterInput {

    fun close(): Unit
    fun closeAndNextPractice(): Unit
    fun closeAndTryAgain(): Unit
}
