package com.lolaspeak.lolaspeak.services.analytics.internal

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
import java.util.List
import kotlin.Unit
import kotlin.coroutines.Continuation
interface InternalAnalyticsInput {

    suspend fun changeUserId(str: String): Any
    suspend fun eventCancelSubscriptionView(i: Int): Any
    suspend fun eventChatFinished(f: Float): Any
    suspend fun eventEpisodeFinished(f: Float): Any
    suspend fun eventFirstLaunch(): Any
    suspend fun eventJourneysItemFinished(str: String): Any
    suspend fun eventLanguage(str: String): Any
    suspend fun eventNotificationEnabled(z: Boolean): Any
    suspend fun eventOnboardingFinished(): Any
    suspend fun eventOnboardingFlowFinished(j: Long, i: Int, i2: Int, i3: Int, str: String, list: List<Integer>, list2: List<Integer>): Any
    suspend fun eventPhraseFinished(f: Float): Any
    suspend fun eventSubscriptionSuccessful(j: Long, i: Int, str: String): Any
    suspend fun eventTipFinished(): Any
    suspend fun eventUsersLevel(englishLevel: EnglishLevel): Any
    suspend fun eventWatchVideoFinished(): Any
    suspend fun experimentAndroidPaywallMar16(z: Boolean): Any
    suspend fun getTokenForUserIdChanging(): Any
    suspend fun setInstanceId(str: String): Any
}
