package com.lolaspeak.lolaspeak.modules.userloginmodal.presenter

import com.lolaspeak.lolaspeak.modules.userloginmodal.fragment.UserLoginModalFragmentInput
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class UserLoginModalPresenter : UserLoginModalPresenterInput {
    private var xi: ,
    fun UserLoginModalPresenter(fragment: WeakReference<UserLoginModalFragmentInput>): public {
        fragment = fragment
    }
    fun presentHeaderUI(isLolaSpeakApp: Boolean): Unit {
        val userLoginModalFragmentInput: UserLoginModalFragmentInput = fragment.get()
        if (userLoginModalFragmentInput != null) {
        userLoginModalFragmentInput.displayHeaderUI(isLolaSpeakApp)
    }
    fun close(): Unit {
        val userLoginModalFragmentInput: UserLoginModalFragmentInput = fragment.get()
        if (userLoginModalFragmentInput != null) {
        userLoginModalFragmentInput.close()
    }
    fun presentButtonLoader(visible: Boolean, isLolaSpeakApp: Boolean): Unit {
        val userLoginModalFragmentInput: UserLoginModalFragmentInput = fragment.get()
        if (userLoginModalFragmentInput != null) {
        userLoginModalFragmentInput.displayButtonLoader(visible, isLolaSpeakApp)
    }
    fun presentHideKeyboard(): Unit {
        val userLoginModalFragmentInput: UserLoginModalFragmentInput = fragment.get()
        if (userLoginModalFragmentInput != null) {
        userLoginModalFragmentInput.displayHideKeyboard()
    }
    fun presentSuccessEmailSent(email: String): Unit {
        val userLoginModalFragmentInput: UserLoginModalFragmentInput = fragment.get()
        if (userLoginModalFragmentInput != null) {
        userLoginModalFragmentInput.displaySuccessEmailSent(email)
    }
    fun presentIncorrectEmail(): Unit {
        val userLoginModalFragmentInput: UserLoginModalFragmentInput = fragment.get()
        if (userLoginModalFragmentInput != null) {
        userLoginModalFragmentInput.displayIncorrectEmail()
    }
    fun presentMainActivity(): Unit {
        val userLoginModalFragmentInput: UserLoginModalFragmentInput = fragment.get()
        if (userLoginModalFragmentInput != null) {
        userLoginModalFragmentInput.displayMainActivity()
    }
}
