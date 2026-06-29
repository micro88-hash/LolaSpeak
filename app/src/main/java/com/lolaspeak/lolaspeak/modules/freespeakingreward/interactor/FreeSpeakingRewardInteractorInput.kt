package com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor



interface FreeSpeakingRewardInteractorInput {

    fun initialize(): Unit
    fun notifyProgressAnimationEnd(): Unit
    fun requestToClose(): Unit
    fun requestToRepeat(): Unit
}
