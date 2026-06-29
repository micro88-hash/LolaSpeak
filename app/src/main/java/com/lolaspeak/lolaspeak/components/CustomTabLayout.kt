package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import io.sentry.Session
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function2
data class CustomTabLayout(
    val tabContainer: LinearLayout,
    val tabViews: List<View>,
    val tabs: List<TabItem>,
    val alphaNormal: Float,
    val alphaSelected: Float,
    val iconNormal: Int,
    val iconSelected: Int,
    val tag: Any,
    val title: String
)
