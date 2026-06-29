package com.lolaspeak.lolaspeak.extensions

import com.danikula.videocache.HttpProxyCacheServer
import kotlin.Unit
import kotlin.coroutines.Continuation
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.Dispatchers
fun cacheUrlAsync(httpProxyCacheServer: HttpProxyCacheServer, str: String, continuation: Continuation<Unit?>) {
    val withContext: Any = withContext(Dispatchers.getIO(), HttpProxyCacheServerExtKt$cacheUrlAsync$2(str, httpProxyCacheServer, null), continuation)
    val withContext: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit
}
