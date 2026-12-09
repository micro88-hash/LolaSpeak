package com.lolaspeak.lolaspeak.modules.userloginmodal.presenter

import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
import java.lang.ref.WeakReference

class UserLoginModalPresenter(
    private val fragment: WeakReference<UserLoginModalFragmentInput>
) : UserLoginModalPresenterInput {

    override fun presentHeaderUI(isLolaSpeakApp: Boolean) {
        fragment.get()?.displayHeaderUI(isLolaSpeakApp)
    }

    override fun close() {
        fragment.get()?.close()
    }

    override fun presentButtonLoader(visible: Boolean, isLolaSpeakApp: Boolean) {
        fragment.get()?.displayButtonLoader(visible, isLolaSpeakApp)
    }

    override fun presentHideKeyboard() {
        fragment.get()?.displayHideKeyboard()
    }

    override fun presentSuccessEmailSent(email: String) {
        fragment.get()?.displaySuccessEmailSent(email)
    }

    override fun presentIncorrectEmail() {
        fragment.get()?.displayIncorrectEmail()
    }

    override fun presentMainActivity() {
        fragment.get()?.displayMainActivity()
    }
}
