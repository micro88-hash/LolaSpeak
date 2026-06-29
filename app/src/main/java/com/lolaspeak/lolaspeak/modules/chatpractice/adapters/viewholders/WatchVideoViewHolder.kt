package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class WatchVideoViewHolder {
    private var xi: ,
    private val binding: ChatWatchVideoItemBinding
    private var item: ChatMessageItem
    fun WatchVideoViewHolder(r7: ChatWatchVideoItemBinding, r8: ChatMessageAdapter): public {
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
        val r8: View = r6.itemView
        val r1: Context = r8.getContext()
        val r8: String = "getContext(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
        r4 = 6
        r5 = 0
        r2 = 0
        r3 = 0
        val r8: Drawable = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.primaryButton$default(r0, r1, r2, r3, r4, r5)
        r7.setBackground(r8)
        L3e:
        r6.hideComponents()
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.WatchVideoViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatWatchVideoItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void")
    }
    fun bind(item: ChatMessageItem): Unit {
        item = item
        hideComponents()
        val chatWatchVideoItemBinding: ChatWatchVideoItemBinding = binding
        val coverImage: ShapeableImageView = chatWatchVideoItemBinding.coverImage
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage")
        DownloadImageTask(coverImage).execute(item.getCoverImage(), false, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit bind$lambda$0$0
        bind$lambda$0$0 = WatchVideoViewHolder.bind$lambda$0$0(WatchVideoViewHolder.this, chatWatchVideoItemBinding)
        return bind$lambda$0$0
        })
    }
    private var chatMessageItem: ChatMessageItem
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        WatchVideoViewHolder.bind$lambda$0$0$0(WatchVideoViewHolder.this)
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        WatchVideoViewHolder.bind$lambda$0$0$1(ChatWatchVideoItemBinding.this, watchVideoViewHolder)
    }
    fun onClick(view: View): Unit {
        WatchVideoViewHolder.bind$lambda$0$0$2(WatchVideoViewHolder.this, view)
    }
    private var textView: TextView
    private var chatMessageItem2: ChatMessageItem
    private var textView2: TextView
    private var chatMessageItem3: ChatMessageItem
    fun onClick(view: View): Unit {
        WatchVideoViewHolder.bind$lambda$0$0$3(WatchVideoViewHolder.this, chatWatchVideoItemBinding, view)
    }
    private var onWatchVideoPlay: Unit>
    private var chatMessageItem: ChatMessageItem
    private var continueButton: Button
    private var button: Button
    private var layoutParams: LayoutParams
    private var context: Context
    fun onClick(view: View): Unit {
        WatchVideoViewHolder.bind$lambda$0$0$1$1(WatchVideoViewHolder.this, view)
    }
    private var onWatchVideoPlay: Unit>
    private var chatMessageItem: ChatMessageItem
    private var onWatchVideoPlay: Unit>
    private var chatMessageItem: ChatMessageItem
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        WatchVideoViewHolder.bind$lambda$0$0$3$0(ChatWatchVideoItemBinding.this)
    }
    private var duration: ValueAnimator
    fun onAnimationUpdate(valueAnimator: ValueAnimator): Unit {
        WatchVideoViewHolder.bind$lambda$0$0$3$0$0(ChatWatchVideoItemBinding.this, valueAnimator)
    }
    fun onAnimationCancel(animator: Animator): Unit {

    }
    fun onAnimationRepeat(animator: Animator): Unit {

    }
    fun onAnimationStart(animator: Animator): Unit {

    }
    fun onAnimationEnd(animator: Animator): Unit {
        ChatWatchVideoItemBinding.continueButton.setVisibility(8)
    }
    private var continueButton: Button
    private var button: Button
    private var layoutParams: LayoutParams
    private var animatedValue: Any
    fun hideComponents(): Unit {
        val chatWatchVideoItemBinding: ChatWatchVideoItemBinding = binding
        chatWatchVideoItemBinding.playIcon.setVisibility(8)
        chatWatchVideoItemBinding.nameTextView.setVisibility(8)
        chatWatchVideoItemBinding.durationTextView.setVisibility(8)
        chatWatchVideoItemBinding.continueButton.setVisibility(8)
    }
}
