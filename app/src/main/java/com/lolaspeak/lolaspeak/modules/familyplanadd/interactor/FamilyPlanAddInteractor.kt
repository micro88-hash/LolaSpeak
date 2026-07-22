package com.lolaspeak.lolaspeak.modules.familyplanadd.interactor

import com.lolaspeak.lolaspeak.helpers.ValidationHelper
import com.lolaspeak.lolaspeak.modules.familyplanadd.networking.FamilyPlanAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.familyplanadd.presenter.FamilyPlanAddPresenterInput
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccountRequest
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class FamilyPlanAddInteractor(
    private val presenter: FamilyPlanAddPresenterInput,
    private val networking: FamilyPlanAddNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : FamilyPlanAddInteractorInput, CoroutineScope by MainScope() {

    private val requestInProgress = AtomicBoolean(false)

    override fun requestAddAccount(text: String) {
        if (requestInProgress.get()) {
            return
        }
        val email = text.trim()
        if (ValidationHelper.isValidEmail(email)) {
            presenter.presentButtonLoader(true)
            presenter.presentHideKeyboard()
            launch(Dispatchers.IO) {
                requestInProgress.set(true)
                networking.addFamilyPlanAccount(FamilyPlanAccountRequest(email))
                close()
            }
        } else {
            presenter.presentIncorrectEmailBanner()
        }
    }

    override fun close() {
        presenter.close()
    }
}
