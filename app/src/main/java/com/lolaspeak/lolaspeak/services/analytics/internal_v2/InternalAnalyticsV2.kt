package com.lolaspeak.lolaspeak.services.analytics.internal_v2

import android.content.Context
import android.content.res.Resources
import android.os.Build
import com.google.gson.GsonBuilder
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.helpers.DeviceInfoUtils
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordResult
import com.lolaspeak.lolaspeak.networking.TokenAuthenticator
import com.lolaspeak.lolaspeak.networking.TokenInterceptor
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyWord
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ApplicationInfo
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.ChatStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.DeviceInfo
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeStartMode
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EpisodeStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.EventKind
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FaqTopicOpenProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FirstLaunchEventProblemProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FirstLaunchProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.FreeSpeakingChatStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.JourneySettingsDisabledKindProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.JourneySettingsSaveDisabledKindsProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.LanguageChangeProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.LevelChangeProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.NewOldTestVariant
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.OnboardingFinishedProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallLocaleProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PaywallOpenProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PracticeRateSource
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.PronunciationStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.RequestBody
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.SignInProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.StudyBuddyNewWordsTestProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.TipsOpenProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.UserInfo
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WatchVideoStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordAlgoTestProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsAddToCollectionProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsAddToPracticeProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsCloseProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsCreateCollectionProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsFinishProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartProperties
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.model.WordsStartSource
import java.lang.ref.WeakReference
import java.util.Calendar
import java.util.Locale
import java.util.UUID
import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

