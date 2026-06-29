package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import android.widget.TextView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ScalingHeaderViewBigBinding
import com.lolaspeak.lolaspeak.databinding.ScalingHeaderViewSmallBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import io.sentry.Session
import java.util.Iterator
import kotlin.NoWhenBranchMatchedException
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.ranges.RangesKt
enum class ScalingHeaderView {
    BIG("BIG", 0, 0),
    SMALL("SMALL", 1, 1)

}
