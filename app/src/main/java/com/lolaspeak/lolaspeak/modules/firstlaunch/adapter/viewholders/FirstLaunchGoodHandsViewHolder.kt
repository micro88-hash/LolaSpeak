package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import android.net.Uri
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import kotlin.collections.CollectionsKt
class FirstLaunchGoodHandsViewHolder {
    private var xi: ,
    private val loopListener: FirstLaunchGoodHandsViewHolder$loopListener$1
    private var player: ExoPlayer
    fun FirstLaunchGoodHandsViewHolder(r4: FirstLaunchGoodHandsViewBinding): public {
        /*
        r3 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r4.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r3.<init>(r0)
        r3.binding = r4
        val r0: FirstLaunchGoodHandsViewHolder$loopListener$1 = com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder$loopListener$1
        r0.<init>()
        r3.loopListener = r0
        val r3: View = r3.itemView
        val r3: Context = r3.getContext()
        if (r3 == 0) goto L62
        val r0: Size = com.lolaspeak.lolaspeak.extensions.ContextExtKt.getFullScreenSize(r3)
        val r0: Int = r0.getWidth()
        val r0: Float = (float) r0
        val r3: Size = com.lolaspeak.lolaspeak.extensions.ContextExtKt.getFullScreenSize(r3)
        val r3: Int = r3.getHeight()
        val r3: Float = (float) r3
        r1 = 0
        val r2: Int = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
        if (r2 != 0) goto L3c
        return
        L3c:
        val r1: Int = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
        if (r1 != 0) goto L41
        return
        L41:
        val r0: Float = r0 / r3
        r3 = 1055846127(0x3eeeeeef, float:0.46666667)
        val r1: Int = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
        r2 = 1065353216(0x3f800000, float:1.0)
        if (r1 <= 0) goto L57
        val r1: TextureView = r4.videoTexture
        r1.setScaleX(r2)
        val r4: TextureView = r4.videoTexture
        val r0: Float = r0 / r3
        r4.setScaleY(r0)
        return
        L57:
        val r1: TextureView = r4.videoTexture
        val r3: Float = r3 / r0
        r1.setScaleX(r3)
        val r3: TextureView = r4.videoTexture
        r3.setScaleY(r2)
        L62:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding):void")
    }
    fun applyWindowInsets(): Unit {
        itemView.setPadding(0, 0, 0, 0)
    }
    fun startPlayback(): Unit {
        if (player != null) {
        seekToStart()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.play()
        return
        return
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val build: ExoPlayer = ExoPlayer.Builder(context).build()
        build.setRepeatMode(0)
        build.setVolume(0.0f)
        build.setVideoTextureView(binding.videoTexture)
        build.setMediaItems(listOf((Object[]) MediaItem[]{MediaItem.fromUri(startPlayback$resIdToUri(R.raw.first_launch_good_hands)), MediaItem.fromUri(startPlayback$resIdToUri(R.raw.first_launch_good_hands_loop))}))
        build.addListener(loopListener)
        build.prepare()
        build.play()
        player = build
    }
    fun pausePlayback(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.pause()
    }
    fun seekToStart(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setRepeatMode(0)
        exoPlayer.seekTo(0, 0L)
    }
    fun releaseResources(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.release()
        player = null
    }
}
