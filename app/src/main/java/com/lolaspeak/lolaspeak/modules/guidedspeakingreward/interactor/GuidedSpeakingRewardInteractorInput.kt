package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor



interface GuidedSpeakingRewardInteractorInput {

    fun initialize(): Unit
    fun notifyProgressAnimationEnd(): Unit
    fun requestToClose(): Unit
    fun requestToRepeat(): Unit
}
