package com.lolaspeak.lolaspeak.notifications

import android.content.Context
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.lolaspeak.lolaspeak.compat.MixpanelDbKeys
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CompletableJob
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorKt
class LolaSpeakMessagingService : FirebaseMessagingService {
    private var xi: ,
    private val job: CompletableJob
    fun LolaSpeakMessagingService(): public {
        CompletableJob SupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)
        job = SupervisorJob$default
        coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorJob$default))
    }
    fun onMessageReceived(remoteMessage: RemoteMessage): Unit {
        val lolaSpeakMessagingHelper: LolaSpeakMessagingHelper = LolaSpeakMessagingHelper()
        val applicationContext: Context = getApplicationContext()
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)")
        lolaSpeakMessagingHelper.processRemoteMessage(applicationContext, remoteMessage)
    }
    fun onDestroy(): Unit {
        CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null)
        super.onDestroy()
    }
    fun onNewToken(token: String): Unit {
        launch(coroutineScope, null, null, LolaSpeakMessagingService$onNewToken$1(token, null), 3, null)
    }
}
