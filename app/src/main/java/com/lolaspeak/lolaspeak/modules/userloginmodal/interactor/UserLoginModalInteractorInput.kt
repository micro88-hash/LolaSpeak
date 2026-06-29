package com.lolaspeak.lolaspeak.modules.userloginmodal.interactor



interface UserLoginModalInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestAuthorization(email: String, packageName: String): Unit
}
