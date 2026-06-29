package com.lolaspeak.lolaspeak.modules.shortonboarding.interactor

import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingHelper
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageType
import com.lolaspeak.lolaspeak.modules.shortonboarding.presenter.ShortOnboardingPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class ShortOnboardingInteractor : ShortOnboardingInteractorInput, CoroutineScope {
    private var xi: ,
    private val abTest19: Boolean
    private var currentPageIndex: Int
    private val freeTrialAvailable: Boolean
    private val freeTrialDays: Int
    private val internalAnalytics: InternalAnalyticsInput
    private val isSubscribed: Boolean
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private var pages: List<ShortOnboardingPageItem>
    private val presenter: ShortOnboardingPresenterInput
    private val remoteConfigService: RemoteConfigServiceInput
    private var totalPageCount: Int
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun ShortOnboardingInteractor(presenter: ShortOnboardingPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, internalAnalytics: InternalAnalyticsInput, remoteConfigService: RemoteConfigServiceInput, z: Boolean, z2: Boolean, i: Int): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        internalAnalytics = internalAnalytics
        remoteConfigService = remoteConfigService
        isSubscribed = z
        freeTrialAvailable = z2
        freeTrialDays = i
        pages = emptyList()
        abTest19 = remoteConfigService.getAbTest19()
    }
    fun initialize(): Unit {
        ShortOnboardingPageItem shortOnboardingPageItem
        launch(this, Dispatchers.getIO(), null, ShortOnboardingInteractor$initialize$1(this, null), 2, null)
        val screenScenario: List<ShortOnboardingPageType> = ShortOnboardingHelper.INSTANCE.getScreenScenario()
        val arrayList: ArrayList = ArrayList()
        for (ShortOnboardingPageType shortOnboardingPageType : screenScenario) {
        if (shortOnboardingPageType == ShortOnboardingPageType.FREE_TRIAL_ENABLED) {
        shortOnboardingPageItem = freeTrialAvailable ? ShortOnboardingPageItem(shortOnboardingPageType, freeTrialDays) : null
        } else {
        shortOnboardingPageItem = ShortOnboardingPageItem(shortOnboardingPageType, 0, 2, null)
        if (shortOnboardingPageItem != null) {
        arrayList.add(shortOnboardingPageItem)
        val arrayList2: ArrayList = arrayList
        pages = arrayList2
        totalPageCount = arrayList2.size()
        presenter.displayPages(pages)
    }
    fun requestNextPage(): Unit {
        val i: Int = currentPageIndex + 1
        currentPageIndex = i
        if (i == totalPageCount) {
        if (isSubscribed) {
        presenter.presentLanguagesActivity()
        return
        } else {
        presenter.presentPaywall()
        return
        presenter.presentPage(i)
        val shortOnboardingPageItem: ShortOnboardingPageItem = (ShortOnboardingPageItem) getOrNull(pages, currentPageIndex)
        if ((shortOnboardingPageItem != null ? shortOnboardingPageItem.getType() : null) == ShortOnboardingPageType.WHAT_YOU_GET) {
        presenter.presentWhatYouGetPaging(currentPageIndex)
        if (freeTrialAvailable) {
        val shortOnboardingPageItem2: ShortOnboardingPageItem = (ShortOnboardingPageItem) getOrNull(pages, currentPageIndex)
        if ((shortOnboardingPageItem2 != null ? shortOnboardingPageItem2.getType() : null) == ShortOnboardingPageType.FREE_TRIAL_ENABLED) {
        presenter.presentFreeTrialEnabled(currentPageIndex)
    }
    fun requestPrevPage(): Unit {
        /*
        r3 = this
        val r0: Boolean = r3.freeTrialAvailable
        if (r0 == 0) goto Ld
        val r0: Int = r3.currentPageIndex
        val r1: Int = r3.totalPageCount
        r2 = 1
        val r1: Int = r1 - r2
        if (r0 != r1) goto Ld
        goto Le
        Ld:
        r2 = 0
        Le:
        val r0: Int = r3.currentPageIndex
        if (r0 <= 0) goto L1d
        if (r2 != 0) goto L1d
        val r0: Int = r0 + (-1)
        r3.currentPageIndex = r0
        val r3: ShortOnboardingPresenterInput = r3.presenter
        r3.presentPage(r0)
        L1d:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.shortonboarding.interactor.ShortOnboardingInteractor.requestPrevPage():void")
    }
}
