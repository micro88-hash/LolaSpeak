package com.lolaspeak.lolaspeak.modules.freespeakingreward.router



interface FreeSpeakingRewardRouterInput {

    fun close(): Unit
    fun closeAndTryAgain(): Unit
    fun openPaywall(): Unit
    fun openWinbackOffer(): Unit
}
