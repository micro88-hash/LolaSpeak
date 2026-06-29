package com.lolaspeak.lolaspeak.extensions

import android.content.BroadcastReceiver
import kotlin.Unit
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorKt
fun BroadcastReceiver.goAsync(context: CoroutineContext, block: Function2<CoroutineScope, Continuation<Unit>, Any>) {
    launch(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)), context, null, BroadcastReceiverExtKt$goAsync$1(block, broadcastReceiver.goAsync(), null), 2, null)
}
