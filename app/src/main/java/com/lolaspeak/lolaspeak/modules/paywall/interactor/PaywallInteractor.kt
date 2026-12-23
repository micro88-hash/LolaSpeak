package com.lolaspeak.lolaspeak.modules.paywall.interactor

import android.app.Activity
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.paywall.presenter.PaywallPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2Input
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.remoteconfig.RemoteConfigServiceInput
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PaywallInteractor(
    private val presenter: PaywallPresenterInput,
    private val paywallService: PaywallServiceInput,
    private val internalAnalytics: InternalAnalyticsInput,
    private val internalAnalyticsV2: InternalAnalyticsV2Input,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val remoteConfigService: RemoteConfigServiceInput,
    private val activitySource: Source,
    private val episodeName: String
) : PaywallInteractorInput, CoroutineScope by MainScope() {

    private val paywallSessionId: String = UUID.randomUUID().toString()
    private val startTimeMillis: Long = System.currentTimeMillis()
    private var paywallActivitiesCount: Int = 0
    private var scrollEventTracked: Boolean = false
    private val isDualOptionPaywall: Boolean = true
    private val isWeeklyThreeMonthTest: Boolean by lazy { remoteConfigService.getAbTest19() }
    private var offerDuration: OfferDuration = OfferDuration.ANNUAL

    override fun initialize() {
        // The plans page is removed: leave through the normal close path, which still hands over to the
        // next screen (short onboarding -> main, first launch -> broadcast) and returns to the caller otherwise.
        if (!com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity.PLANS_PAGE_ENABLED) {
            requestClose()
            return
        }
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        // TODO: make paywall type to be Special Offer with 3 months duration
        //val paywallType = currentPaywallInfo?.paywallType ?: PaywallType.NONE
        val paywallType = PaywallType.SPECIAL_OFFER
        val annualFreeTrialAvailable = currentPaywallInfo?.annualFreeTrial?.isAvailable == true
        offerDuration = OfferDuration.THREE_MONTH
        //offerDuration = if (isWeeklyThreeMonthTest && annualFreeTrialAvailable) {
        //    OfferDuration.THREE_MONTH
        //} else {
        //    OfferDuration.ANNUAL
        //}
        launch(Dispatchers.IO) {
            mixpanelAnalytics.PAYWALL_VIEW(activitySource, paywallType.analyticsName, episodeName)
            internalAnalyticsV2.paywallOpen(paywallSessionId, paywallType.analyticsName)
        }
        when (paywallType) {
            PaywallType.FREE_TRIAL -> {
                presenter.presentFullPriceOfferScreen(annualFreeTrialAvailable, isDualOptionPaywall)
            }
            PaywallType.SPECIAL_OFFER -> {
                presenter.presentSpecialOfferScreen()
                val offerExpiresMillis = currentPaywallInfo?.offerExpiresMillis ?: 0L
                if (offerExpiresMillis > 0) {
                    presenter.presentOfferTimer(offerExpiresMillis)
                }
            }
            PaywallType.BEST_OFFER -> {
                launch(Dispatchers.IO) {
                    paywallService.cancelPersonalOffer()
                }
                presenter.presentBestOfferScreen()
            }
            else -> {
                requestClose()
                return
            }
        }
        processSubscriptionData()
    }

    private fun processSubscriptionData() {
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo == null) {
            requestClose()
            return
        }
        val priceFormatter = paywallService.getPriceFormatter(localStorage.currentLanguage)
        val annualFreeTrialAvailable = currentPaywallInfo.annualFreeTrial.isAvailable
        val weeklyThreeMonthVariant = isWeeklyThreeMonthTest && annualFreeTrialAvailable
        val shortPrice = if (currentPaywallInfo.paywallType != PaywallType.FREE_TRIAL) {
            currentPaywallInfo.prices.baseMonthlyPrice
        } else if (weeklyThreeMonthVariant) {
            currentPaywallInfo.prices.baseWeeklyPrice
        } else {
            currentPaywallInfo.prices.baseThreeMonthPrice
        }
        val shortPriceText = priceFormatter.format(shortPrice)
        val longPrice = when (currentPaywallInfo.paywallType) {
            PaywallType.FREE_TRIAL -> if (weeklyThreeMonthVariant) {
                currentPaywallInfo.prices.baseThreeMonthPrice
            } else {
                currentPaywallInfo.prices.baseAnnualPrice
            }
            PaywallType.SPECIAL_OFFER -> currentPaywallInfo.prices.specialOfferPrice
            PaywallType.BEST_OFFER -> currentPaywallInfo.prices.bestOfferPrice
            else -> 0f
        }
        val longPriceText = priceFormatter.format(longPrice)
        val baseAnnualPriceText = priceFormatter.format(currentPaywallInfo.prices.baseAnnualPrice)
        when (currentPaywallInfo.paywallType) {
            PaywallType.FREE_TRIAL -> {
                if (weeklyThreeMonthVariant) {
                    val weeklyPriceText = priceFormatter.format(shortPrice)
                    val threeMonthPerWeekText = priceFormatter.format(longPrice / 13f)
                    presenter.presentFullPriceOfferData(
                        OfferDuration.WEEKLY,
                        shortPriceText,
                        weeklyPriceText,
                        currentPaywallInfo.weeklyFreeTrial.days,
                        OfferDuration.THREE_MONTH,
                        longPriceText,
                        threeMonthPerWeekText,
                        currentPaywallInfo.threeMonthFreeTrial.days,
                        remoteConfigService.showLongSubscribeButtonText()
                    )
                    presenter.presentFreeTrialContinueButton(
                        currentPaywallInfo.threeMonthFreeTrial.days,
                        remoteConfigService.showLongSubscribeButtonText()
                    )
                } else {
                    val threeMonthPerMonthText = priceFormatter.format(shortPrice / 3f)
                    val annualPerMonthText = priceFormatter.format(longPrice / 12f)
                    presenter.presentFullPriceOfferData(
                        OfferDuration.THREE_MONTH,
                        shortPriceText,
                        threeMonthPerMonthText,
                        currentPaywallInfo.threeMonthFreeTrial.days,
                        OfferDuration.ANNUAL,
                        longPriceText,
                        annualPerMonthText,
                        currentPaywallInfo.annualFreeTrial.days,
                        remoteConfigService.showLongSubscribeButtonText()
                    )
                    if (annualFreeTrialAvailable) {
                        presenter.presentFreeTrialContinueButton(
                            currentPaywallInfo.annualFreeTrial.days,
                            remoteConfigService.showLongSubscribeButtonText()
                        )
                    } else {
                        presenter.presentSubscribeButton()
                    }
                }
            }
            PaywallType.SPECIAL_OFFER -> {
                val monthlyPriceText = priceFormatter.format(longPrice / 12f)
                presenter.presentDiscountAnimation(paywallService.getCurrentPaywallInfo()?.currentDiscount ?: 0)
                presenter.presentSpecialOfferData(
                    OfferDuration.MONTHLY,
                    shortPriceText,
                    OfferDuration.ANNUAL,
                    longPriceText,
                    baseAnnualPriceText,
                    monthlyPriceText
                )
            }
            PaywallType.BEST_OFFER -> {
                presenter.presentDiscountAnimation(paywallService.getCurrentPaywallInfo()?.currentDiscount ?: 0)
                presenter.presentBestOfferData(longPriceText, baseAnnualPriceText)
            }
            else -> Unit
        }
    }

    override fun requestPayment(activity: Activity) {
        paywallActivitiesCount++
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        val productPackage = when (offerDuration) {
            OfferDuration.WEEKLY -> currentPaywallInfo?.products?.baseWeeklyPackage
            OfferDuration.MONTHLY -> currentPaywallInfo?.products?.baseMonthlyPackage
            OfferDuration.THREE_MONTH -> currentPaywallInfo?.products?.baseThreeMonthPackage
            OfferDuration.ANNUAL -> when (currentPaywallInfo?.paywallType) {
                PaywallType.FREE_TRIAL -> currentPaywallInfo.products.baseAnnualPackage
                PaywallType.SPECIAL_OFFER -> currentPaywallInfo.products.specialOfferPackage
                PaywallType.BEST_OFFER -> currentPaywallInfo.products.bestOfferPackage
                else -> null
            }
        } ?: return
        val paywallType = currentPaywallInfo?.paywallType ?: PaywallType.NONE
        mixpanelAnalytics.PAYWALL_PRESS_PURCHASE(
            activitySource,
            paywallType.analyticsName,
            offerDuration.name
        )
        launch(Dispatchers.IO) {
            val isFreeTrialAvailable = currentPaywallInfo?.annualFreeTrial?.isAvailable == true
            val isFreeTrialType = paywallType == PaywallType.FREE_TRIAL
            val purchaseResult = paywallService.purchaseSubscription(
                activity,
                productPackage,
                isFreeTrialType && isFreeTrialAvailable,
                paywallSessionId
            )
            if (purchaseResult.success) {
                mixpanelAnalytics.PAYWALL_PURCHASE_COMPLETED(
                    activitySource,
                    paywallType.analyticsName,
                    offerDuration.name
                )
                withContext(Dispatchers.Main) {
                    presenter.setActivityResult(-1)
                    presenter.hidePaywallOptions()
                    presenter.presentSuccessScreen(remoteConfigService.paywallCongratulationUrl)
                }
                paywallService.notifyWasSubscribed()
                internalAnalytics.eventSubscriptionSuccessful(
                    System.currentTimeMillis() - startTimeMillis,
                    paywallActivitiesCount,
                    activitySource.toString()
                )
            } else if (purchaseResult.userCancelled &&
                (activitySource == Source.FIRST_LAUNCH || activitySource == Source.SHORT_ONBOARDING)
            ) {
                withContext(Dispatchers.Main) {
                    presenter.presentNormalCloseButtons()
                }
            }
        }
    }

    override fun requestPaywallOptionsModal() {
        presenter.presentPaywallOptionsModal()
    }

    override fun requestOfferByDuration(offerDuration: OfferDuration) {
        val isSameDuration = this.offerDuration == offerDuration
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType ?: PaywallType.NONE
        mixpanelAnalytics.PAYWALL_TAPPED_OPTION(
            activitySource,
            paywallType.analyticsName,
            episodeName,
            this.offerDuration.name,
            isSameDuration
        )
        if (isSameDuration) {
            presenter.presentRepeatTap()
        } else {
            paywallActivitiesCount++
            this.offerDuration = offerDuration
        }
    }

    override fun resetOfferDuration() {
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        val annualFreeTrialAvailable = currentPaywallInfo?.annualFreeTrial?.isAvailable == true
        val useThreeMonth = isWeeklyThreeMonthTest && annualFreeTrialAvailable
        if (isDualOptionPaywall && annualFreeTrialAvailable) {
            if (currentPaywallInfo?.paywallType != PaywallType.SPECIAL_OFFER) {
                return
            }
        }
        offerDuration = if (useThreeMonth) OfferDuration.THREE_MONTH else OfferDuration.ANNUAL
    }

    override fun requestPrivacyPolicy() {
        presenter.presentPrivacyPolicy()
    }

    override fun requestTermsAndConditions() {
        presenter.presentTermsAndConditions()
    }

    override fun closeButtonClick() {
        mixpanelAnalytics.PAYWALL_CLOSE()
        if (paywallService.getCurrentPaywallInfo()?.paywallType == PaywallType.BEST_OFFER) {
            presenter.presentConfirmationAlert()
        } else {
            requestClose()
        }
    }

    override fun requestClose() {
        trackCloseEvent()
        launch(Dispatchers.Main) {
            if (activitySource == Source.SHORT_ONBOARDING) {
                presenter.presentFirstLaunchLanguage()
            } else if (activitySource == Source.FIRST_LAUNCH) {
                presenter.presentFirstPaywallClosedBroadcast()
            }
            presenter.closeActivity()
        }
    }

    private fun trackCloseEvent() {
        launch(Dispatchers.IO) {
            val timeInSeconds = (System.currentTimeMillis() - startTimeMillis) / 1000f
            internalAnalyticsV2.paywallClose(paywallSessionId, timeInSeconds)
        }
    }

    override fun onScroll() {
        if (scrollEventTracked) return
        scrollEventTracked = true
        mixpanelAnalytics.PAYWALL_SCROLL()
    }

    override fun requestPriceAndDurationTextUpdate(offerDuration: OfferDuration) {
        val currentPaywallInfo = paywallService.getCurrentPaywallInfo()
        if (currentPaywallInfo?.paywallType != PaywallType.FREE_TRIAL) return
        val priceFormatter = paywallService.getPriceFormatter(localStorage.currentLanguage)
        val priceText = when (offerDuration) {
            OfferDuration.WEEKLY -> priceFormatter.format(currentPaywallInfo.prices.baseWeeklyPrice)
            OfferDuration.MONTHLY -> priceFormatter.format(currentPaywallInfo.prices.baseMonthlyPrice)
            OfferDuration.THREE_MONTH -> priceFormatter.format(currentPaywallInfo.prices.baseThreeMonthPrice)
            OfferDuration.ANNUAL -> priceFormatter.format(currentPaywallInfo.prices.baseAnnualPrice)
        }
        val trialDays = when (offerDuration) {
            OfferDuration.WEEKLY -> currentPaywallInfo.weeklyFreeTrial.days
            OfferDuration.MONTHLY -> 0
            OfferDuration.THREE_MONTH -> currentPaywallInfo.threeMonthFreeTrial.days
            OfferDuration.ANNUAL -> currentPaywallInfo.annualFreeTrial.days
        }
        presenter.presentPriceAndDurationText(trialDays, priceText, offerDuration)
        if (trialDays > 0) {
            presenter.presentFreeTrialContinueButton(
                trialDays,
                remoteConfigService.showLongSubscribeButtonText()
            )
        } else {
            presenter.presentSubscribeButton()
        }
    }
}
