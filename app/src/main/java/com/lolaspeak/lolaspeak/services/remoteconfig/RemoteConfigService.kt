package com.lolaspeak.lolaspeak.services.remoteconfig

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.FreeSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.GuidedSpeakingConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.OnboardingSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationModelSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.PronunciationSettings
import com.lolaspeak.lolaspeak.services.remoteconfig.model.ReviewAccount
import com.lolaspeak.lolaspeak.services.remoteconfig.model.StudyBuddyConfig
import com.lolaspeak.lolaspeak.services.remoteconfig.model.UpdateStatus
import com.lolaspeak.lolaspeak.services.remoteconfig.model.VideoPracticeWizardSpeedSettings
import kotlinx.coroutines.tasks.await
import org.json.JSONArray
import org.json.JSONObject

class RemoteConfigService : RemoteConfigServiceInput {

    private val remoteConfig: FirebaseRemoteConfig = FirebaseRemoteConfig.getInstance().apply {
        val settings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(0)
            .build()
        setConfigSettingsAsync(settings)
    }

    override val paywallCongratulationUrl: String
        get() = remoteConfig.getString(PAYWALL_CONGRATULATION)

    override suspend fun fetch() {
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) return  // defaults only, no request
        try {
            remoteConfig.fetchAndActivate().await()
        } catch (_: Exception) {
        }
    }

    override fun getUpdateStatus(): UpdateStatus {
        val minimalVersion = remoteConfig.getString(MINIMAL_VERSION)
        val newestVersion = remoteConfig.getString(NEWEST_VERSION)
        return UpdateStatus(minimalVersion, newestVersion)
    }

    override fun getRecentMaxCount(): Long =
        remoteConfig.getLong(RECENT_MAX_COUNT)

    override fun getAbTest19(): Boolean =
        remoteConfig.getBoolean(AB_TEST_ANDROID_19)

    override fun getPronunciationSettings(): PronunciationSettings {
        val json = remoteConfig.getString(PRONUNCIATION_SETTINGS)
        if (json.isNotEmpty()) {
            try {
                val obj = JSONObject(json)
                return PronunciationSettings(
                    endOfSpeechTimeout = obj.getLong("endOfSpeechTimeout"),
                    phonemesPerSecond = obj.getInt("phonemesPerSecond"),
                    sensitivity = obj.getInt("sensitivity"),
                    beginnerSensitivity = obj.getInt("beginnerSensitivity"),
                )
            } catch (_: Exception) {
            }
        }
        // no remote value (always the case offline): the model's own defaults. All zeros made the phrase timeout
        // overflow to 1 s (recordings cut after a second) and set the scoring sensitivity to 0.
        return PronunciationSettings()
    }

    override fun getOnboardingSettings(): OnboardingSettings {
        val json = remoteConfig.getString(ONBOARDING_SETTINGS)
        if (json.isNotEmpty()) {
            try {
                val obj = JSONObject(json)
                return OnboardingSettings(
                    onboardingEpisodeID = obj.getString("onboardingEpisodeID"),
                    reviewEpisodeID = obj.getString("reviewEpisodeID"),
                    permissionsWizardID = obj.getString("permissionsWizardID"),
                    prepareReviewWizardID = obj.getString("prepareReviewWizardID"),
                    startPracticeWizardID = obj.getString("startPracticeWizardID"),
                    timeToSeek = obj.getInt("timeToSeek"),
                )
            } catch (_: Exception) {
            }
        }
        return OnboardingSettings(
            onboardingEpisodeID = "",
            permissionsWizardID = "",
            prepareReviewWizardID = "",
            reviewEpisodeID = "",
            startPracticeWizardID = "",
            timeToSeek = 0,
        )
    }

    override fun getPronunciationModelSettings(): PronunciationModelSettings {
        val json = remoteConfig.getString(PRONUNCIATION_MODEL_SETTINGS)
        if (json.isNotEmpty()) {
            try {
                val obj = JSONObject(json)
                return PronunciationModelSettings(
                    version = obj.getInt("version"),
                    key = obj.getString("key"),
                    downloadUrl = obj.getString("downloadUrl"),
                )
            } catch (_: Exception) {
            }
        }
        return PronunciationModelSettings()
    }

    override fun getVideoPracticeWizardSpeedSettings(): VideoPracticeWizardSpeedSettings {
        val json = remoteConfig.getString(VIDEO_PRACTICE_WIZARD_SPEED_SETTINGS)
        if (json.isNotEmpty()) {
            try {
                val obj = JSONObject(json)
                return VideoPracticeWizardSpeedSettings(
                    wordsCountInPhraseToCountIt = obj.getInt("wordsCountInPhraseToCountIt"),
                    phrasesCountToShowWizardAfter = obj.getInt("phrasesCountToShowWizardAfter"),
                    countOfPossibleShows = obj.getInt("countOfPossibleShows"),
                )
            } catch (_: Exception) {
            }
        }
        return VideoPracticeWizardSpeedSettings(
            countOfPossibleShows = 0,
            phrasesCountToShowWizardAfter = 0,
            wordsCountInPhraseToCountIt = 0,
        )
    }

    override fun getAndroidPronunciationServers(): List<String> {
        val json = remoteConfig.getString(ANDROID_PRONUNCIATION_SERVERS)
        if (json.isNotEmpty()) {
            try {
                val array = JSONArray(json)
                return buildList(array.length()) {
                    for (i in 0 until array.length()) {
                        add(array.getString(i))
                    }
                }
            } catch (_: Exception) {
            }
        }
        return emptyList()
    }

    override fun getGuidedSpeakingConfig(): GuidedSpeakingConfig {
        val json = remoteConfig.getString(GUIDED_SPEAKING_CONFIG)
        if (json.isNotEmpty()) {
            try {
                val similarity = JSONObject(json).getDouble("similarity_sensitivity").toFloat()
                return GuidedSpeakingConfig(similarity)
            } catch (_: Exception) {
            }
        }
        return GuidedSpeakingConfig(0.5f)
    }

    override fun getStudyBuddyConfig(): StudyBuddyConfig {
        val json = remoteConfig.getString(STUDY_BUDDY_CONFIG)
        if (json.isNotEmpty()) {
            try {
                val obj = JSONObject(json)
                val ms = 1000.0
                return StudyBuddyConfig(
                    similaritySensitivity = obj.getDouble("similarity_sensitivity").toFloat(),
                    startTimeWord = (obj.getDouble("start_time_word") * ms).toLong(),
                    startTimePhrase = (obj.getDouble("start_time_phrase") * ms).toLong(),
                    endTimeWord = (obj.getDouble("end_time_word") * ms).toLong(),
                    endTimePhrase = (obj.getDouble("end_time_phrase") * ms).toLong(),
                    phonemesPerSecond = obj.getInt("phonemes_per_second"),
                    additionalTime = (obj.getDouble("additional_time") * ms).toLong(),
                )
            } catch (_: Exception) {
            }
        }
        return StudyBuddyConfig(
            similaritySensitivity = 0.7f,
            startTimeWord = 10000L,
            startTimePhrase = 10000L,
            endTimeWord = 1500L,
            endTimePhrase = 2500L,
            phonemesPerSecond = 7,
            additionalTime = 2000,
        )
    }

    override fun getFreeSpeakingConfig(): FreeSpeakingConfig {
        val json = remoteConfig.getString(FREE_SPEAKING_CONFIG)
        if (json.isNotEmpty()) {
            try {
                return FreeSpeakingConfig(JSONObject(json).getInt("max_recording_duration_ms"))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        return FreeSpeakingConfig(15000)
    }

    override fun showLongSubscribeButtonText(): Boolean =
        remoteConfig.getBoolean(ANDROID_SHOW_LONG_SUBSCRIBE_BUTTON_TEXT)

    override fun studyBuddyCollaborativeFiltering(): Boolean =
        remoteConfig.getBoolean(STUDY_BUDDY_COLLABORATIVE_FILTERING)

    override fun getReviewAccounts(): List<ReviewAccount> {
        val json = remoteConfig.getString(REVIEW_ACCOUNTS)
        if (json.isNotEmpty()) {
            try {
                val array = JSONArray(json)
                return buildList(array.length()) {
                    for (i in 0 until array.length()) {
                        val obj = array.getJSONObject(i)
                        add(
                            ReviewAccount(
                                id = obj.getString("id"),
                                email = obj.getString("email"),
                                token = obj.getString("token"),
                            ),
                        )
                    }
                }
            } catch (_: Exception) {
            }
        }
        return emptyList()
    }

    override fun featureFamilyPlanIsEnabled(): Boolean =
        remoteConfig.getBoolean(FEATURE_FAMILY_PLAN_IS_ENABLED)

    override fun getInactiveEvents(): List<String> {
        val json = remoteConfig.getString(INACTIVE_EVENTS)
        if (json.isNotEmpty()) {
            try {
                val array = JSONArray(json)
                return buildList(array.length()) {
                    for (i in 0 until array.length()) {
                        add(array.getString(i))
                    }
                }
            } catch (_: Exception) {
            }
        }
        return emptyList()
    }

    override fun androidRecognitionTestEnabled(): Boolean =
        remoteConfig.getBoolean(ANDROID_RECOGNITION_TEST_ENABLED)

    override fun isMixpanelEnabled(): Boolean =
        remoteConfig.getBoolean(IS_MIXPANEL_ENABLED)

    companion object {
        private const val MINIMAL_VERSION = "minimal_version"
        private const val NEWEST_VERSION = "newest_version"
        private const val PAYWALL_CONGRATULATION = "paywall_congratulation"
        private const val RECENT_MAX_COUNT = "recent_max_count"
        private const val AB_TEST_ANDROID_19 = "ab_test_android_19"
        private const val PRONUNCIATION_SETTINGS = "pronunciation_settings"
        private const val ONBOARDING_SETTINGS = "onboarding_settings"
        private const val PRONUNCIATION_MODEL_SETTINGS = "pronunciation_model_settings"
        private const val VIDEO_PRACTICE_WIZARD_SPEED_SETTINGS = "video_practice_wizard_speed_settings"
        private const val ANDROID_PRONUNCIATION_SERVERS = "android_pronunciation_servers"
        private const val GUIDED_SPEAKING_CONFIG = "guided_speaking_config"
        private const val STUDY_BUDDY_CONFIG = "study_buddy_config"
        private const val FREE_SPEAKING_CONFIG = "free_speaking_config"
        private const val ANDROID_SHOW_LONG_SUBSCRIBE_BUTTON_TEXT = "android_show_long_subscribe_button_text"
        private const val STUDY_BUDDY_COLLABORATIVE_FILTERING = "study_buddy_collaborative_filtering"
        private const val REVIEW_ACCOUNTS = "review_accounts"
        private const val FEATURE_FAMILY_PLAN_IS_ENABLED = "feature_family_plan_is_enabled"
        private const val INACTIVE_EVENTS = "inactive_events"
        private const val ANDROID_RECOGNITION_TEST_ENABLED = "android_recognition_test_enabled"
        private const val IS_MIXPANEL_ENABLED = "is_mixpanel_enabled"
    }
}
