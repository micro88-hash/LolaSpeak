package com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor

import android.os.Build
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
    private val internalAnalytics: InternalAnalyticsInput,
) : CancelSubscriptionInteractorInput, CoroutineScope by MainScope() {

    private var cancellationReasons: List<UserComplaintReasonItem> = listOf(
        UserComplaintReason.TOO_DIFFICULT,
        UserComplaintReason.DOESNT_UNDERSTAND_ME,
        UserComplaintReason.OTHER,
        UserComplaintReason.SUBSCRIBED_ACCIDENTALLY,
        UserComplaintReason.TOO_EXPENSIVE,
        UserComplaintReason.NOT_VALUABLE,
        UserComplaintReason.FOUND_BETTER,
    ).map { UserComplaintReasonItem(it, false) }

    private var reasonText: String = ""

    override fun initialize() {
        presenter.presentCancellationReasons(cancellationReasons)
    }

    override fun reasonSelected(model: UserComplaintReasonItem) {
        cancellationReasons = cancellationReasons.map { item ->
            when {
                item.reason == model.reason -> item.copy(isSelected = !model.isSelected)
                else -> item.copy(isSelected = false)
            }
        }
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
            val selectedReasons = cancellationReasons
                .filter { it.isSelected }
                .map { it.reason.toString() }
            val feedback = CancelSubscriptionFeedbackData(
                appVersion = "12.12.1",
                deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}",
                osVersion = Build.VERSION.RELEASE,
                platform = "Lola Speak",
                reasons = selectedReasons,
                source = Source.SETTINGS.toString(),
                text = reasonText,
            )
            networking.sendSubscriptionCancellationFeedback(feedback)
            internalAnalytics.eventCancelSubscriptionView(1)
        }
        val subscriptionSource = paywallService.getCurrentPaywallInfo()?.subscriptionSource
        if (subscriptionSource == SubscriptionSource.STRIPE ||
            subscriptionSource == SubscriptionSource.FAMILY_ATTACHMENT
        ) {
            presenter.presentWebInstructions()
        } else {
            presenter.presentStoreInstructions()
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
