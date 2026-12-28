package com.lolaspeak.lolaspeak.services.analytics.flashfund

import android.content.Context
import android.os.Build
import android.provider.Settings
import com.google.firebase.auth.FirebaseAuth
import com.lolaspeak.lolaspeak.BuildConfig
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.UUID
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject

class FlashFundAnalytics(context: Context) : CoroutineScope by MainScope() {

    private val deviceId: String = resolveAndroidId(context.applicationContext)
    private val sessionId: String = UUID.randomUUID().toString()

    fun track(event: String, props: JSONObject?) {
        try {
            val payload = JSONObject().apply {
                put("event_name", event.lowercase(Locale.US).replace(' ', '_'))
                put("user_id", currentUserId())
                put("session_id", sessionId)
                put("device_id", deviceId)
                put("client_time", iso8601(Date()))
                put("platform", "android")
                put("app_version", BuildConfig.VERSION_NAME)
                put("os_version", Build.VERSION.RELEASE ?: "")
                put("os", "Android")
                put("app_build_number", "607")
                put("manufacturer", Build.MANUFACTURER ?: "")
                put("model", Build.MODEL ?: "")
                if (props != null) {
                    put("properties", props)
                }
            }
            launch(Dispatchers.IO) {
                sendEvent(payload)
            }
        } catch (_: Exception) {
        }
    }

    private fun sendEvent(payload: JSONObject) {
        /*
        try {
            val body = JSONObject()
                .put("events", JSONArray().put(payload))
                .toString()
            httpClient.newCall(
                Request.Builder()
                    .url("https://flashfundme.com/analytics/events")
                    .addHeader("X-API-Key", BuildConfig.FLASHFUND_API_KEY)
                    .post(body.toRequestBody(JSON_MEDIA_TYPE))
                    .build(),
            ).execute().close()
        } catch (_: Exception) {
        }
        */
    }

    private fun currentUserId(): String {
        return try {
            FirebaseAuth.getInstance().currentUser?.uid ?: deviceId
        } catch (_: Exception) {
            deviceId
        }
    }

    companion object {
        private val JSON_MEDIA_TYPE = "application/json; charset=utf-8".toMediaType()

        private val isoFormatter: SimpleDateFormat by lazy {
            SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
                timeZone = TimeZone.getTimeZone("UTC")
            }
        }

        private val httpClient: OkHttpClient by lazy {
            OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()
        }

        private fun resolveAndroidId(context: Context): String {
            return try {
                Settings.Secure.getString(context.contentResolver, "android_id") ?: ""
            } catch (_: Exception) {
                ""
            }
        }

        private fun iso8601(date: Date): String = isoFormatter.format(date)
    }
}
