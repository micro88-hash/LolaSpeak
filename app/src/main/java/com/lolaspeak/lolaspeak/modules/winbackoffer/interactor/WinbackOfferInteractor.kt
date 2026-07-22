package com.lolaspeak.lolaspeak.modules.winbackoffer.interactor

import android.app.Activity
import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.winbackoffer.networking.WinbackOfferNetworkingInput
import com.lolaspeak.lolaspeak.modules.winbackoffer.presenter.WinbackOfferPresenterInput
import com.lolaspeak.lolaspeak.networking.model.cancelsubscription.CancelSubscriptionFeedbackData
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.paywall.model.SubscriptionPurchaseResult
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import com.revenuecat.purchases.Package
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class WinbackOfferInteractor(
    private val presenter: WinbackOfferPresenterInput,
    private val networking: WinbackOfferNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private var activitySource: Source,
    private val episodeName: String,
    private val isFirstOffer: Boolean,
) : WinbackOfferInteractorInput, CoroutineScope by MainScope() {

    private var cancellationReasons: List<UserComplaintReasonItem> = listOf(
        UserComplaintReason.TOO_DIFFICULT,
        UserComplaintReason.DID_NOT_LIKE_THE_QUALITY,
        UserComplaintReason.TOO_EXPENSIVE,
        UserComplaintReason.NOT_READY_TO_SUBSCRIBE,
        UserComplaintReason.TECHNICAL_ISSUES,
    ).map { UserComplaintReasonItem(it, false) }

    private val paywallSessionId: String = UUID.randomUUID().toString()
    private var reasonText: String = ""
    private var startTimeMillis: Long = System.currentTimeMillis()
    private var paywallActivitiesCount: Int = 0

    override fun initialize() {
        if (isFirstOffer) {
            activitySource = Source.WINBACK
            presenter.presentCancellationReasons(cancellationReasons)
        } else {
            presenter.presentLoaderState(true)
            presenter.presentOnlyOffer()
            val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
            presenter.presentOfferTimer(currentPaywallInfo?.offerExpiresMillis ?: 0L)
            trackPaywallOpenEvent()
        }
        processSubscriptionData()
    }

    private fun trackPaywallOpenEvent() {
        launch(Dispatchers.IO) {
            mixpanelAnalytics.PAYWALL_VIEW(
                activitySource,
                PaywallType.WINBACK_OFFER.analyticsName,
                episodeName,
            )
            internalAnalyticsV2.paywallOpen(paywallSessionId, PaywallType.WINBACK_OFFER.analyticsName)
        }
    }

    private fun processSubscriptionData() {
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo != null) {
            val priceFormatter = paywallService.getPriceFormatter(localStorage.currentLanguage)
            val winbackOfferPrice = currentPaywallInfo.prices.winbackOfferPrice
            val fullPrice = priceFormatter.format(winbackOfferPrice)
            val pricePerWeek = priceFormatter.format(winbackOfferPrice / 13.0f)
            presenter.presentDiscountImage(currentPaywallInfo.currentDiscount)
            if (!isFirstOffer) {
                presenter.presentDiscountImageAnimation()
            }
            presenter.presentFullPrice(fullPrice)
            presenter.presentPricePerWeek(pricePerWeek)
            presenter.presentLoaderState(false)
        } else {
            close()
        }
    }

    override fun requestFeedbackScreen() {
        presenter.presentFeedbackScreen()
    }

    override fun reasonTextChanged(text: String) {
        reasonText = text
        checkContinueButton()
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

    override fun requestSubscriptionScreen() {
        launch(Dispatchers.IO) {
            val selectedReasons = cancellationReasons
                .filter { it.isSelected }
                .map { it.reason.toString() }
            val deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}"
            val feedbackData = CancelSubscriptionFeedbackData(
                reasons = selectedReasons,
                text = reasonText,
                osVersion = Build.VERSION.RELEASE,
                appVersion = BuildConfig.VERSION_NAME,
                deviceModel = deviceModel,
                source = Source.WINBACK.toString(),
            )
            networking.sendSubscriptionCancellationFeedback(feedbackData)
        }
        launch(Dispatchers.IO) {
            paywallService.startWinbackTimer()
        }
        startTimeMillis = System.currentTimeMillis()
        trackPaywallOpenEvent()
        presenter.presentOfferTimer(System.currentTimeMillis() + 14_400_000)
        presenter.presentSubscriptionScreen()
        presenter.presentDiscountImageAnimation()
        presenter.presentGratitudeBanner()
    }

    override fun requestPrivacyPolicy() {
        presenter.presentPrivacyPolicy()
    }

    override fun requestTermsAndConditions() {
        presenter.presentTermsAndConditions()
    }

    override fun requestPayment(activity: Activity) {
        paywallActivitiesCount++
        val winbackOfferPackage = paywallService.getCurrentPaywallInfo()?.products?.winbackOfferPackage
        if (winbackOfferPackage != null) {
            mixpanelAnalytics.PAYWALL_PRESS_PURCHASE(
                activitySource,
                PaywallType.WINBACK_OFFER.analyticsName,
                "",
            )
            launch(Dispatchers.IO) {
                val purchaseResult = paywallService.purchaseSubscription(
                    activity,
                    winbackOfferPackage,
                    false,
                    paywallSessionId,
                )
                if (purchaseResult.success) {
                    mixpanelAnalytics.PAYWALL_PURCHASE_COMPLETED(
                        activitySource,
                        PaywallType.WINBACK_OFFER.analyticsName,
                        "",
                    )
                    withContext(Dispatchers.Main) {
                        presenter.presentLoaderState(true)
                    }
                    paywallService.notifyWasSubscribed()
                    withContext(Dispatchers.Main) {
                        presenter.presentSuccessScreen(remoteConfigService.paywallCongratulationUrl)
                        presenter.presentLoaderState(false)
                    }
                    internalAnalytics.eventSubscriptionSuccessful(
                        System.currentTimeMillis() - startTimeMillis,
                        paywallActivitiesCount,
                        activitySource.toString(),
                    )
                }
            }
        }
    }

    override fun trackCloseEvent() {
        mixpanelAnalytics.PAYWALL_CLOSE()
    }

    private fun checkContinueButton() {
        val enabled = reasonText.trim().isNotEmpty() ||
            cancellationReasons.any { it.isSelected }
        presenter.presentFeedbackNextButtonState(enabled)
    }

    override fun close() {
        launch(Dispatchers.IO) {
            val timeInSeconds = (System.currentTimeMillis() - startTimeMillis) / 1000.0f
            internalAnalyticsV2.paywallClose(paywallSessionId, timeInSeconds)
        }
        presenter.close()
    }
}
