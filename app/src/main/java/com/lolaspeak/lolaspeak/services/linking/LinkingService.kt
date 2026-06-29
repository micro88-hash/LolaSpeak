package com.lolaspeak.lolaspeak.services.linking

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.services.linking.LinkingServiceType
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class LinkingService : LinkingServiceType, CoroutineScope {
    private var xi: ,
    private var listener: LinkingListener
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun setListener(listener: LinkingListener): Unit {
        listener = listener
    }
    fun recognize(filepath: String): Unit {
        String replace$default = replace$default(filepath, ".wav", "-prepared.wav", false, 4, (Object) null)
        launch(this, Dispatchers.getIO(), null, LinkingService$recognize$1(" -i " + filepath + " -ar 16000 -b:a 16k -ac 1 -y " + replace$default, this, replace$default, null), 2, null)
    }
    override suspend fun startLinkingRecognition(r17: String): Any {
        /*
        Method dump skipped, instructions count: 383
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.linking.LinkingService.startLinkingRecognition(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
