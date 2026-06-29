package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.drawable.Drawable
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.bumptech.glide.Glide
import com.bumptech.glide.RequestBuilder
import com.bumptech.glide.request.target.CustomTarget
import com.bumptech.glide.request.transition.Transition
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import kotlin.Pair
class PictureViewHolder {
    private var xi: ,
    private val binding: ChatPictureItemBinding
    private var item: ChatMessageItem
    fun PictureViewHolder(r7: ChatPictureItemBinding, r8: ChatMessageAdapter): public {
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
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.PictureViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatPictureItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void")
    }
    fun bind(item: ChatMessageItem): Unit {
        item = item
        val chatPictureItemBinding: ChatPictureItemBinding = binding
        Glide.with(chatPictureItemBinding.pictureImageView).load(item.getCoverImage()).into((RequestBuilder<Drawable>) CustomTarget<Drawable>() {             override // com.bumptech.glide.request.target.Target
        void onLoadCleared(Drawable placeholder) {
        override // com.bumptech.glide.request.target.Target
        /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
        onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition)
        void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
        val context: Context = ChatPictureItemBinding.pictureImageView.getContext()
        if (context != null) {
        Pair<Integer, Integer> calculateSizeToFit = UIHelper.INSTANCE.calculateSizeToFit(UIHelper.dip2px(context, resource.getIntrinsicWidth()), UIHelper.dip2px(context, resource.getIntrinsicHeight()), UIHelper.dip2px(context, 300.0f), UIHelper.dip2px(context, 425.0f))
        val pictureImageView: ShapeableImageView = ChatPictureItemBinding.pictureImageView
        Intrinsics.checkNotNullExpressionValue(pictureImageView, "pictureImageView")
        val shapeableImageView: ShapeableImageView = pictureImageView
        val layoutParams: LayoutParams = shapeableImageView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = calculateSizeToFit.getFirst().intValue()
        layoutParams.height = calculateSizeToFit.getSecond().intValue()
        shapeableImageView.setLayoutParams(layoutParams)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        ChatPictureItemBinding.pictureImageView.setImageDrawable(resource)
        })
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null && chatMessageItem.getAutoplay()) {
        if (chatPictureItemBinding.getRoot().getContext() != null) {
        val continueButton: Button = chatPictureItemBinding.continueButton
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton")
        val button: Button = continueButton
        val layoutParams: LayoutParams = button.getLayoutParams()
        if (layoutParams != null) {
        val context: Context = chatPictureItemBinding.getRoot().getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        layoutParams.height = UIHelper.dip2px(context, 56.0f)
        button.setLayoutParams(layoutParams)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        chatPictureItemBinding.continueButton.setVisibility(0)
        } else {
        chatPictureItemBinding.continueButton.setVisibility(8)
        chatPictureItemBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        PictureViewHolder.bind$lambda$0$1(PictureViewHolder.this, chatPictureItemBinding, view)
        })
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        PictureViewHolder.bind$lambda$0$1$0(ChatPictureItemBinding.this)
    }
    private var duration: ValueAnimator
    fun onAnimationUpdate(valueAnimator: ValueAnimator): Unit {
        PictureViewHolder.bind$lambda$0$1$0$0(ChatPictureItemBinding.this, valueAnimator)
    }
    fun onAnimationCancel(animator: Animator): Unit {

    }
    fun onAnimationRepeat(animator: Animator): Unit {

    }
    fun onAnimationStart(animator: Animator): Unit {

    }
    fun onAnimationEnd(animator: Animator): Unit {
        ChatPictureItemBinding.continueButton.setVisibility(8)
    }
    private var continueButton: Button
    private var button: Button
    private var layoutParams: LayoutParams
    private var animatedValue: Any
    fun releaseResources(): Unit {
        binding.pictureImageView.setImageResource(R.color.transparent)
    }
}
