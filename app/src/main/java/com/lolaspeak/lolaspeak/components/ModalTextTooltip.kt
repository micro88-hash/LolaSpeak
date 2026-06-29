package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.widget.TextView
import androidx.lifecycle.LifecycleOwner
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.skydoves.balloon.ArrowOrientation
import com.skydoves.balloon.ArrowOrientationRules
import com.skydoves.balloon.ArrowPositionRules
import com.skydoves.balloon.Balloon
import com.skydoves.balloon.BalloonAlign
import com.skydoves.balloon.BalloonAnimation
import com.skydoves.balloon.overlay.BalloonOverlayOval
import com.skydoves.balloon.overlay.BalloonOverlayRoundRect
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.coroutines.Continuation
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
enum class ModalTextTooltip {
    OVAL("OVAL", 0),
    ROUND_RECT("ROUND_RECT", 1),
    CLICK("CLICK", 0),
    TOUCH("TOUCH", 1)

}
