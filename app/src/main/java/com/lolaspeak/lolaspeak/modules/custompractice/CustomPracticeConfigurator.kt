package com.lolaspeak.lolaspeak.modules.custompractice

import android.app.Application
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
    private var xi: ,
    private var customPracticeRouter: CustomPracticeRouter
    private var customPracticePresenter: CustomPracticePresenter
    private var application: Application
    private var application2: Application
    fun getSearchText(activity: CustomPracticeActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(CustomPracticeActivity.SEARCH_TEXT_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getSelectedTab(activity: CustomPracticeActivity): AiTabLayoutItemType {
        val intExtra: Int = activity.getIntent().getIntExtra(CustomPracticeActivity.SELECTED_TAB_EXTRA, -1)
        return intExtra >= 0 ? AiTabLayoutItemType.INSTANCE.getByPosition(intExtra) : AiTabLayoutItemType.AI_CHAT
    }
}
