package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.graphics.ColorFilter
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.messaging.Constants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PracticeModeChooserComponentBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import io.sentry.Session
import kotlin.collections.ArraysKt
import kotlin.collections.IndexedValue
data class ModeChooserComponent(
    val binding: PracticeModeChooserComponentBinding,
    val container: LinearLayout,
    val image: ImageView,
    val label: TextView,
    val toggle: RadioButton
)
