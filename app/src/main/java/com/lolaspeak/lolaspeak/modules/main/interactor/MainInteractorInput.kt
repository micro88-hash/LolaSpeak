package com.lolaspeak.lolaspeak.modules.main.interactor

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource

interface MainInteractorInput {
    fun requestNavigationState(state: TabItemState)
    fun initialize()
    fun checkOnboardingOnNewIntent()
    fun requestContinueWithoutUpdate()
    fun requestAuthorizeByEmailLink(emailLink: Uri)
    fun hideLoader()
    fun successScreenVideoFinished()
    fun requestUpdate()
    fun trackApplicationOpenedFromNotificationEvent(notificationText: String)
    fun stopLoaderAnimation()
    fun requestPaywallUpdate()
    fun paywallBadgeTimeExpired()
    fun requestPaywall(source: Source)
    fun firstLoadStarted()
    fun firstLoadCompleted()
    fun requestProfileStreak()
    fun requestWordsToLearn()
    fun requestDailyWidgetUpdate()
    fun trackWidgetAppOpenedEvent(source: WidgetAppOpenedSource)

    fun actionStart()
    fun actionStop()
}
