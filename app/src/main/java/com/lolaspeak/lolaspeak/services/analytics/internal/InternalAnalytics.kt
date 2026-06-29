package com.lolaspeak.lolaspeak.services.analytics.internal

import android.content.Context
import android.content.res.Resources
import android.os.Build
import androidx.core.app.NotificationCompat
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.FirebaseUserMetadata
import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.networking.TokenAuthenticator
import com.lolaspeak.lolaspeak.networking.TokenInterceptor
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.services.analytics.internal.InternalAnalytics
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry
import io.sentry.ProfilingTraceData
import io.sentry.protocol.Device
import java.lang.ref.WeakReference
import java.util.List
import java.util.concurrent.TimeUnit
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.Unit
import kotlin.coroutines.Continuation
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function0
import kotlin.text.StringsKt
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
data class InternalAnalytics(
    val context: WeakReference<Context>,
    val event: String,
    val properties: Any,
    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    val deviceModel: String,
    val locale: String,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("timezone_offset_millis")
    val timezoneOffsetMillis: Int,
    @SerializedName(ProfilingTraceData.JsonKeys.DEVICE_MODEL)
    val deviceModel: String,
    val locale: String,
    @SerializedName("os_version")
    val osVersion: String,
    @SerializedName("screen_diag_inch")
    val screenDiagInch: Float,
    @SerializedName("timezone_offset_millis")
    val timezoneOffsetMillis: Int,
    @SerializedName("total_cores")
    val totalCores: Int,
    val error: Boolean,
    val errorMessage: String,
    val eventVersion: Integer,
    val screenDiagInch: Float,
    val totalCores: Integer,
    @SerializedName("notification_enabled")
    val notificationEnabled: Boolean,
    @SerializedName("users_level")
    val usersLevel: String,
    @SerializedName("items_type")
    val itemsType: String,
    val kind: String,
    val quality: Float,
    val kind: String,
    val quality: Float,
    val kind: String,
    val quality: Float,
    val kind: String,
    val quality: Float,
    val kind: String,
    val quality: Float,
    val token: String,
    val token: String,
    val language: String,
    @SerializedName("instance_id")
    val instanceId: String,
    @SerializedName("case_key")
    val caseKey: String,
    @SerializedName("event_name")
    val eventName: String,
    val how: List<Integer>,
    val name: String,
    @SerializedName("onboarding_flow_time")
    val onboardingFlowTime: Long,
    @SerializedName("struggles_count")
    val strugglesCount: Int,
    @SerializedName("struggles_videos_count")
    val strugglesVideosCount: Int,
    @SerializedName("topics_count")
    val topicsCount: Int,
    val why: List<Integer>,
    @SerializedName("paywall_activities_count")
    val paywallActivitiesCount: Int,
    @SerializedName("paywall_source")
    val paywallSource: String,
    @SerializedName("paywall_time")
    val paywallTime: Long,
    val step: Int
)
