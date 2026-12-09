package com.lolaspeak.lolaspeak.modules.familyplanlist.interactor

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworkingInput
import com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FamilyPlanListInteractor(
    private val presenter: FamilyPlanListPresenterInput,
    private val networking: FamilyPlanListNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : FamilyPlanListInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    override fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val response = networking.getFamilyplanData()
            if (response != null) {
                withContext(Dispatchers.Main) {
                    showFamilyPlansData(response)
                    presenter.presentLoaderState(false)
                }
            } else {
                close()
            }
        }
    }

    private fun showFamilyPlansData(response: FamilyPlanDataResponse) {
        val accountIcons = (0 until response.totalAmount).map { index ->
            val account = response.accounts.getOrNull(index)
            FamilyPlanAccountIcon(account?.state)
        }
        presenter.presentAccountIcons(accountIcons)
        presenter.presentUsageText(response.usedAmount, response.totalAmount)
        presenter.presentAccountItems(response.accounts)
        presenter.presentAddButtonState(response.usedAmount < response.totalAmount)
    }

    override fun requestDeleteAccount(account: FamilyPlanAccount) {
        launch(Dispatchers.IO) {
            val response = networking.deleteFamilyPlanAccount(account.id)
            if (response != null && response.ok) {
                initialize()
            }
        }
    }

    override fun requestAddAccount() {
        presenter.presentAddAccount()
    }

    override fun close() {
        presenter.close()
    }
}
