package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.widget.ImageButton
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.databinding.NativeSpeakerPlayerBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.networking.SimpleFileDownloader
import io.sentry.Session
import java.io.File
import java.io.FileOutputStream
import java.util.Timer
import java.util.TimerTask
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function1
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorKt
import rm.com.audiowave.AudioWaveView
enum class NativeSpeakerPlayer {
    PLAYING_NORMALLY("PLAYING_NORMALLY", 0),
    PLAYING_SLOWLY("PLAYING_SLOWLY", 1),
    PAUSED_IN_NORMAL_MODE("PAUSED_IN_NORMAL_MODE", 2),
    PAUSED_IN_SLOW_MODE("PAUSED_IN_SLOW_MODE", 3),
    STOPPED("STOPPED", 4)

}
