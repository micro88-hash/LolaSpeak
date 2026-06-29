package com.lolaspeak.lolaspeak.components

import android.R
import android.app.Activity
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import android.widget.ImageView
import android.widget.PopupWindow
import androidx.media3.common.C
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.databinding.InnerNotificationBannerBinding
import com.lolaspeak.lolaspeak.listeners.OnSwipeTouchListener
import java.lang.ref.WeakReference
import kotlin.NoWhenBranchMatchedException
import kotlin.Pair
import kotlin.TuplesKt
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
enum class InnerNotificationBanner {
    INSTANCE(null),
    GIFT("GIFT", 0),
    POINTER("POINTER", 1),
    ERROR("ERROR", 2),
    INFORMATION("INFORMATION", 3),
    SUCCESS("SUCCESS", 4),
    WARNING("WARNING", 5),
    CUSTOM("CUSTOM", 6)

}
