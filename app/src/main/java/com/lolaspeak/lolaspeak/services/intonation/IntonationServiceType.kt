package com.lolaspeak.lolaspeak.services.intonation

import androidx.constraintlayout.core.motion.utils.TypedValues
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import io.sentry.SentryEvent
interface IntonationServiceType {

    fun Companion(): new

    interface IntonationListener {
    fun onError(exception: Exception): Unit
    fun onRecognized(resultFilePath: String): Unit
    }
}
