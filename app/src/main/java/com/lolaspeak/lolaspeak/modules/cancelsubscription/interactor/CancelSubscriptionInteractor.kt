package com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor

import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.cancelsubscription.networking.CancelSubscriptionNetworkingInput
import com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter.CancelSubscriptionPresenterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionSource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class CancelSubscriptionInteractor(
    private val presenter: CancelSubscriptionPresenterInput,
    private val networking: CancelSubscriptionNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val internalAnalytics: InternalAnalyticsInput
) : CancelSubscriptionInteractorInput, CoroutineScope by MainScope() {

    private var cancellationReasons: List<UserComplaintReasonItem> = listOf(
        UserComplaintReason.TOO_DIFFICULT,
        UserComplaintReason.DOESNT_UNDERSTAND_ME,
        UserComplaintReason.OTHER,
        UserComplaintReason.SUBSCRIBED_ACCIDENTALLY,
        UserComplaintReason.TOO_EXPENSIVE,
        UserComplaintReason.NOT_VALUABLE,
        UserComplaintReason.FOUND_BETTER
    ).map { UserComplaintReasonItem(it, false) }

    private var reasonText: String = ""

    override fun initialize() {
        presenter.presentCancellationReasons(cancellationReasons)
    }

    override fun reasonSelected(model: UserComplaintReasonItem) {
        cancellationReasons = cancellationReasons.toList().map { it.copy() }
        cancellationReasons.firstOrNull { it.reason == model.reason }?.isSelected = !model.isSelected
        presenter.presentCancellationReasons(cancellationReasons)
        checkContinueButton()
    }

    override fun reasonTextChanged(text: String) {
        reasonText = text
        checkContinueButton()
    }

    override fun requestContinue() {
        presenter.presentConfirmationAlert()
    }

    override fun continueCancellation() {
        launch(Dispatchers.IO) {
            val cancellationFeedback = CancelSubscriptionFeedbackData(
                reasons = cancellationReasons.filter { it.isSelected }.map { it.reason.toString() },
                text = reasonText,
                osVersion = Build.VERSION.RELEASE,
                appVersion = BuildConfig.VERSION_NAME,
                deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}",
                source = Source.SETTINGS.toString()
            )
            networking.sendSubscriptionCancellationFeedback(cancellationFeedback)
            internalAnalytics.eventCancelSubscriptionView(1)
        }
        if (paywallService.getCurrentPaywallInfo()?.subscriptionSource != SubscriptionSource.STRIPE) {
            if (paywallService.getCurrentPaywallInfo()?.subscriptionSource == SubscriptionSource.FAMILY_ATTACHMENT) {
                presenter.presentWebInstructions()
            } else {
                presenter.presentStoreInstructions()
            }
        } else {
            presenter.presentWebInstructions()
        }
    }

    override fun requestGooglePlayStartScreen() {
        launch(Dispatchers.IO) {
            internalAnalytics.eventCancelSubscriptionView(2)
        }
        presenter.presentGooglePlayStartScreen()
    }

    private fun checkContinueButton() {
        val enabled = reasonText.trim().isNotEmpty() ||
            cancellationReasons.any { it.isSelected }
        presenter.presentContinueButtonState(enabled)
    }

    override fun close() {
        presenter.close()
    }
}
