package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.net.Uri
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.SurfaceView
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.media3.common.Format
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.databinding.PaywallSuccessLayoutBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function0
class PaywallSuccessComponent : ConstraintLayout {
    private var xi: ,
    private var exoPlayer: ExoPlayer
    private var onStartButtonClickListener: Function0<Unit>
    private var onVideoCompletionListener: Function0<Unit>
    fun PaywallSuccessComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun PaywallSuccessComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun PaywallSuccessComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: PaywallSuccessLayoutBinding = PaywallSuccessLayoutBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        setupListeners()
    }
    fun scaleVideoToFit(): Unit {
        val exoPlayer: ExoPlayer = exoPlayer
        if (exoPlayer == null) {
        return
        val videoFormat: Format = exoPlayer.getVideoFormat()
        val i: Int = videoFormat != null ? videoFormat.width : 1080
        val videoFormat2: Format = exoPlayer.getVideoFormat()
        val i2: Int = videoFormat2 != null ? videoFormat2.height : 1920
        if (binding.successVideoView.getWidth() <= 0 || binding.successVideoView.getHeight() <= 0) {
        return
        val width: Float = (i / i2) / (binding.successVideoView.getWidth() / binding.successVideoView.getHeight())
        if (width >= 1.0f) {
        binding.successVideoView.setScaleX(width)
        binding.successVideoView.setScaleY(1.0f)
        } else {
        binding.successVideoView.setScaleX(1.0f)
        binding.successVideoView.setScaleY(1.0f / width)
    }
    fun releasePlayer(): Unit {
        val exoPlayer: ExoPlayer = exoPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
        exoPlayer.release()
        exoPlayer = null
    }
    fun setOnStartButtonClickListener(listener: Function0<Unit>): Unit {
        onStartButtonClickListener = listener
    }
    fun setOnVideoCompletionListener(listener: Function0<Unit>): Unit {
        onVideoCompletionListener = listener
    }
    fun showSuccessScreen(successVideoUrl: String): Unit {
        setVisibility(0)
        if (successVideoUrl.length() > 0) {
        binding.successLoaderProgress.setIndeterminate(true)
        val successLoader: FrameLayout = binding.successLoader
        Intrinsics.checkNotNullExpressionValue(successLoader, "successLoader")
        successLoader.setVisibility(0)
        val successVideoView: SurfaceView = binding.successVideoView
        Intrinsics.checkNotNullExpressionValue(successVideoView, "successVideoView")
        successVideoView.setVisibility(0)
        setupExoPlayer(Uri.parse(successVideoUrl))
        return
        val successLoader2: FrameLayout = binding.successLoader
        Intrinsics.checkNotNullExpressionValue(successLoader2, "successLoader")
        successLoader2.setVisibility(8)
        binding.successLoaderProgress.setIndeterminate(false)
        val successVideoView2: SurfaceView = binding.successVideoView
        Intrinsics.checkNotNullExpressionValue(successVideoView2, "successVideoView")
        successVideoView2.setVisibility(8)
    }
    fun onDetachedFromWindow(): Unit {
        super.onDetachedFromWindow()
        releasePlayer()
    }
}
