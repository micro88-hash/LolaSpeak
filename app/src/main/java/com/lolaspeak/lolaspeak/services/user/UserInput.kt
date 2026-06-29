package com.lolaspeak.lolaspeak.services.user

import android.net.Uri
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.login.LoginLogger
import com.google.firebase.auth.EmailAuthProvider
import com.sun.jna.Callback
import kotlin.coroutines.Continuation
data class UserInput(
    val error: Exception,
    val success: Boolean
)
