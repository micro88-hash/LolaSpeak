package com.lolaspeak.lolaspeak.modules.familyplanlist.presenter

import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput
import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import java.lang.ref.WeakReference
import java.util.List
class FamilyPlanListPresenter : FamilyPlanListPresenterInput {
    private var xi: ,
    fun FamilyPlanListPresenter(activity: WeakReference<FamilyPlanListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val familyPlanListActivityInput: FamilyPlanListActivityInput = activity.get()
        if (familyPlanListActivityInput != null) {
        familyPlanListActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val familyPlanListActivityInput: FamilyPlanListActivityInput = activity.get()
        if (familyPlanListActivityInput != null) {
        familyPlanListActivityInput.displayLoaderState(visible)
    }
    fun presentAccountIcons(accountIcons: List<FamilyPlanAccountIcon>): Unit {
        val familyPlanListActivityInput: FamilyPlanListActivityInput = activity.get()
        if (familyPlanListActivityInput != null) {
        familyPlanListActivityInput.displayAccountIcons(accountIcons)
    }
    fun presentUsageText(usedAmount: Int, totalAmount: Int): Unit {
        val familyPlanListActivityInput: FamilyPlanListActivityInput = activity.get()
        if (familyPlanListActivityInput != null) {
        familyPlanListActivityInput.displayUsageText(usedAmount, totalAmount)
    }
    fun presentAccountItems(accounts: List<FamilyPlanAccount>): Unit {
        val familyPlanListActivityInput: FamilyPlanListActivityInput = activity.get()
        if (familyPlanListActivityInput != null) {
        familyPlanListActivityInput.displayAccountItems(accounts)
    }
    fun presentAddButtonState(enabled: Boolean): Unit {
        val familyPlanListActivityInput: FamilyPlanListActivityInput = activity.get()
        if (familyPlanListActivityInput != null) {
        familyPlanListActivityInput.displayAddButtonState(enabled)
    }
    fun presentAddAccount(): Unit {
        val familyPlanListActivityInput: FamilyPlanListActivityInput = activity.get()
        if (familyPlanListActivityInput != null) {
        familyPlanListActivityInput.displayAddAccount()
    }
}
