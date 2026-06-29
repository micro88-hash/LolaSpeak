package com.lolaspeak.lolaspeak.services.analytics.flashfund

import android.content.Context
import android.os.Build
import android.provider.Settings
import androidx.core.app.NotificationCompat
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.lolaspeak.lolaspeak.BuildConfig
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry
import io.sentry.protocol.App
import io.sentry.protocol.Device
import io.sentry.protocol.OperatingSystem
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function0
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import okhttp3.MediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import org.json.JSONArray
import org.json.JSONObject
class FlashFundAnalytics : CoroutineScope {
    private var xi: ,
    private val deviceId: String
    private val sessionId: String
    private val Companion: Companion
    private val JSON_MEDIA_TYPE: MediaType
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        SimpleDateFormat isoFormatter_delegate$lambda$0
        isoFormatter_delegate$lambda$0 = FlashFundAnalytics.isoFormatter_delegate$lambda$0()
        return isoFormatter_delegate$lambda$0
    }
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        OkHttpClient httpClient_delegate$lambda$0
        httpClient_delegate$lambda$0 = FlashFundAnalytics.httpClient_delegate$lambda$0()
        return httpClient_delegate$lambda$0
    }
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun FlashFundAnalytics(context: Context): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        val companion: Companion = Companion
        val applicationContext: Context = context.getApplicationContext()
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)")
        deviceId = companion.resolveAndroidId(applicationContext)
        val uuid: String = UUID.randomUUID().toString()
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)")
        sessionId = uuid
    }
    fun track(event: String, props: JSONObject): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        val US: Locale = Locale.US
        Intrinsics.checkNotNullExpressionValue(US, "US")
        val lowerCase: String = event.toLowerCase(US)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        jSONObject.put("event_name", replace$default(lowerCase, ' ', '_', false, 4, (Object) null))
        jSONObject.put("user_id", currentUserId())
        jSONObject.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, sessionId)
        jSONObject.put("device_id", deviceId)
        jSONObject.put("client_time", Companion.iso8601(Date()))
        jSONObject.put("platform", "android")
        jSONObject.put(App.JsonKeys.APP_VERSION, BuildConfig.VERSION_NAME)
        val str: String = Build.VERSION.RELEASE
        val str2: String = ""
        if (str == null) {
        str = ""
        jSONObject.put("os_version", str)
        jSONObject.put(OperatingSystem.TYPE, "Android")
        jSONObject.put("app_build_number", "607")
        val str3: String = Build.MANUFACTURER
        if (str3 == null) {
        str3 = ""
        jSONObject.put(Device.JsonKeys.MANUFACTURER, str3)
        val str4: String = Build.MODEL
        if (str4 != null) {
        str2 = str4
        jSONObject.put("model", str2)
        if (props != null) {
        jSONObject.put(DiagnosticsEntry.PROPERTIES_KEY, props)
        launch(this, Dispatchers.getIO(), null, FlashFundAnalytics$track$1(this, jSONObject, null), 2, null)
        } catch (Exception unused) {
    }
    fun sendEvent(payload: JSONObject): Unit {
        try {
        val jSONObject: JSONObject = JSONObject()
        jSONObject.put("events", JSONArray().put(payload))
        val jSONObject2: String = jSONObject.toString()
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)")
        Companion.getHttpClient().newCall(Request.Builder().url("https://flashfundme.com/analytics/events").addHeader("X-API-Key", BuildConfig.FLASHFUND_API_KEY).post(RequestBody.INSTANCE.create(jSONObject2, JSON_MEDIA_TYPE)).build()).execute().close()
        } catch (Exception unused) {
    }
    fun currentUserId(): String {
        val str: String = null
        try {
        val currentUser: FirebaseUser = FirebaseAuth.getInstance().getCurrentUser()
        if (currentUser != null) {
        str = currentUser.getUid()
        } catch (Exception unused) {
        val str: return == null ? deviceId : str
    }
    fun resolveAndroidId(context: Context): String {
        try {
        val string: String = Settings.Secure.getString(context.getContentResolver(), "android_id")
        val string: return == null ? "" : string
        } catch (Exception unused) {
        return ""
    }
    fun getIsoFormatter(): SimpleDateFormat {
        return (SimpleDateFormat) FlashFundAnalytics.isoFormatter$delegate.getValue()
    }
    fun iso8601(date: Date): String {
        val format: String = getIsoFormatter().format(date)
        Intrinsics.checkNotNullExpressionValue(format, "format(...)")
        return format
    }
    fun getHttpClient(): OkHttpClient {
        return (OkHttpClient) FlashFundAnalytics.httpClient$delegate.getValue()
    }
    private var simpleDateFormat: SimpleDateFormat
    private var simpleDateFormat: return
}
