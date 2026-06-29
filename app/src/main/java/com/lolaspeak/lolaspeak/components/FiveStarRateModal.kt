package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.widget.SwitchCompat
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FiveStarRateModalBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import java.io.Serializable
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.TuplesKt
import kotlin.collections.IntIterator
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.ranges.RangesKt
enum class FiveStarRateModal {
    INSTANCE(null),
    FULL_EXTENDED_UI("FULL_EXTENDED_UI", 0),
    SETTINGS_BUTTON_ONLY("SETTINGS_BUTTON_ONLY", 1),
    HIDDEN("HIDDEN", 2)

}
