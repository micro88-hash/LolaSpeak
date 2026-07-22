package com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor

interface FreeSpeakingRewardInteractorInput {

    fun initialize()
    fun requestToClose()
    fun requestToRepeat()
    fun notifyProgressAnimationEnd()
}
