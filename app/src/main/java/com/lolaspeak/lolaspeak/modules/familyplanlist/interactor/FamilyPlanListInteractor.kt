package com.lolaspeak.lolaspeak.modules.familyplanlist.interactor

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon
import com.lolaspeak.lolaspeak.modules.familyplanlist.networking.FamilyPlanListNetworkingInput
import com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanDataResponse
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import io.sentry.protocol.Response
import java.util.ArrayList
import java.util.Iterator
import java.util.concurrent.CancellationException
import kotlin.collections.CollectionsKt
import kotlin.collections.IntIterator
import kotlin.coroutines.CoroutineContext
import kotlin.ranges.IntRange
import kotlin.ranges.RangesKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
class FamilyPlanListInteractor : FamilyPlanListInteractorInput, CoroutineScope {
    private var xi: ,
    private var initializationJob: Job
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: FamilyPlanListNetworkingInput
    private val presenter: FamilyPlanListPresenterInput
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FamilyPlanListInteractor(presenter: FamilyPlanListPresenterInput, networking: FamilyPlanListNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
    }
    fun initialize(): Unit {
        Job launch$default
        val job: Job = initializationJob
        if (job != null) {
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null)
        launch$default = launch(this, Dispatchers.getIO(), null, FamilyPlanListInteractor$initialize$1(this, null), 2, null)
        initializationJob = launch$default
    }
    fun showFamilyPlansData(response: FamilyPlanDataResponse): Unit {
        val until: IntRange = RangesKt.until(0, response.getTotalAmount())
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(until, 10))
        val it: Iterator<Integer> = until.iterator()
        while (it.hasNext()) {
        val familyPlanAccount: FamilyPlanAccount = (FamilyPlanAccount) getOrNull(response.getAccounts(), ((IntIterator) it).nextInt())
        arrayList.add(FamilyPlanAccountIcon(familyPlanAccount != null ? familyPlanAccount.getState() : null))
        presenter.presentAccountIcons(arrayList)
        presenter.presentUsageText(response.getUsedAmount(), response.getTotalAmount())
        presenter.presentAccountItems(response.getAccounts())
        presenter.presentAddButtonState(response.getUsedAmount() < response.getTotalAmount())
    }
    fun requestDeleteAccount(account: FamilyPlanAccount): Unit {
        launch(this, Dispatchers.getIO(), null, FamilyPlanListInteractor$requestDeleteAccount$1(this, account, null), 2, null)
    }
    fun requestAddAccount(): Unit {
        presenter.presentAddAccount()
    }
    fun close(): Unit {
        presenter.close()
    }
}
