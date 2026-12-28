package com.lolaspeak.lolaspeak.services.remoteconfig

import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.OnboardingSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationModelSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings

/**
 * Offline app: there is no remote configuration. Every key is "not set", so each getter returns its built-in default
 * (the values the former Firebase Remote Config implementation returned when it had no remote value).
 */
class RemoteConfigService : RemoteConfigServiceInput {

    override val paywallCongratulationUrl: String = ""

    override suspend fun fetch() = Unit

    override fun getUpdateStatus(): UpdateStatus = UpdateStatus("", "")

    override fun getRecentMaxCount(): Long = 0L

    override fun getAbTest19(): Boolean = false

    // not all zeros: that made the phrase timeout overflow to 1 s and set the scoring sensitivity to 0
    override fun getPronunciationSettings(): PronunciationSettings = PronunciationSettings()

    override fun getOnboardingSettings(): OnboardingSettings = OnboardingSettings(
        onboardingEpisodeID = "",
        permissionsWizardID = "",
        prepareReviewWizardID = "",
        reviewEpisodeID = "",
        startPracticeWizardID = "",
        timeToSeek = 0,
    )

    override fun getPronunciationModelSettings(): PronunciationModelSettings = PronunciationModelSettings()

    override fun getVideoPracticeWizardSpeedSettings(): VideoPracticeWizardSpeedSettings =
        VideoPracticeWizardSpeedSettings(
            countOfPossibleShows = 0,
            phrasesCountToShowWizardAfter = 0,
            wordsCountInPhraseToCountIt = 0,
        )

    override fun getAndroidPronunciationServers(): List<String> = emptyList()

    override fun getGuidedSpeakingConfig(): GuidedSpeakingConfig = GuidedSpeakingConfig(0.5f)

    override fun getStudyBuddyConfig(): StudyBuddyConfig = StudyBuddyConfig(
        similaritySensitivity = 0.7f,
        startTimeWord = 10000L,
        startTimePhrase = 10000L,
        endTimeWord = 1500L,
        endTimePhrase = 2500L,
        phonemesPerSecond = 7,
        additionalTime = 2000,
    )

    override fun getFreeSpeakingConfig(): FreeSpeakingConfig = FreeSpeakingConfig(15000)

    override fun showLongSubscribeButtonText(): Boolean = false

    override fun studyBuddyCollaborativeFiltering(): Boolean = false

    override fun getReviewAccounts(): List<ReviewAccount> = emptyList()

    override fun featureFamilyPlanIsEnabled(): Boolean = false

    override fun getInactiveEvents(): List<String> = emptyList()

    override fun androidRecognitionTestEnabled(): Boolean = false

    override fun isMixpanelEnabled(): Boolean = false
}
