package com.lolaspeak.lolaspeak.services.pronunciation

import androidx.constraintlayout.core.motion.utils.TypedValues
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class PronunciationService : PronunciationServiceType, CoroutineScope {
    private var xi: ,
    private var listener: PronunciationListener
    private var waitingForRecognitionResult: Boolean
    override suspend fun startServerSideRecognition(r17: String, r18: String): Any {
        /*
        Method dump skipped, instructions count: 444
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.pronunciation.PronunciationService.startServerSideRecognition(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun cancel(): Unit {
        waitingForRecognitionResult = false
    }
    fun setListener(listener: PronunciationListener): Unit {
        listener = listener
    }
    fun setIsBeginnerModel(value: Boolean): Unit {
        isBeginnerModel = value
    }
}
