package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.media3.exoplayer.ExoPlayer
import com.google.android.material.tabs.TabLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchReviewsAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.math.MathKt
class FirstLaunchPersonalizationViewHolder {
    private var xi: ,
    private val binding: FirstLaunchPersonalizationViewBinding
    private var callback30Percent: Function0<Unit>
    private var callback60Percent: Function0<Unit>
    private var callback73Percent: Function0<Unit>
    private var callback86Percent: Function0<Unit>
    private val parentAdapter: FirstLaunchPageAdapter
    private val player: ExoPlayer
    private val textColorBlue: Int
    private val textColorGreen: Int
    private val textColorRed: Int
    private val textColorWhite: Int
    private var topics: List<Topic>
    fun FirstLaunchPersonalizationViewHolder(r3: FirstLaunchPersonalizationViewBinding, r4: FirstLaunchPageAdapter): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
        val r0: String = "parentAdapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r3.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        r2.binding = r3
        r2.parentAdapter = r4
        val r4: View = r2.itemView
        val r4: Context = r4.getContext()
        val r0: Int = com.lolaspeak.lolaspeak.R.color.text_label01
        val r4: Int = r4.getColor(r0)
        r2.textColorWhite = r4
        val r4: View = r2.itemView
        val r4: Context = r4.getContext()
        val r0: Int = com.lolaspeak.lolaspeak.R.color.bittersweet
        val r4: Int = r4.getColor(r0)
        r2.textColorRed = r4
        val r4: View = r2.itemView
        val r4: Context = r4.getContext()
        val r0: Int = com.lolaspeak.lolaspeak.R.color.inchworm
        val r4: Int = r4.getColor(r0)
        r2.textColorGreen = r4
        val r4: View = r2.itemView
        val r4: Context = r4.getContext()
        val r0: Int = com.lolaspeak.lolaspeak.R.color.maya_blue
        val r4: Int = r4.getColor(r0)
        r2.textColorBlue = r4
        val r4: FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda3 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda3
        r4.<init>()
        r2.callback30Percent = r4
        val r4: FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda4 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda4
        r4.<init>()
        r2.callback60Percent = r4
        val r4: FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda5 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda5
        r4.<init>()
        r2.callback73Percent = r4
        val r4: FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda6 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$$ExternalSyntheticLambda6
        r4.<init>()
        r2.callback86Percent = r4
        val r4: LottieAnimationView = r3.progressAnimation
        val r0: String = "progressbar_slow.json"
        r4.setAnimation(r0)
        val r4: LoopingViewPager = r3.reviewsPager
        val r0: View = r2.itemView
        val r0: Context = r0.getContext()
        val r1: String = "getContext(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        r1 = 1107820544(0x42080000, float:34.0)
        val r0: Int = com.lolaspeak.lolaspeak.helpers.UIHelper.dip2px(r0, r1)
        r4.setPageMargin(r0)
        val r4: ExoPlayer$Builder = androidx.media3.exoplayer.ExoPlayer$Builder
        val r0: View = r2.itemView
        val r0: Context = r0.getContext()
        r4.<init>(r0)
        val r4: ExoPlayer = r4.build()
        val r0: String = "build(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        r2.player = r4
        val r0: SurfaceView = r3.videoSurfaceView
        r4.setVideoSurfaceView(r0)
        r0 = 0
        r4.setRepeatMode(r0)
        r4.setPlayWhenReady(r0)
        r0 = 0
        r4.setVolume(r0)
        val r0: FirstLaunchPersonalizationViewHolder$1$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder$1$1
        r0.<init>(r3, r2)
        val r0: Player$Listener = (androidx.media3.common.Player.Listener) r0
        r4.addListener(r0)
        val r2: Uri$Builder = android.net.Uri$Builder
        r2.<init>()
        val r3: String = "android.resource"
        val r2: Uri$Builder = r2.scheme(r3)
        val r3: Int = com.lolaspeak.lolaspeak.R.raw.first_launch_personalizing_video
        val r3: String = java.lang.String.valueOf(r3)
        val r2: Uri$Builder = r2.path(r3)
        val r2: Uri = r2.build()
        val r2: MediaItem = androidx.media3.common.MediaItem.fromUri(r2)
        val r3: String = "fromUri(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
        r4.setMediaItem(r2)
        r4.prepare()
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding, com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter):void")
    }
    fun animatePhaseText(textRes: Int, color: Int): Unit {
        val firstLaunchPersonalizationViewBinding: FirstLaunchPersonalizationViewBinding = binding
        firstLaunchPersonalizationViewBinding.phaseTextView.setAlpha(0.0f)
        firstLaunchPersonalizationViewBinding.phaseTextView.setScaleX(0.8f)
        firstLaunchPersonalizationViewBinding.phaseTextView.setScaleY(0.8f)
        firstLaunchPersonalizationViewBinding.phaseTextView.setText(textRes)
        firstLaunchPersonalizationViewBinding.phaseTextView.setTextColor(color)
        firstLaunchPersonalizationViewBinding.phaseTextView.animate().setDuration(300L).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).withLayer().start()
    }
    fun animateTopic(topic: Topic): Unit {
        if (topic != null) {
        val firstLaunchPersonalizationViewBinding: FirstLaunchPersonalizationViewBinding = binding
        firstLaunchPersonalizationViewBinding.topicContainer.animate().alpha(0.0f).setDuration(200L).withLayer().withEndAction(Runnable() {                 override // java.lang.Runnable
        void run() {
        FirstLaunchPersonalizationViewHolder.animateTopic$lambda$0$0$0(FirstLaunchPersonalizationViewBinding.this, topic)
        }).start()
    }
    fun updateCurrentPlayerProgress(): Unit {
        if (!player.isPlaying() || player.getDuration() <= 0) {
        return
        val roundToInt: Int = MathKt.roundToInt((player.getCurrentPosition() / player.getDuration()) * 100)
        binding.progressTextView.setText(String.valueOf(roundToInt))
        if (roundToInt >= 85) {
        val function0: Function0<Unit> = callback86Percent
        if (function0 != null) {
        function0.invoke()
        callback86Percent = null
        } else if (roundToInt >= 72) {
        val function02: Function0<Unit> = callback73Percent
        if (function02 != null) {
        function02.invoke()
        callback73Percent = null
        } else if (roundToInt >= 59) {
        val function03: Function0<Unit> = callback60Percent
        if (function03 != null) {
        function03.invoke()
        callback60Percent = null
        } else if (roundToInt >= 29) {
        val function04: Function0<Unit> = callback30Percent
        if (function04 != null) {
        function04.invoke()
        callback30Percent = null
        itemView.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        FirstLaunchPersonalizationViewHolder.updateCurrentPlayerProgress()
        }, POLL_INTERVAL_MS)
    }
}
