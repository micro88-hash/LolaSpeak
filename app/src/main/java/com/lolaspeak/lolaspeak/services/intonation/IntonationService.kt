package com.lolaspeak.lolaspeak.services.intonation

import androidx.constraintlayout.core.motion.utils.TypedValues
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.services.intonation.IntonationServiceType
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class IntonationService : IntonationServiceType, CoroutineScope {
    private var xi: ,
    private var listener: IntonationListener
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun setListener(listener: IntonationListener): Unit {
        listener = listener
    }
    fun recognize(filepath: String, target: String): Unit {
        String replace$default = replace$default(filepath, ".wav", "-prepared.wav", false, 4, (Object) null)
        launch(this, Dispatchers.getIO(), null, IntonationService$recognize$1(" -i " + filepath + " -ar 16000 -b:a 16k -ac 1 -y " + replace$default, this, replace$default, target, null), 2, null)
    }
    override suspend fun startIntonationRecognition(r18: String, r19: String): Any {
        /*
        Method dump skipped, instructions count: 642
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.intonation.IntonationService.startIntonationRecognition(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
}
