package com.lolaspeak.lolaspeak.services.analytics.internal

import android.content.Context
import android.content.res.Resources
import android.os.Build
import com.google.firebase.auth.FirebaseAuth
import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.helpers.DeviceInfoUtils
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.networking.TokenAuthenticator
import com.lolaspeak.lolaspeak.networking.TokenInterceptor
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import java.lang.ref.WeakReference
import java.util.Calendar
import java.util.concurrent.TimeUnit
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

class InternalAnalytics(
    private val context: WeakReference<Context>,
) : InternalAnalyticsInput {

    override suspend fun eventFirstLaunch(): FirstLaunchEventResult? {
        if (isDebugMode) return null

        return try {
            val appContext = context.get()
                ?: return FirstLaunchEventResult(error = true, errorMessage = "Context is null")

            val deviceInfoUtils = DeviceInfoUtils(appContext)
            val calendar = Calendar.getInstance()
            val userCreationDateMillis = userCreationDateMillis
            val nowMillis = System.currentTimeMillis()
            val screenDiagInch = deviceInfoUtils.getScreenDiagonalInInches()
            val totalCores = deviceInfoUtils.getCpuCoresInfo().size
            val timezoneOffsetMillis = calendar.timeZone.getOffset(nowMillis)

            val isRecentAccount = userCreationDateMillis != null &&
                (nowMillis - userCreationDateMillis) <= MAX_TIME_FROM_CREATION_DATE_MILLIS

            if (isRecentAccount) {
                service.sendEvent(
                    RequestBody(
                        event = EventKind.APPLICATION_FIRST_LAUNCH_V3.name,
                        properties = FirstLaunchV3Properties(
                            locale = locale,
                            osVersion = osVersion,
                            deviceModel = deviceModel,
                            timezoneOffsetMillis = timezoneOffsetMillis,
                            totalCores = totalCores,
                            screenDiagInch = screenDiagInch,
                        ),
                    ),
                )
                FirstLaunchEventResult(
                    error = false,
                    eventVersion = 3,
                    totalCores = totalCores,
                    screenDiagInch = screenDiagInch,
                )
            } else {
                service.sendEvent(
                    RequestBody(
                        event = EventKind.APPLICATION_FIRST_LAUNCH_V2.name,
                        properties = FirstLaunchV2Properties(
                            locale = locale,
                            osVersion = osVersion,
                            deviceModel = deviceModel,
                            timezoneOffsetMillis = timezoneOffsetMillis,
                        ),
                    ),
                )
                FirstLaunchEventResult(
                    error = false,
                    eventVersion = 2,
                )
            }
        } catch (e: Exception) {
            FirstLaunchEventResult(
                error = true,
                errorMessage = e.message,
            )
        }
    }

    override suspend fun setInstanceId(instanceId: String?) {
        if (isDebugMode) return

        try {
            if (instanceId.isNullOrEmpty()) return
            service.instanceId(InstanceIdRequest(instanceId))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun eventNotificationEnabled(enabled: Boolean) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.NOTIFICATION_ENABLED.name,
                    properties = NotificationEnabledProperties(enabled),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventLanguage(language: String) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.LANGUAGE.name,
                    properties = LanguageRequest(language),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventUsersLevel(level: EnglishLevel) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.USER_LEVEL.name,
                    properties = UsersLevelProperties(level.name),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventOnboardingFinished() {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.ONBOARDING_FINISHED.name,
                    properties = emptyMap<String, Nothing>(),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventJourneysItemFinished(kind: String) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.JOURNEYS_ITEM_FINISHED.name,
                    properties = JourneysItemFinishedProperties(kind),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventTipFinished() {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.PRACTICE_FINISHED.name,
                    properties = TipFinishedProperties(),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventEpisodeFinished(quality: Float) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.PRACTICE_FINISHED.name,
                    properties = EpisodeFinishedProperties(quality = quality),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventWatchVideoFinished() {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.PRACTICE_FINISHED.name,
                    properties = WatchVideoFinishedProperties(),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventPhraseFinished(quality: Float) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.PRACTICE_FINISHED.name,
                    properties = PhraseFinishedProperties(quality = quality),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventChatFinished(quality: Float) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.PRACTICE_FINISHED.name,
                    properties = ChatFinishedProperties(quality = quality),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun getTokenForUserIdChanging(): String? {
        if (isDebugMode) return null

        return try {
            service.requestTokenForUserIdChanging().token
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun changeUserId(token: String) {
        if (isDebugMode) return

        try {
            service.changeUserId(IdChangingRequest(token))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun experimentAndroidPaywallMar16(isNew: Boolean) {
        if (isDebugMode) return

//        try {
//            val caseKey = if (isNew) "new_flow" else "old_flow"
//            val eventName = "android_paywall_mar_16"
//            val attributeKey = "ab_test_android_19"
//            Purchases.sharedInstance.setAttributes(mapOf(attributeKey to caseKey))
//            service.pushExperiment(ExperimentRequest(eventName, caseKey))
//        } catch (e: Exception) {
//            e.printStackTrace()
//        }
    }

    override suspend fun eventOnboardingFlowFinished(
        onboardingFlowTime: Long,
        topicsCount: Int,
        strugglesCount: Int,
        strugglesVideosCount: Int,
        name: String,
        how: List<Int>,
        why: List<Int>,
    ) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.ONBOARDING_FLOW_FINISHED.name,
                    properties = OnboardingFlowFinishedProperties(
                        onboardingFlowTime = onboardingFlowTime,
                        topicsCount = topicsCount,
                        strugglesCount = strugglesCount,
                        strugglesVideosCount = strugglesVideosCount,
                        name = name,
                        how = how,
                        why = why,
                    ),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventSubscriptionSuccessful(
        paywallTime: Long,
        paywallActivitiesCount: Int,
        paywallSource: String,
    ) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.SUBSCRIPTION_SUCCESSFUL.name,
                    properties = SubscriptionSuccessfulProperties(
                        paywallTime = paywallTime,
                        paywallActivitiesCount = paywallActivitiesCount,
                        paywallSource = paywallSource,
                    ),
                ),
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun eventCancelSubscriptionView(step: Int) {
        if (isDebugMode) return

        try {
            service.sendEvent(
                RequestBody(
                    event = EventKind.CANCEL_SUBSCRIPTION_VIEW.name,
                    properties = CancelSubscriptionViewProperties(step),
                ),
            )
        } catch (_: Exception) {
        }
    }

    data class FirstLaunchEventResult(
        val error: Boolean,
        val errorMessage: String? = null,
        val eventVersion: Int? = null,
        val totalCores: Int? = null,
        val screenDiagInch: Float? = null,
    )

    private enum class EventKind {
        APPLICATION_FIRST_LAUNCH_V2,
        APPLICATION_FIRST_LAUNCH_V3,
        LANGUAGE,
        NOTIFICATION_ENABLED,
        USER_LEVEL,
        ONBOARDING_FINISHED,
        JOURNEYS_ITEM_FINISHED,
        PRACTICE_FINISHED,
        ONBOARDING_FLOW_FINISHED,
        SUBSCRIPTION_SUCCESSFUL,
        CANCEL_SUBSCRIPTION_VIEW,
    }

    private interface Service {
        @POST("/api/v1/analytics")
        suspend fun sendEvent(@Body body: RequestBody)

        @GET("/api/v1/change_id")
        suspend fun requestTokenForUserIdChanging(): IdChangingResponse

        @POST("/api/v1/change_id")
        suspend fun changeUserId(@Body body: IdChangingRequest): OkResponse

        @POST("/api/v1/instance_id")
        suspend fun instanceId(@Body body: InstanceIdRequest): OkResponse

        @POST("/api/v1/experiments")
        suspend fun pushExperiment(@Body body: ExperimentRequest): OkResponse
    }

    private data class RequestBody(
        val event: String,
        val properties: Any,
    )

    private data class FirstLaunchV2Properties(
        val locale: String,
        @SerializedName("os_version")
        val osVersion: String,
        @SerializedName("device_model")
        val deviceModel: String,
        @SerializedName("timezone_offset_millis")
        val timezoneOffsetMillis: Int,
    )

    private data class FirstLaunchV3Properties(
        val locale: String,
        @SerializedName("os_version")
        val osVersion: String,
        @SerializedName("device_model")
        val deviceModel: String,
        @SerializedName("timezone_offset_millis")
        val timezoneOffsetMillis: Int,
        @SerializedName("total_cores")
        val totalCores: Int,
        @SerializedName("screen_diag_inch")
        val screenDiagInch: Float,
    )

    private data class NotificationEnabledProperties(
        @SerializedName("notification_enabled")
        val notificationEnabled: Boolean,
    )

    private data class UsersLevelProperties(
        @SerializedName("users_level")
        val usersLevel: String,
    )

    private data class JourneysItemFinishedProperties(
        @SerializedName("items_type")
        val itemsType: String,
    )

    private data class EpisodeFinishedProperties(
        val kind: String = "EPISODE",
        val quality: Float,
    )

    private data class PhraseFinishedProperties(
        val kind: String = "PHRASE",
        val quality: Float,
    )

    private data class ChatFinishedProperties(
        val kind: String = "CHAT",
        val quality: Float,
    )

    private data class TipFinishedProperties(
        val kind: String = "TIP",
        val quality: Float? = null,
    )

    private data class WatchVideoFinishedProperties(
        val kind: String = "WATCH_VIDEO",
        val quality: Float? = null,
    )

    private data class IdChangingResponse(
        val token: String,
    )

    private data class IdChangingRequest(
        val token: String,
    )

    private data class LanguageRequest(
        val language: String,
    )

    private data class InstanceIdRequest(
        @SerializedName("instance_id")
        val instanceId: String,
    )

    private data class ExperimentRequest(
        @SerializedName("event_name")
        val eventName: String,
        @SerializedName("case_key")
        val caseKey: String,
    )

    private data class OnboardingFlowFinishedProperties(
        @SerializedName("onboarding_flow_time")
        val onboardingFlowTime: Long,
        @SerializedName("topics_count")
        val topicsCount: Int,
        @SerializedName("struggles_count")
        val strugglesCount: Int,
        @SerializedName("struggles_videos_count")
        val strugglesVideosCount: Int,
        val name: String,
        val how: List<Int>,
        val why: List<Int>,
    )

    private data class SubscriptionSuccessfulProperties(
        @SerializedName("paywall_time")
        val paywallTime: Long,
        @SerializedName("paywall_activities_count")
        val paywallActivitiesCount: Int,
        @SerializedName("paywall_source")
        val paywallSource: String,
    )

    private data class CancelSubscriptionViewProperties(
        val step: Int,
    )

    companion object {
        private const val MAX_TIME_FROM_CREATION_DATE_MILLIS = 86_400_000L
        private const val isDebugMode = true

        private val osVersion: String = Build.VERSION.RELEASE
        private val deviceModel: String = "${Build.MANUFACTURER} ${Build.MODEL}"
        private val locale: String = run {
            try {
                Resources.getSystem().configuration.locales[0]
                    .toLanguageTag()
                    .replace("-", "_")
            } catch (_: Exception) {
                ""
            }
        }

        private val userCreationDateMillis: Long?
            get() = FirebaseAuth.getInstance().currentUser?.metadata?.creationTimestamp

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
                .baseUrl("https://quickgrowthcapital.com:82")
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
    }
}
