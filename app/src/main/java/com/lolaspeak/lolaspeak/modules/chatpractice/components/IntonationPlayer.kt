package com.lolaspeak.lolaspeak.modules.chatpractice.components

import android.animation.ValueAnimator
import android.content.Context
import android.content.res.TypedArray
import android.graphics.drawable.ClipDrawable
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.GravityCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.IntonationPlayerBinding
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.math.MathKt
class IntonationPlayer : ConstraintLayout {
    private var xi: ,
    private val binding: IntonationPlayerBinding
    private var onAudioPlayListener: Function0<Unit>
    private var player: ExoPlayer
    private val progressHandler: Handler
    private var valueAnimator: ValueAnimator
    fun IntonationPlayer(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun IntonationPlayer(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun IntonationPlayer(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: IntonationPlayerBinding = IntonationPlayerBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        progressHandler = Handler(Looper.getMainLooper())
        inflate.playButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        IntonationPlayer.toggleAudio()
        })
        val IntonationPlayer: Array<Int> = R.styleable.IntonationPlayer
        Intrinsics.checkNotNullExpressionValue(IntonationPlayer, "IntonationPlayer")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, IntonationPlayer, i, 0)
        inflate.progressIndicatorView.setBackground(obtainStyledAttributes.getDrawable(R.styleable.IntonationPlayer_indicatorDrawable))
        obtainStyledAttributes.recycle()
        if (isInEditMode()) {
        return
        val build: ExoPlayer = ExoPlayer.Builder(context).build()
        player = build
        Intrinsics.checkNotNull(build)
        build.addListener(Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onIsPlayingChanged(boolean isPlaying) {
        if (isPlaying) {
        IntonationPlayer.getCurrentPlayerPosition()
        return
        IntonationPlayer.progressHandler.removeCallbacksAndMessages(null)
        val valueAnimator: ValueAnimator = IntonationPlayer.valueAnimator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        IntonationPlayer.valueAnimator = null
        IntonationPlayer.binding.playButton.setImageResource(R.drawable.ic_play_intonation)
        IntonationPlayer.binding.intonationImageProgress.setImageLevel(0)
        IntonationPlayer.binding.progressIndicatorView.setScaleX(0.0f)
        })
    }
    fun getCurrentPlayerPosition(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        Intrinsics.checkNotNull(exoPlayer)
        if (exoPlayer.isPlaying()) {
        val exoPlayer2: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer2)
        if (exoPlayer2.getDuration() > 0) {
        val exoPlayer3: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer3)
        if (exoPlayer3.getCurrentPosition() > 0 && valueAnimator == null) {
        val exoPlayer4: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer4)
        val duration: Long = exoPlayer4.getDuration()
        val exoPlayer5: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer5)
        val currentPosition: Long = duration - exoPlayer5.getCurrentPosition()
        val ofFloat: ValueAnimator = ValueAnimator.ofFloat(0.0f, 1.0f)
        valueAnimator = ofFloat
        Intrinsics.checkNotNull(ofFloat)
        ofFloat.setInterpolator(LinearInterpolator())
        val valueAnimator: ValueAnimator = valueAnimator
        Intrinsics.checkNotNull(valueAnimator)
        valueAnimator.setDuration(currentPosition)
        val valueAnimator2: ValueAnimator = valueAnimator
        Intrinsics.checkNotNull(valueAnimator2)
        valueAnimator2.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {                             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator3) {
        IntonationPlayer.getCurrentPlayerPosition$lambda$0(IntonationPlayer.this, valueAnimator3)
        })
        val valueAnimator3: ValueAnimator = valueAnimator
        Intrinsics.checkNotNull(valueAnimator3)
        valueAnimator3.start()
        return
        progressHandler.postDelayed(Runnable() {                         override // java.lang.Runnable
        void run() {
        IntonationPlayer.getCurrentPlayerPosition()
        }, 20L)
    }
    fun toggleAudio(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null && exoPlayer.isPlaying()) {
        stopAudio()
        } else {
        playAudio()
    }
    fun playAudio(): Unit {
        val function0: Function0<Unit> = onAudioPlayListener
        if (function0 != null) {
        function0.invoke()
        binding.playButton.setImageResource(R.drawable.ic_stop_intonation)
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.seekTo(0L)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.play()
    }
    fun stopAudio(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.pause()
    }
    fun clear(): Unit {
        binding.intonationImage.setImageResource(R.color.transparent)
        binding.intonationImageProgress.setImageResource(R.color.transparent)
    }
    fun onDetachedFromWindow(): Unit {
        super.onDetachedFromWindow()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        val valueAnimator: ValueAnimator = valueAnimator
        if (valueAnimator != null) {
        valueAnimator.cancel()
        valueAnimator = null
    }
    fun onAudioPlay(listener: Function0<Unit>): Unit {
        onAudioPlayListener = listener
    }
    fun setData(audioSource: String, imageSource: String): Unit {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.parse(audioSource))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setPlayWhenReady(false)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.setMediaItem(fromUri)
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.prepare()
        Glide.with(this).load(imageSource).into((RequestBuilder<Drawable>) CustomTarget<Drawable>() {             override // com.bumptech.glide.request.target.Target
        void onLoadCleared(Drawable placeholder) {
        override // com.bumptech.glide.request.target.Target
        /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition)
        void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
        IntonationPlayer.binding.intonationImage.setImageDrawable(resource)
        IntonationPlayer.binding.intonationImageProgress.setImageDrawable(ClipDrawable(resource, GravityCompat.START, 1))
        })
    }
}
