package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.graphics.Canvas
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.PathEffect
import android.graphics.Shader
import android.util.AttributeSet
import android.view.View
import androidx.media3.exoplayer.upstream.CmcdData
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import io.sentry.Session
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class DashedCircularProgressView {
    DASH("DASH", 0),
    GAP("GAP", 1)

}
