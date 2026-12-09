package com.lolaspeak.lolaspeak.modules.userloginmodal.interactor

import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.userloginmodal.presenter.UserLoginModalPresenterInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import java.util.Locale
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UserLoginModalInteractor(
    private val presenter: UserLoginModalPresenterInput,
    private val localStorage: LocalStorageInput,
    private val remoteConfigService: RemoteConfigServiceInput
) : UserLoginModalInteractorInput, CoroutineScope by MainScope() {

    private val isLolaSpeakApp: Boolean = true
    private val user: UserInput = User()

    override fun initialize() {
        presenter.presentHeaderUI(isLolaSpeakApp)
    }

    override fun requestAuthorization(email: String, packageName: String) {
        if (ValidationHelper.isValidEmail(email)) {
            presenter.presentButtonLoader(true, isLolaSpeakApp)
            presenter.presentHideKeyboard()
            val reviewAccount = remoteConfigService.getReviewAccounts().firstOrNull { account ->
                account.email.lowercase(Locale.ROOT) ==
                    email.trim().lowercase(Locale.ROOT)
            }
            if (reviewAccount != null) {
                launch(Dispatchers.IO) {
                    if (user.authorize()) {
                        localStorage.reviewAccountEmail = reviewAccount.email
                        withContext(Dispatchers.Main) {
                            presenter.presentMainActivity()
                        }
                    } else {
                        withContext(Dispatchers.Main) {
                            presenter.presentButtonLoader(false, isLolaSpeakApp)
                        }
                    }
                }
                return
            }
            user.sendSignInLink(
                email,
                packageName,
                object : UserInput.AuthorizationCallback {
                    override fun success() {
                        localStorage.emailLinkAuthorization = email
                        presenter.presentButtonLoader(false, isLolaSpeakApp)
                        presenter.presentSuccessEmailSent(email)
                    }

                    override fun failure(e: Exception) {
                        presenter.presentButtonLoader(false, isLolaSpeakApp)
                    }
                }
            )
        } else {
            presenter.presentIncorrectEmail()
        }
    }

    override fun close() {
        presenter.close()
    }
}
