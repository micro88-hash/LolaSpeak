package com.lolaspeak.lolaspeak.modules.freespeakingreward.router

interface FreeSpeakingRewardRouterInput {

    fun close()
    fun closeAndTryAgain()
    fun openPaywall()
    fun openWinbackOffer()
}
