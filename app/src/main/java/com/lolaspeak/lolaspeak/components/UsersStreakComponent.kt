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
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.StreakChallengeDayItemBinding
import com.lolaspeak.lolaspeak.databinding.UsersStreakActivityDayBinding
import com.lolaspeak.lolaspeak.databinding.UsersStreakComponentBinding
import com.lolaspeak.lolaspeak.extensions.DateExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import com.lolaspeak.lolaspeak.modules.profile.model.UserStreakState
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import io.sentry.Session
import java.text.DateFormatSymbols
import java.text.SimpleDateFormat
import java.util.ArrayList
import java.util.Date
import java.util.Iterator
import java.util.List
import java.util.Locale
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function0
enum class UsersStreakComponent {
    PROFILE("PROFILE", 0),
    ACHIEVEMENT("ACHIEVEMENT", 1)

}
