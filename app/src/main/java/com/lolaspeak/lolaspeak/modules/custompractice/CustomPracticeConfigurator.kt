package com.lolaspeak.lolaspeak.modules.custompractice

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity
import com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractor
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.networking.CustomPracticeNetworking
import com.lolaspeak.lolaspeak.modules.custompractice.presenter.CustomPracticePresenter
import com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.paywall.PaywallService
import java.lang.ref.WeakReference

object CustomPracticeConfigurator {
    fun configure(activity: CustomPracticeActivity) {
        val customPracticeRouter = CustomPracticeRouter(WeakReference(activity))
        val customPracticePresenter = CustomPracticePresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            CustomPracticeInteractor(
                customPracticePresenter,
                CustomPracticeNetworking(NetworkApi.INSTANCE.service),
                PaywallService(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics,
                getSearchText(activity),
                getSelectedTab(activity)
            ),
            customPracticeRouter
        )
    }

    private fun getSearchText(activity: CustomPracticeActivity): String {
        return activity.intent.getStringExtra(CustomPracticeActivity.SEARCH_TEXT_EXTRA) ?: ""
    }

    private fun getSelectedTab(activity: CustomPracticeActivity): AiTabLayoutItemType {
        val intExtra = activity.intent.getIntExtra(CustomPracticeActivity.SELECTED_TAB_EXTRA, -1)
        return if (intExtra >= 0) {
            AiTabLayoutItemType.getByPosition(intExtra)
        } else {
            AiTabLayoutItemType.AI_CHAT
        }
    }
}
