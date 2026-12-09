package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor

interface GuidedSpeakingRewardInteractorInput {

    fun initialize()
    fun requestToClose()
    fun requestToRepeat()
    fun notifyProgressAnimationEnd()
}
