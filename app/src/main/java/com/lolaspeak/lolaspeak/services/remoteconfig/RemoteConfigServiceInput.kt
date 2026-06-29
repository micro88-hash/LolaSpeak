package com.lolaspeak.lolaspeak.services.remoteconfig

import com.google.firebase.remoteconfig.RemoteConfigComponent
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.OnboardingSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationModelSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings
import java.util.List
import kotlin.Unit
import kotlin.coroutines.Continuation
interface RemoteConfigServiceInput {

    val paywallCongratulationUrl: String
    fun androidRecognitionTestEnabled(): Boolean
    fun featureFamilyPlanIsEnabled(): Boolean
    suspend fun fetch(): Any
    fun isMixpanelEnabled(): Boolean
    fun showLongSubscribeButtonText(): Boolean
    fun studyBuddyCollaborativeFiltering(): Boolean
}
