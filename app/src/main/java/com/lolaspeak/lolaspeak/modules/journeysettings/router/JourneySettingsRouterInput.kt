package com.lolaspeak.lolaspeak.modules.journeysettings.router

import android.net.Uri
interface JourneySettingsRouterInput {

    fun close(): Unit
    fun openActivationCodeShare(imageUri: Uri, textToShare: String): Unit
    fun openFutureContentHint(): Unit
}
