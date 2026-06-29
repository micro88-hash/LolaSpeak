package com.lolaspeak.lolaspeak.services.linking

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.services.linking.model.LinkingResponse
import io.sentry.SentryEvent
import io.sentry.protocol.Response
interface LinkingServiceType {

    fun Companion(): new

    interface LinkingListener {
    fun onError(exception: Exception): Unit
    fun onRecognized(response: LinkingResponse): Unit
    }
}
