package com.lolaspeak.lolaspeak.modules.giftactivation.interactor

import com.lolaspeak.lolaspeak.modules.giftactivation.networking.GiftActivationNetworkingInput
import com.lolaspeak.lolaspeak.modules.giftactivation.presenter.GiftActivationPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GiftActivationInteractor(
    private val presenter: GiftActivationPresenterInput,
    private val networking: GiftActivationNetworkingInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : GiftActivationInteractorInput, CoroutineScope by MainScope() {

    private var isLoading = AtomicBoolean(false)

    override fun close() {
        presenter.close()
    }

    override fun requestCodeActivation(code: String) {
        if (isLoading.get()) {
            return
        }
        isLoading.set(true)
        presenter.presentApplyButtonState(true)
        launch(Dispatchers.IO) {
            val response = networking.activateGiftCode(code)
            withContext(Dispatchers.Main) {
                if (response != null) {
                    if (response.result) {
                        presenter.presentSuccessDialog(response.totalMonths)
                    } else {
                        presenter.presentFailedDialog()
                    }
                } else {
                    presenter.presentFailedDialog()
                }
                presenter.presentApplyButtonState(false)
            }
            isLoading.set(false)
        }
    }

    override fun requestSuccessScreen() {
        val successVideoUrl = remoteConfigService.paywallCongratulationUrl
        presenter.presentSuccessScreen(successVideoUrl)
    }

    override fun requestJourneyScreen() {
        presenter.presentJourneyScreen()
    }
}
