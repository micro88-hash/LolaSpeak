package com.lolaspeak.lolaspeak.modules.userloginmodal.interactor



interface UserLoginModalInteractorInput {

    fun initialize(): Unit
    fun requestAuthorization(email: String, packageName: String): Unit
    fun close(): Unit
}
