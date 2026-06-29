package com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor

import com.lolaspeak.lolaspeak.modules.cancelsubscription.networking.CancelSubscriptionNetworkingInput
import com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.PaywallInfo
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class CancelSubscriptionInteractor : CancelSubscriptionInteractorInput, CoroutineScope {
    private var xi: ,
    private var cancellationReasons: List<UserComplaintReasonItem>
    private val internalAnalytics: InternalAnalyticsInput
    private val networking: CancelSubscriptionNetworkingInput
    private val paywallService: PaywallServiceInput
    private val presenter: CancelSubscriptionPresenterInput
    private var reasonText: String
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun CancelSubscriptionInteractor(presenter: CancelSubscriptionPresenterInput, networking: CancelSubscriptionNetworkingInput, paywallService: PaywallServiceInput, internalAnalytics: InternalAnalyticsInput): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        paywallService = paywallService
        internalAnalytics = internalAnalytics
        val listOf: List = listOf((Object[]) UserComplaintReason[]{UserComplaintReason.TOO_DIFFICULT, UserComplaintReason.DOESNT_UNDERSTAND_ME, UserComplaintReason.OTHER, UserComplaintReason.SUBSCRIBED_ACCIDENTALLY, UserComplaintReason.TOO_EXPENSIVE, UserComplaintReason.NOT_VALUABLE, UserComplaintReason.FOUND_BETTER})
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(listOf, 10))
        val it: Iterator = listOf.iterator()
        while (it.hasNext()) {
        arrayList.add(UserComplaintReasonItem((UserComplaintReason) it.next(), false))
        cancellationReasons = arrayList
        reasonText = ""
    }
    fun initialize(): Unit {
        presenter.presentCancellationReasons(cancellationReasons)
    }
    fun reasonSelected(model: UserComplaintReasonItem): Unit {
        Object obj
        val list: List = toList(cancellationReasons)
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator = list.iterator()
        while (true) {
        obj = null
        if (!it.hasNext()) {
        break
        } else {
        arrayList.add(UserComplaintReasonItem.copy$default((UserComplaintReasonItem) it.next(), null, false, 3, null))
        val arrayList2: ArrayList = arrayList
        cancellationReasons = arrayList2
        val it2: Iterator = arrayList2.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next: Any = it2.next()
        if (((UserComplaintReasonItem) next).getReason() == model.getReason()) {
        obj = next
        break
        val userComplaintReasonItem: UserComplaintReasonItem = (UserComplaintReasonItem) obj
        if (userComplaintReasonItem != null) {
        userComplaintReasonItem.setSelected(!model.isSelected())
        presenter.presentCancellationReasons(cancellationReasons)
        checkContinueButton()
    }
    fun reasonTextChanged(text: String): Unit {
        reasonText = text
        checkContinueButton()
    }
    fun requestContinue(): Unit {
        presenter.presentConfirmationAlert()
    }
    fun continueCancellation(): Unit {
        launch(this, Dispatchers.getIO(), null, CancelSubscriptionInteractor$continueCancellation$1(this, null), 2, null)
        val currentPaywallInfo: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if ((currentPaywallInfo != null ? currentPaywallInfo.getSubscriptionSource() : null) != SubscriptionSource.STRIPE) {
        val currentPaywallInfo2: PaywallInfo = paywallService.getCurrentPaywallInfo()
        if ((currentPaywallInfo2 != null ? currentPaywallInfo2.getSubscriptionSource() : null) != SubscriptionSource.FAMILY_ATTACHMENT) {
        presenter.presentStoreInstructions()
        return
        presenter.presentWebInstructions()
    }
    fun requestGooglePlayStartScreen(): Unit {
        launch(this, Dispatchers.getIO(), null, CancelSubscriptionInteractor$requestGooglePlayStartScreen$1(this, null), 2, null)
        presenter.presentGooglePlayStartScreen()
    }
    fun checkContinueButton(): Unit {
        boolean z
        if (trim((CharSequence) reasonText).toString().length() <= 0) {
        val list: List<UserComplaintReasonItem> = cancellationReasons
        if (!(list instanceof Collection) || !list.isEmpty()) {
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((UserComplaintReasonItem) it.next()).isSelected()) {
        z = false
        presenter.presentContinueButtonState(z)
        z = true
        presenter.presentContinueButtonState(z)
    }
    fun close(): Unit {
        presenter.close()
    }
}
