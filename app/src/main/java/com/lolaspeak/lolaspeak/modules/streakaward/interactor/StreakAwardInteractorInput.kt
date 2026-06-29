package com.lolaspeak.lolaspeak.modules.streakaward.interactor



interface StreakAwardInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestContinue(): Unit
}
