package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.appcompat.widget.AppCompatTextView
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function2
import kotlin.text.StringsKt
data class WordClickableTextView(
    val index: Int,
    val word: String
)
