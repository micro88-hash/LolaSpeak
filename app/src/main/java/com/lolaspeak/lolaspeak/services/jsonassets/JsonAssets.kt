package com.lolaspeak.lolaspeak.services.jsonassets

import android.content.Context
import android.util.Log
import com.airbnb.lottie.LottieAnimationView
import com.lolaspeak.lolaspeak.database.BackendDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.util.concurrent.ConcurrentHashMap

/**
 * The app's JSON documents (Lottie animations, onboarding data), stored in the DB table asset_json (v14)
 * instead of asset files. All rows (about 0.9 MB) are loaded into memory once, in the background
 * ([preload] from Application.onCreate), so views never read the DB on the main thread.
 */
object JsonAssets {

    private const val TAG = "LolaJsonAssets"
    private val cache = ConcurrentHashMap<String, String>()
    private val mutex = Mutex()
    @Volatile private var loaded = false
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    /** Latest animation requested per view (main thread only), so a late load never overrides a newer one. */
    private val requested = java.util.WeakHashMap<LottieAnimationView, String>()

    /** Loads every JSON document from the DB into memory (once). */
    suspend fun preload(context: Context) {
        if (loaded) return
        mutex.withLock {
            if (loaded) return
            val t0 = System.currentTimeMillis()
            val rows = withContext(Dispatchers.IO) { BackendDatabase.getInstance(context.applicationContext).assetJsonDao().all() }
            rows.forEach { cache[it.name] = it.data }
            loaded = true
            Log.d(TAG, "${rows.size} JSON documents loaded from the DB in ${System.currentTimeMillis() - t0} ms")
        }
    }

    /** The JSON document [name] (e.g. "onboarding_intro.json"), or null when it is not in the DB. */
    suspend fun get(context: Context, name: String): String? {
        cache[name]?.let { return it }
        preload(context)
        return cache[name] ?: run { Log.e(TAG, "$name is not in asset_json"); null }
    }

    /**
     * For callers that need the document right away (e.g. while an activity is created): from memory, normally
     * already loaded at app start; otherwise it waits for the DB read.
     */
    fun getBlocking(context: Context, name: String): String? =
        peek(name) ?: kotlinx.coroutines.runBlocking(Dispatchers.IO) { get(context, name) }

    /** Already loaded document, without waiting (null when [preload] has not finished yet). */
    fun peek(name: String): String? = cache[name]

    /**
     * Lottie: shows animation [name] from the DB. Immediate when the documents are loaded, otherwise as soon as
     * they are (Lottie queues playAnimation / progress calls made before the composition is set).
     */
    fun setAnimation(view: LottieAnimationView, name: String) {
        requested[view] = name
        peek(name)?.let {
            view.setAnimationFromJson(it, name)
            return
        }
        scope.launch {
            val json = get(view.context, name) ?: return@launch
            view.post { if (requested[view] == name) view.setAnimationFromJson(json, name) }
        }
    }
}

/** Lottie animation from the DB (asset_json) instead of an asset file. */
fun LottieAnimationView.setDbAnimation(name: String) = JsonAssets.setAnimation(this, name)
