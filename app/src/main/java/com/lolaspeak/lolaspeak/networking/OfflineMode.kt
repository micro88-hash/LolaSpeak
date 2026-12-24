package com.lolaspeak.lolaspeak.networking

import com.lolaspeak.lolaspeak.BuildConfig

/**
 * Offline mode = the app runs on the local DB only and never talks to the backend server
 * (debug builds with [ApiTraceInterceptor.SIMULATE_OFFLINE] on).
 * Screens use it to hide what needs the server (competition, social links, gifts, AI search, ...).
 */
object OfflineMode {
    val enabled: Boolean
        get() = BuildConfig.DEBUG && ApiTraceInterceptor.SIMULATE_OFFLINE
}
