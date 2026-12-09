package com.lolaspeak.lolaspeak.modules.grammarreward.router

interface GrammarRewardRouterInput {
    fun close()
    fun closeAndTryAgain()
    fun closeAndNextPractice()
}
