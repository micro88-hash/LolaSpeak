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

    /**
     * An image address that would be fetched from the network while the app is offline. Local images are
     * `file:///android_asset/media/...` paths (served from the OBB, see tools/media/build_local_media.py); an http(s)
     * address is an image that has no local file yet, and it must not be requested. Every image load goes through
     * this check (DownloadImageTask, or a direct Glide call that tests it first).
     */
    fun isRemoteImage(url: String?): Boolean = isRemoteUrl(url)

    /** Any media address (image, audio, video) that would be fetched from the network while the app is offline. */
    fun isRemoteUrl(url: String?): Boolean =
        enabled && url != null && (url.startsWith("http://", ignoreCase = true) || url.startsWith("https://", ignoreCase = true))
}
