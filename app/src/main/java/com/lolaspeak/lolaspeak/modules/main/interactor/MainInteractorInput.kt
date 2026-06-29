package com.lolaspeak.lolaspeak.modules.main.interactor

import android.net.Uri
import com.google.firebase.auth.EmailAuthProvider
import com.lolaspeak.lolaspeak.modules.main.model.TabItemState
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.WidgetAppOpenedSource
interface MainInteractorInput {

    fun checkOnboardingOnNewIntent(): Unit
    fun firstLoadCompleted(): Unit
    fun firstLoadStarted(): Unit
    fun hideLoader(): Unit
    fun initialize(): Unit
    fun paywallBadgeTimeExpired(): Unit
    fun requestAuthorizeByEmailLink(emailLink: Uri): Unit
    fun requestContinueWithoutUpdate(): Unit
    fun requestDailyWidgetUpdate(): Unit
    fun requestNavigationState(state: TabItemState): Unit
    fun requestPaywall(source: Source): Unit
    fun requestPaywallUpdate(): Unit
    fun requestProfileStreak(): Unit
    fun requestUpdate(): Unit
    fun requestWordsToLearn(): Unit
    fun stopLoaderAnimation(): Unit
    fun successScreenVideoFinished(): Unit
    fun trackApplicationOpenedFromNotificationEvent(notificationText: String): Unit
    fun trackWidgetAppOpenedEvent(source: WidgetAppOpenedSource): Unit
}
