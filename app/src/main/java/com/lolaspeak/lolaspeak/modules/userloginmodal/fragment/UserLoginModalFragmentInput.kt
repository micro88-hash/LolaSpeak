package com.lolaspeak.lolaspeak.modules.userloginmodal.fragment



interface UserLoginModalFragmentInput {

    fun close(): Unit
    fun displayButtonLoader(visible: Boolean, isLolaSpeakApp: Boolean): Unit
    fun displayHeaderUI(isLolaSpeakApp: Boolean): Unit
    fun displayHideKeyboard(): Unit
    fun displayIncorrectEmail(): Unit
    fun displayMainActivity(): Unit
    fun displaySuccessEmailSent(email: String): Unit
}
