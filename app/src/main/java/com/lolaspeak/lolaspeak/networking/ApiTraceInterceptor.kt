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
 * When [SIMULATE_OFFLINE] is true (debug builds only) every request fails immediately, exactly
 * as if the device had no network. Set it to false to talk to the real server again.
 */
class ApiTraceInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val call = "${request.method} ${request.url.encodedPath}" +
            (request.url.encodedQuery?.let { "?$it" } ?: "")
        if (!BuildConfig.DEBUG) return chain.proceed(request)

        if (SIMULATE_OFFLINE) {
            Log.w(TAG, "✖ BLOCKED (offline): $call")
            throw IOException("Offline mode (simulated): $call")
        }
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
        var SIMULATE_OFFLINE = false
    }
}
