package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.content.res.TypedArray
import android.net.Uri
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import androidx.cardview.widget.CardView
import androidx.core.app.NotificationCompat
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.VideoButtonViewBinding
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory
import io.sentry.Session
import kotlin.Unit
import kotlin.text.StringsKt
class VideoButtonView : CardView implements LifecycleEventObserver {
    private var xi: ,
    private val binding: VideoButtonViewBinding
    private val exoPlayer: ExoPlayer
    private var isReleased: Boolean
    private var lifecycleOwner: LifecycleOwner
    fun VideoButtonView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun VideoButtonView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun VideoButtonView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: VideoButtonViewBinding = VideoButtonViewBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val create: ExoPlayer = ExoPlayerFactory.INSTANCE.create(context)
        create.setVolume(0.0f)
        create.setRepeatMode(1)
        create.setPlayWhenReady(true)
        exoPlayer = create
        setClipToOutline(true)
        create.setVideoTextureView(inflate.textureView)
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, R.styleable.VideoButtonView)
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)")
        val resourceId: Int = obtainStyledAttributes.getResourceId(R.styleable.VideoButtonView_fallbackImageResId, 0)
        if (resourceId != 0) {
        try {
        inflate.fallbackImageView.setImageResource(resourceId)
        } catch (Exception e) {
        Log.e(TAG, "Error setting up fallback image for resource " + resourceId, e)
        val resourceId2: Int = obtainStyledAttributes.getResourceId(R.styleable.VideoButtonView_videoRawResId, 0)
        if (resourceId2 != 0) {
        try {
        exoPlayer.setMediaItem(MediaItem.fromUri(Uri.parse("android.resource://" + context.getPackageName() + DomExceptionUtils.SEPARATOR + resourceId2)))
        exoPlayer.prepare()
        } catch (Exception e2) {
        Log.e(TAG, "Error setting up video for resource " + resourceId2, e2)
        val string: String = obtainStyledAttributes.getString(R.styleable.VideoButtonView_buttonText)
        if (string != null && !isBlank(string)) {
        binding.textView.setText(string)
        val unit: Unit = Unit
        obtainStyledAttributes.recycle()
    }
    fun onAttachedToWindow(): Unit {
        super.onAttachedToWindow()
        if (lifecycleOwner == null) {
        try {
        val context: Any = getContext()
        val lifecycleOwner: LifecycleOwner = context instanceof LifecycleOwner ? (LifecycleOwner) context : null
        if (lifecycleOwner != null) {
        setLifecycleOwner(lifecycleOwner)
        } catch (Exception e) {
        Log.e(TAG, "Error attaching lifecycle observer", e)
    }
    fun onDetachedFromWindow(): Unit {
        Lifecycle lifecycle
        super.onDetachedFromWindow()
        try {
        val lifecycleOwner: LifecycleOwner = lifecycleOwner
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
        lifecycle.removeObserver(this)
        exoPlayer.release()
        isReleased = true
        } catch (Exception e) {
        Log.e(TAG, "Error releasing resources", e)
    }
    fun onStateChanged(source: LifecycleOwner, event: Event): Unit {
        if (isReleased) {
        return
        try {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[event.ordinal()]
        if (i == 1) {
        exoPlayer.pause()
        } else {
        if (i != 2) {
        return
        exoPlayer.play()
        } catch (Exception e) {
        Log.e(TAG, "Error handling lifecycle event: " + event, e)
    }
    fun setLifecycleOwner(owner: LifecycleOwner): Unit {
        Lifecycle lifecycle
        Lifecycle lifecycle2
        try {
        val lifecycleOwner: LifecycleOwner = lifecycleOwner
        if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
        lifecycle2.removeObserver(this)
        lifecycleOwner = owner
        if (owner == null || (lifecycle = owner.getLifecycle()) == null) {
        return
        lifecycle.addObserver(this)
        } catch (Exception e) {
        Log.e(TAG, "Error setting lifecycle owner", e)
    }
    fun play(): Unit {
        if (isReleased) {
        return
        exoPlayer.play()
    }
    fun pause(): Unit {
        if (isReleased) {
        return
        exoPlayer.pause()
    }
    fun setText(text: CharSequence): Unit {
        binding.textView.setText(text)
    }
}
