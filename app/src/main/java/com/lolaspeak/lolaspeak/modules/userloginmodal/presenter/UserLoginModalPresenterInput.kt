package com.lolaspeak.lolaspeak.modules.userloginmodal.presenter



interface UserLoginModalPresenterInput {

    fun close(): Unit
    fun presentButtonLoader(visible: Boolean, isLolaSpeakApp: Boolean): Unit
    fun presentHeaderUI(isLolaSpeakApp: Boolean): Unit
    fun presentHideKeyboard(): Unit
    fun presentIncorrectEmail(): Unit
    fun presentMainActivity(): Unit
    fun presentSuccessEmailSent(email: String): Unit
}
