package com.lolaspeak.lolaspeak.networking

import android.util.Log
import com.lolaspeak.lolaspeak.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response
import java.io.IOException

/**
 * Debug helper for the offline (local DB) work.
 *
 * Logs every request that still goes to the backend server under the tag "LolaApi", so the
 * remaining API calls are easy to find:  adb logcat -s LolaApi
 *
 * In offline mode ([OfflineMode], BuildConfig.OFFLINE_MODE) every request fails immediately, exactly as if the
 * device had no network, in debug and release builds. In debug builds [SIMULATE_OFFLINE] = false talks to the
 * real server again.
 */
class ApiTraceInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val call = "${request.method} ${request.url.encodedPath}" +
            (request.url.encodedQuery?.let { "?$it" } ?: "")
        // offline mode (release too): nothing goes to the backend server
        if (OfflineMode.enabled) {
            if (BuildConfig.DEBUG) Log.w(TAG, "✖ BLOCKED (offline): $call")
            throw IOException("Offline mode: $call")
        }
        if (!BuildConfig.DEBUG) return chain.proceed(request)
        val start = System.currentTimeMillis()
        return try {
            chain.proceed(request).also {
                Log.d(TAG, "→ $call  ${it.code}  ${System.currentTimeMillis() - start} ms")
            }
        } catch (e: IOException) {
            Log.w(TAG, "✖ FAILED: $call  ${e.javaClass.simpleName}: ${e.message}")
            throw e
        }
    }

    companion object {
        const val TAG = "LolaApi"

        /** Offline test switch (debug builds only). Keep false for normal (online) use. */
        @JvmField
        var SIMULATE_OFFLINE = true
    }
}
