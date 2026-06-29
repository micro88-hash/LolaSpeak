package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router



interface GuidedSpeakingRewardRouterInput {

    fun close(): Unit
    fun closeAndTryAgain(): Unit
}
