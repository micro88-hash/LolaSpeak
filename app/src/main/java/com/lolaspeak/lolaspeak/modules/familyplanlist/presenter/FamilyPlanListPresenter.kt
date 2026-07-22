package com.lolaspeak.lolaspeak.modules.familyplanlist.presenter

import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import java.lang.ref.WeakReference

class FamilyPlanListPresenter(
    private val activity: WeakReference<FamilyPlanListActivityInput>
) : FamilyPlanListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentAccountIcons(accountIcons: List<FamilyPlanAccountIcon>) {
        activity.get()?.displayAccountIcons(accountIcons)
    }

    override fun presentUsageText(usedAmount: Int, totalAmount: Int) {
        activity.get()?.displayUsageText(usedAmount, totalAmount)
    }

    override fun presentAccountItems(accounts: List<FamilyPlanAccount>) {
        activity.get()?.displayAccountItems(accounts)
    }

    override fun presentAddButtonState(enabled: Boolean) {
        activity.get()?.displayAddButtonState(enabled)
    }

    override fun presentAddAccount() {
        activity.get()?.displayAddAccount()
    }
}
