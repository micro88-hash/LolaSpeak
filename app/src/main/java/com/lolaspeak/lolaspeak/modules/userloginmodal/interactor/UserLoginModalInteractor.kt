package com.lolaspeak.lolaspeak.modules.userloginmodal.interactor

import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.SentryBaseEvent
import java.util.Iterator
import java.util.Locale
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class UserLoginModalInteractor : UserLoginModalInteractorInput, CoroutineScope {
    private var xi: ,
    private val isLolaSpeakApp: Boolean
    private val localStorage: LocalStorageInput
    private val presenter: UserLoginModalPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    private val user: UserInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun UserLoginModalInteractor(presenter: UserLoginModalPresenterInput, localStorage: LocalStorageInput, remoteConfigService: RemoteConfigServiceInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        localStorage = localStorage
        remoteConfigService = remoteConfigService
        isLolaSpeakApp = true
        user = User()
    }
    fun initialize(): Unit {
        presenter.presentHeaderUI(isLolaSpeakApp)
    }
    fun requestAuthorization(email: String, packageName: String): Unit {
        Object obj
        if (ValidationHelper.INSTANCE.isValidEmail(email)) {
        presenter.presentButtonLoader(true, isLolaSpeakApp)
        presenter.presentHideKeyboard()
        val it: Iterator<T> = remoteConfigService.getReviewAccounts().iterator()
        while (true) {
        if (!it.hasNext()) {
        obj = null
        break
        obj = it.next()
        val lowerCase: String = ((ReviewAccount) obj).getEmail().toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        val lowerCase2: String = trim((CharSequence) email).toString().toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)")
        if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
        break
        val reviewAccount: ReviewAccount = (ReviewAccount) obj
        if (reviewAccount != null) {
        launch(this, Dispatchers.getIO(), null, UserLoginModalInteractor$requestAuthorization$1(this, reviewAccount, null), 2, null)
        return
        } else {
        user.sendSignInLink(email, packageName, UserInput.AuthorizationCallback() {                     override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
        void success() {
        LocalStorageInput localStorageInput
        UserLoginModalPresenterInput userLoginModalPresenterInput
        boolean z
        UserLoginModalPresenterInput userLoginModalPresenterInput2
        localStorageInput = UserLoginModalInteractor.localStorage
        localStorageInput.setEmailLinkAuthorization(email)
        userLoginModalPresenterInput = UserLoginModalInteractor.presenter
        z = UserLoginModalInteractor.isLolaSpeakApp
        userLoginModalPresenterInput.presentButtonLoader(false, z)
        userLoginModalPresenterInput2 = UserLoginModalInteractor.presenter
        userLoginModalPresenterInput2.presentSuccessEmailSent(email)
        override // com.lolaspeak.lolaspeak.services.user.UserInput.AuthorizationCallback
        void failure(Exception e) {
        UserLoginModalPresenterInput userLoginModalPresenterInput
        boolean z
        userLoginModalPresenterInput = UserLoginModalInteractor.presenter
        z = UserLoginModalInteractor.isLolaSpeakApp
        userLoginModalPresenterInput.presentButtonLoader(false, z)
        })
        return
        presenter.presentIncorrectEmail()
    }
    fun close(): Unit {
        presenter.close()
    }
}
