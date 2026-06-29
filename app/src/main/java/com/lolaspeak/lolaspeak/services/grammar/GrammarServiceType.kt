package com.lolaspeak.lolaspeak.services.grammar

import androidx.constraintlayout.core.motion.utils.TypedValues
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import io.sentry.SentryEvent
import kotlin.coroutines.Continuation
interface GrammarServiceType {

    fun Companion(): new

    interface GrammarListener {
    fun onError(exception: Exception): Unit
    fun onRecognized(textResult: String, grammarResult: GrammarResult, recognitionDurationSeconds: Float): Unit
    }
}
