package com.lolaspeak.lolaspeak.modules.chatpractice.components

import android.content.Context
import android.content.res.Resources
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.TextureView
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.cardview.widget.CardView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.upstream.CmcdData
import com.facebook.share.internal.ShareConstants
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.RoundMediaPlayerBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.Session
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.enums.EnumEntries
import kotlin.enums.EnumEntriesKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
enum class RoundMediaPlayer {
    AUDIO("AUDIO", 0),
    VIDEO(ShareConstants.VIDEO_URL, 1)

}
