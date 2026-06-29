package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.drawable.Drawable
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import kotlin.Pair
class VideoLoopViewHolder {
    private var xi: ,
    private val binding: ChatVideoLoopItemBinding
    private var item: ChatMessageItem
    private var player: ExoPlayer
    fun VideoLoopViewHolder(r7: ChatVideoLoopItemBinding, r8: ChatMessageAdapter): public {
        /*
        r6 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
        val r0: String = "adapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
        val r0: ConstraintLayout = r7.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r6.<init>(r0)
        r6.binding = r7
        r6.adapter = r8
        val r8: View = r6.itemView
        val r8: Context = r8.getContext()
        if (r8 == 0) goto L3e
        val r7: Button = r7.continueButton
        val r0: BackgroundFactory = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
        val r6: View = r6.itemView
        val r1: Context = r6.getContext()
        val r6: String = "getContext(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
        r4 = 6
        r5 = 0
        r2 = 0
        r3 = 0
        val r6: Drawable = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.primaryButton$default(r0, r1, r2, r3, r4, r5)
        r7.setBackground(r6)
        L3e:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.VideoLoopViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatVideoLoopItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void")
    }
    fun bind(item: ChatMessageItem): Unit {
        item = item
        val chatVideoLoopItemBinding: ChatVideoLoopItemBinding = binding
        if (item != null && item.getAutoplay()) {
        if (chatVideoLoopItemBinding.getRoot().getContext() != null) {
        val continueButton: Button = chatVideoLoopItemBinding.continueButton
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton")
        val button: Button = continueButton
        val layoutParams: LayoutParams = button.getLayoutParams()
        if (layoutParams != null) {
        val context: Context = chatVideoLoopItemBinding.getRoot().getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        layoutParams.height = UIHelper.dip2px(context, 56.0f)
        button.setLayoutParams(layoutParams)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        chatVideoLoopItemBinding.continueButton.setVisibility(0)
        } else {
        chatVideoLoopItemBinding.continueButton.setVisibility(8)
        chatVideoLoopItemBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        VideoLoopViewHolder.bind$lambda$0$1(VideoLoopViewHolder.this, chatVideoLoopItemBinding, view)
        })
        Glide.with(chatVideoLoopItemBinding.coverImage).load(item.getCoverImage()).into((RequestBuilder<Drawable>) CustomTarget<Drawable>() {             override // com.bumptech.glide.request.target.Target
        void onLoadCleared(Drawable placeholder) {
        override // com.bumptech.glide.request.target.Target
        /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition)
        void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
        val context2: Context = ChatVideoLoopItemBinding.coverImage.getContext()
        if (context2 != null) {
        Pair<Integer, Integer> calculateSizeToFit = UIHelper.INSTANCE.calculateSizeToFit(UIHelper.dip2px(context2, resource.getIntrinsicWidth()), UIHelper.dip2px(context2, resource.getIntrinsicHeight()), UIHelper.dip2px(context2, 300.0f), UIHelper.dip2px(context2, 425.0f))
        val coverImage: ShapeableImageView = ChatVideoLoopItemBinding.coverImage
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage")
        val shapeableImageView: ShapeableImageView = coverImage
        val layoutParams2: LayoutParams = shapeableImageView.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.width = calculateSizeToFit.getFirst().intValue()
        layoutParams2.height = calculateSizeToFit.getSecond().intValue()
        shapeableImageView.setLayoutParams(layoutParams2)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        ChatVideoLoopItemBinding.coverImage.setImageDrawable(resource)
        })
        if (chatVideoLoopItemBinding.getRoot().getContext() != null) {
        val build: ExoPlayer = ExoPlayer.Builder(chatVideoLoopItemBinding.getRoot().getContext()).build()
        player = build
        Intrinsics.checkNotNull(build)
        build.setRepeatMode(1)
        val exoPlayer: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer)
        exoPlayer.setVolume(0.0f)
        val exoPlayer2: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer2)
        exoPlayer2.setVideoTextureView(chatVideoLoopItemBinding.videoTexture)
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        VideoLoopViewHolder.bind$lambda$0$1$0(ChatVideoLoopItemBinding.this)
    }
    private var duration: ValueAnimator
    fun onAnimationUpdate(valueAnimator: ValueAnimator): Unit {
        VideoLoopViewHolder.bind$lambda$0$1$0$0(ChatVideoLoopItemBinding.this, valueAnimator)
    }
    fun onAnimationCancel(animator: Animator): Unit {

    }
    fun onAnimationRepeat(animator: Animator): Unit {

    }
    fun onAnimationStart(animator: Animator): Unit {

    }
    fun onAnimationEnd(animator: Animator): Unit {
        ChatVideoLoopItemBinding.continueButton.setVisibility(8)
    }
    private var continueButton: Button
    private var button: Button
    private var layoutParams: LayoutParams
    private var animatedValue: Any
    fun pauseVideo(): Unit {
        ExoPlayer exoPlayer
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 == null || !exoPlayer2.isPlaying() || (exoPlayer = player) == null) {
        return
        exoPlayer.stop()
    }
    fun playVideo(): Unit {
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null) {
        Intrinsics.checkNotNull(chatMessageItem)
        val fromUri: MediaItem = MediaItem.fromUri(Uri.parse(chatMessageItem.getVideoSource()))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setMediaItem(fromUri)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.prepare()
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.play()
    }
    fun releaseResources(): Unit {
        binding.coverImage.setImageResource(R.color.transparent)
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.clearVideoSurface()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.stop()
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.release()
        player = null
    }
}
