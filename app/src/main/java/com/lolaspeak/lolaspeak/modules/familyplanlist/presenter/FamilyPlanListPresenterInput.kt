package com.lolaspeak.lolaspeak.modules.familyplanlist.presenter

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import java.util.List
interface FamilyPlanListPresenterInput {

    fun close(): Unit
    fun presentAccountIcons(accountIcons: List<FamilyPlanAccountIcon>): Unit
    fun presentAccountItems(accounts: List<FamilyPlanAccount>): Unit
    fun presentAddAccount(): Unit
    fun presentAddButtonState(enabled: Boolean): Unit
    fun presentLoaderState(visible: Boolean): Unit
    fun presentUsageText(usedAmount: Int, totalAmount: Int): Unit
}