class InternalAnalyticsV2(
    private val context: WeakReference<Context>,
) : InternalAnalyticsV2Input {

    override suspend fun episodeStart(
        episodeId: Int,
        nonPauseMode: Boolean,
        practiceSessionId: String,
        fromJourney: Boolean,
    ) {
        sendEvent(
            EventKind.EPISODE_START,
            EpisodeStartProperties(
                fromJourney = fromJourney,
                id = episodeId,
                mode = if (nonPauseMode) EpisodeStartMode.ACTION else EpisodeStartMode.PRACTICE,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun episodeClose(practiceSessionId: String, completionRate: Float) {
        sendEvent(
            EventKind.EPISODE_CLOSE,
            EpisodeCloseProperties(
                completionRate = completionRate,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun episodeFinish(practiceSessionId: String, quality: Float) {
        sendEvent(
            EventKind.EPISODE_FINISH,
            EpisodeFinishProperties(
                practiceSessionId = practiceSessionId,
                quality = quality,
            ),
        )
    }

    override suspend fun chatStart(id: Int, practiceSessionId: String, level: String, fromJourney: Boolean) {
        sendEvent(
            EventKind.CHAT_START,
            ChatStartProperties(
                fromJourney = fromJourney,
                id = id,
                level = level,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun chatClose(practiceSessionId: String, completionRate: Float) {
        sendEvent(
            EventKind.CHAT_CLOSE,
            ChatCloseProperties(
                completionRate = completionRate,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun chatFinish(practiceSessionId: String, quality: Float) {
        sendEvent(
            EventKind.CHAT_FINISH,
            ChatFinishProperties(
                practiceSessionId = practiceSessionId,
                quality = quality,
            ),
        )
    }

    override suspend fun freeSpeakingChatStart(id: Int, practiceSessionId: String, fromJourney: Boolean) {
        sendEvent(
            EventKind.FREE_SPEAKING_CHAT_START,
            FreeSpeakingChatStartProperties(
                fromJourney = fromJourney,
                id = id,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun freeSpeakingChatClose(practiceSessionId: String, completionRate: Float) {
        sendEvent(
            EventKind.FREE_SPEAKING_CHAT_CLOSE,
            FreeSpeakingChatCloseProperties(
                completionRate = completionRate,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun freeSpeakingChatFinish(practiceSessionId: String, quality: Float) {
        sendEvent(
            EventKind.FREE_SPEAKING_CHAT_FINISH,
            FreeSpeakingChatFinishProperties(
                practiceSessionId = practiceSessionId,
                quality = quality,
            ),
        )
    }

    override suspend fun tipsOpen(
        ids: List<Int>,
        episodeId: Int?,
        practiceSessionId: String,
        fromJourney: Boolean,
    ) {
        sendEvent(
            EventKind.TIPS_OPEN,
            TipsOpenProperties(
                episodeId = episodeId,
                fromJourney = fromJourney,
                ids = ids,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun tipsClose(practiceSessionId: String, completionRate: Float) {
        sendEvent(
            EventKind.TIPS_CLOSE,
            TipsCloseProperties(
                completionRate = completionRate,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun tipsFinish(practiceSessionId: String) {
        sendEvent(EventKind.TIPS_FINISH, TipsFinishProperties(practiceSessionId))
    }

    override suspend fun watchVideoStart(id: Int, practiceSessionId: String, fromJourney: Boolean) {
        sendEvent(
            EventKind.WATCH_VIDEO_START,
            WatchVideoStartProperties(
                fromJourney = fromJourney,
                id = id,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun watchVideoClose(practiceSessionId: String, completionRate: Float) {
        sendEvent(
            EventKind.WATCH_VIDEO_CLOSE,
            WatchVideoCloseProperties(
                completionRate = completionRate,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun watchVideoFinish(practiceSessionId: String) {
        sendEvent(EventKind.WATCH_VIDEO_FINISH, WatchVideoFinishProperties(practiceSessionId))
    }

    override suspend fun pronunciationStart(
        phrasePackId: Int?,
        episodeId: Int?,
        practiceSessionId: String,
        fromJourney: Boolean,
    ) {
        sendEvent(
            EventKind.PRONUNCIATION_START,
            PronunciationStartProperties(
                episodeId = episodeId,
                fromJourney = fromJourney,
                phrasePackId = phrasePackId,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun pronunciationClose(
        practiceSessionId: String,
        completionRate: Float,
        quality: Float,
    ) {
        sendEvent(
            EventKind.PRONUNCIATION_CLOSE,
            PronunciationCloseProperties(
                completionRate = completionRate,
                practiceSessionId = practiceSessionId,
                quality = quality,
            ),
        )
    }

    override suspend fun pronunciationFinish(practiceSessionId: String, quality: Float) {
        sendEvent(EventKind.PRONUNCIATION_FINISH, PronunciationFinishProperties(practiceSessionId, quality))
    }

    override suspend fun wordsAddToPractice(ids: List<Int>) {
        sendEvent(EventKind.WORDS_ADD_TO_PRACTICE, WordsAddToPracticeProperties(ids))
    }

    override suspend fun wordsStart(source: WordsStartSource, practiceSessionId: String, topicId: Int) {
        sendEvent(
            EventKind.WORDS_START,
            WordsStartProperties(
                practiceSessionId = practiceSessionId,
                source = source,
                topicId = topicId,
            ),
        )
    }

    override suspend fun wordsClose(practiceSessionId: String, completionRate: Float) {
        sendEvent(
            EventKind.WORDS_CLOSE,
            WordsCloseProperties(
                completionRate = completionRate,
                practiceSessionId = practiceSessionId,
            ),
        )
    }

    override suspend fun wordsFinish(practiceSessionId: String, quality: Float, wordsLearnedIds: List<Int>) {
        sendEvent(EventKind.WORDS_FINISH, WordsFinishProperties(practiceSessionId, quality, wordsLearnedIds))
    }

    override suspend fun firstLaunch(instanceId: String) {
        sendEvent(EventKind.FIRST_LAUNCH, FirstLaunchProperties(instanceId))
    }

    override suspend fun firstLaunchEventProblem(
        error: Boolean,
        errorMessage: String,
        eventVersion: Int,
        totalCores: Int,
        screenDiagInch: Float,
    ) {
        sendEvent(
            EventKind.ANDROID_FIRST_LAUNCH_EVENT_PROBLEM,
            FirstLaunchEventProblemProperties(
                error = error,
                errorMessage = errorMessage,
                eventVersion = eventVersion,
                totalCores = totalCores,
                screenDiagInch = screenDiagInch,
            ),
        )
    }

    override suspend fun onboardingFinished(
        totalTimeSeconds: Float,
        engagementRate: Float,
        age: String?,
        how: Int?,
        userLevel: String,
        preferredPracticeTimeMinutes: Int,
        notificationEnabled: Boolean,
        language: String
    ) {
        sendEvent(
            EventKind.ONBOARDING_FINISHED,
            OnboardingFinishedProperties(
                totalTimeSeconds,
                engagementRate,
                age,
                how,
                userLevel,
                preferredPracticeTimeMinutes,
                notificationEnabled,
                language
            )
        )
    }

    override suspend fun signIn(email: String) {
        sendEvent(EventKind.SIGN_IN, SignInProperties(email))
    }

    override suspend fun signInTry(email: String) {
        sendEvent(EventKind.SIGN_IN_TRY, SignInProperties(email))
    }

    override suspend fun languageChange(language: String) {
        sendEvent(EventKind.LANGUAGE_CHANGE, LanguageChangeProperties(language))
    }

    override suspend fun levelChange(userLevel: String) {
        sendEvent(EventKind.LEVEL_CHANGE, LevelChangeProperties(userLevel))
    }

    override suspend fun faqListOpen() {
        sendEvent(EventKind.FAQ_LIST_OPEN, emptyMap<String, Any>())
    }

    override suspend fun faqTopicOpen(topicId: Int) {
        sendEvent(EventKind.FAQ_TOPIC_OPEN, FaqTopicOpenProperties(topicId))
    }

    override suspend fun pressInvite() {
        sendEvent(EventKind.PRESS_INVITE, emptyMap<String, Any>())
    }

    override suspend fun practiceRate(
        source: PracticeRateSource,
        rate: Int?,
        journeyItemId: Int,
        journeyPracticeType: String,
    ) {
        sendEvent(
            EventKind.PRACTICE_RATE,
            PracticeRateProperties(
                journeyItemId = journeyItemId,
                journeyPracticeType = journeyPracticeType,
                rate = rate ?: 0,
                source = source,
            ),
        )
    }

    override suspend fun paywallOpen(paywallSessionId: String, paywallType: String) {
        sendEvent(EventKind.PAYWALL_OPEN, PaywallOpenProperties(paywallSessionId, paywallType))
    }

    override suspend fun paywallClose(paywallSessionId: String, paywallTotalTimeSeconds: Float) {
        sendEvent(EventKind.PAYWALL_CLOSE, PaywallCloseProperties(paywallSessionId, paywallTotalTimeSeconds))
    }

    override suspend fun paywallLocale(locale: String) {
        sendEvent(EventKind.PAYWALL_LOCALE, PaywallLocaleProperties(locale))
    }

    override suspend fun wordAlgoTest(model: NewOldTestVariant, skipRate: Float) {
        sendEvent(EventKind.ANDROID_WORD_ALGO_TEST_JAN_13_2025, WordAlgoTestProperties(model.toString(), skipRate))
    }

    override suspend fun journeySettingsDisabledKind(kind: String) {
        sendEvent(EventKind.JOURNEY_SETTINGS_DISABLED_KIND, JourneySettingsDisabledKindProperties(kind))
    }

    override suspend fun journeySettingsSaveDisabledKinds(kinds: List<String>) {
        sendEvent(EventKind.JOURNEY_SETTINGS_SAVE_DISABLED_KINDS, JourneySettingsSaveDisabledKindsProperties(kinds))
    }

    override suspend fun wordsCreateCollection(collectionId: Int) {
        sendEvent(EventKind.WORDS_CREATE_COLLECTION, WordsCreateCollectionProperties(collectionId))
    }

    override suspend fun wordsAddToCollection(wordId: Int, collectionId: Int) {
        sendEvent(
            EventKind.WORDS_ADD_TO_COLLECTION,
            WordsAddToCollectionProperties(
                collectionId = collectionId,
                wordId = wordId,
            ),
        )
    }

    override suspend fun studyBuddyNewWordsTest(
        advancedFiltering: Boolean,
        words: List<StudyBuddyWord>,
        results: List<StudyBuddyWordResult>,
    ) {
        sendEvent(
            EventKind.STUDY_BUDDY_NEW_WORDS_TEST,
            StudyBuddyNewWordsTestProperties(
                advancedFiltering = advancedFiltering,
                results = results,
                words = words,
            ),
        )
    }

    private suspend fun sendEvent(event: EventKind, properties: Any) {
        //sendEvent(context, event.name.lowercase(Locale.ROOT), properties)
    }

    companion object {
        private const val isDebugMode = true

        private val appSessionId: String = UUID.randomUUID().toString()

        private val applicationInfo = ApplicationInfo(
            appVersion = BuildConfig.VERSION_NAME,
            appBuildNumber = "607",
        )

        private val userInfo: UserInfo = run {
            val locale = try {
                Resources.getSystem().configuration.locales[0]
                    .toLanguageTag()
                    .replace("-", "_")
            } catch (_: Exception) {
                ""
            }
            UserInfo(
                locale = locale,
                timezoneOffsetSeconds = Calendar.getInstance().timeZone.rawOffset / 1000,
            )
        }

        private val httpClient: OkHttpClient by lazy {
            OkHttpClient.Builder()
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(2, TimeUnit.MINUTES)
                .writeTimeout(2, TimeUnit.MINUTES)
                .addInterceptor(TokenInterceptor())
                .authenticator(TokenAuthenticator())
                .build()
        }

        private val retrofit: Retrofit by lazy {
            Retrofit.Builder()
                .baseUrl("https://quickgrowthcapital.com:88")
                .client(httpClient)
                .addConverterFactory(
                    GsonConverterFactory.create(
                        GsonBuilder().serializeNulls().create(),
                    ),
                )
                .build()
        }

        private val service: Service by lazy {
            retrofit.create(Service::class.java)
        }

        private suspend fun sendEvent(
            context: WeakReference<Context>,
            event: String,
            properties: Any,
        ) {
            if (isDebugMode) return

            try {
                var deviceInfo = DeviceInfo(
                    network = "",
                    manufacturer = Build.MANUFACTURER,
                    model = Build.MODEL,
                    osVersion = Build.VERSION.RELEASE,
                )

                context.get()?.let { appContext ->
                    val deviceInfoUtils = DeviceInfoUtils(appContext)
                    val screenSize = deviceInfoUtils.getScreenSizeInInches()
                    deviceInfo = deviceInfo.copy(
                        network = deviceInfoUtils.getNetworkType(),
                        screenWidthInch = screenSize.x,
                        screenHeightInch = screenSize.y,
                        coreFrequencies = deviceInfoUtils.getCpuCoresInfo(),
                    )
                }

                val body = RequestBody(
                    event = event,
                    properties = properties,
                    applicationInfo = applicationInfo,
                    deviceInfo = deviceInfo,
                    userInfo = userInfo,
                    sessionId = appSessionId,
                )

                service.sendEvent(body)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        private interface Service {
            @POST("/api/events")
            suspend fun sendEvent(@Body body: RequestBody)
        }
    }
}
