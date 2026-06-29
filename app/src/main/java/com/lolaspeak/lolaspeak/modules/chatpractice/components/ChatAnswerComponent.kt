package com.lolaspeak.lolaspeak.modules.chatpractice.components

import android.animation.Animator
import android.content.Context
import android.content.res.TypedArray
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import androidx.constraintlayout.widget.ConstraintLayout
import com.airbnb.lottie.LottieAnimationView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.ArcProgress
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView
import com.lolaspeak.lolaspeak.databinding.ChatAnswerComponentBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent
import com.sun.jna.Callback
import io.sentry.Session
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function0
enum class ChatAnswerComponent {
    IDLE("IDLE", 0),
    RECORDING("RECORDING", 1),
    PREPARING_RESULTS("PREPARING_RESULTS", 2),
    RECORDED("RECORDED", 3),
    SENT("SENT", 4),
    WAITING("WAITING", 5)

}
