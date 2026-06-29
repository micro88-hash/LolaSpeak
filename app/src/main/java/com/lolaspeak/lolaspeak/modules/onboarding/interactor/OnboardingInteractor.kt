package com.lolaspeak.lolaspeak.modules.onboarding.interactor

import android.net.Uri
import android.util.Log
import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.FFmpegSession
import com.arthenica.ffmpegkit.FFmpegSessionCompleteCallback
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.onboarding.model.Onboarding
import com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingEpisodeItem
import com.lolaspeak.lolaspeak.modules.onboarding.model.OnboardingSegmentItem
import com.lolaspeak.lolaspeak.modules.onboarding.presenter.OnboardingPresenterInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.recognizer.RecognizerInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import io.sentry.Sentry
import io.sentry.SentryBaseEvent
import java.util.ArrayList
import java.util.Collection
import java.util.HashMap
import java.util.List
import java.util.ListIterator
import java.util.Set
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.Regex
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class OnboardingInteractor : OnboardingInteractorInput, CoroutineScope {
    private var k: ,
    private val PREPARE_REVIEW_WIZARD_ID: String
    private val START_PRACTICE_WIZARD_ID: String
    private val TIME_TO_SEEK: Int
    fun congratulate(): Unit {
        recognizer.stop()
        presenter.congratulate()
    }
    fun applySegmentModifiers(): Unit {
        /*
        Method dump skipped, instructions count: 307
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractor.applySegmentModifiers():void")
    }
    fun checkPressToSpeakTooltip(): Unit {
        if (localStorage.getOnboardingMicTooltipShown(user.getId())) {
        return
        localStorage.setOnboardingMicTooltipShown(user.getId(), true)
        presenter.presentPressToSpeakTooltip(true)
    }
}
