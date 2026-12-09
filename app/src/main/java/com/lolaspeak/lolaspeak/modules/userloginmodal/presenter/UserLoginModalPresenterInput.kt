package com.lolaspeak.lolaspeak.modules.userloginmodal.presenter



interface UserLoginModalPresenterInput {

    fun presentHeaderUI(isLolaSpeakApp: Boolean): Unit
    fun close(): Unit
    fun presentButtonLoader(visible: Boolean, isLolaSpeakApp: Boolean): Unit
    fun presentHideKeyboard(): Unit
    fun presentSuccessEmailSent(email: String): Unit
    fun presentIncorrectEmail(): Unit
    fun presentMainActivity(): Unit
}
