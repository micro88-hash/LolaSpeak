package com.lolaspeak.lolaspeak.modules.userloginmodal.fragment



interface UserLoginModalFragmentInput {

    fun displayHeaderUI(isLolaSpeakApp: Boolean): Unit
    fun close(): Unit
    fun displayButtonLoader(visible: Boolean, isLolaSpeakApp: Boolean): Unit
    fun displayHideKeyboard(): Unit
    fun displaySuccessEmailSent(email: String): Unit
    fun displayIncorrectEmail(): Unit
    fun displayMainActivity(): Unit
}
