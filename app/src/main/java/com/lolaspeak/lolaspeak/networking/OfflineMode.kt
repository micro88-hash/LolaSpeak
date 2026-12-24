package com.lolaspeak.lolaspeak.networking

import com.lolaspeak.lolaspeak.BuildConfig

/**
 * Offline mode = the app runs on the local DB only and never talks to the backend server.
 * On in every build type when BuildConfig.OFFLINE_MODE is true (app/build.gradle); in debug builds
 * [ApiTraceInterceptor.SIMULATE_OFFLINE] can still switch it off at run time for API work.
 * Screens use it to hide what needs the server (competition, social links, gifts, AI search, ...).
 */
object OfflineMode {
    val enabled: Boolean
        get() = BuildConfig.OFFLINE_MODE && (!BuildConfig.DEBUG || ApiTraceInterceptor.SIMULATE_OFFLINE)
}
