package com.lolaspeak.lolaspeak.extensions

import android.util.Log
import com.danikula.videocache.HttpProxyCacheServer
import java.net.URL
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun HttpProxyCacheServer.cacheUrlAsync(url: String) {
    withContext(Dispatchers.IO) {
        try {
            Log.d("cacheUrlAsync - Started!", url)
            URL(getProxyUrl(url)).openStream().use { input ->
                val buffer = ByteArray(1024)
                while (input.read(buffer) != -1) {
                    // drain stream to populate cache
                }
            }
            Log.d("cacheUrlAsync - Done!", url)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
