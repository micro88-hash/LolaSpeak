package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.constraintlayout.widget.ConstraintLayout
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
class ChatMessageTextViewHolder {
    private var xi: ,
    private val binding: ChatMessageTextItemBinding
    private var item: ChatMessageItem
    fun ChatMessageTextViewHolder(r3: ChatMessageTextItemBinding, r4: ChatMessageAdapter): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
        val r0: String = "adapter"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r3.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        r2.binding = r3
        r2.adapter = r4
        val r4: ImageButton = r3.favoritesButton
        val r0: ChatMessageTextViewHolder$$ExternalSyntheticLambda0 = com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder$$ExternalSyntheticLambda0
        r0.<init>()
        r4.setOnClickListener(r0)
        val r4: ImageButton = r3.translateButton
        val r0: ChatMessageTextViewHolder$$ExternalSyntheticLambda1 = com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder$$ExternalSyntheticLambda1
        r0.<init>()
        r4.setOnTouchListener(r0)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageTextViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatMessageTextItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void")
    }
    fun bind(item: ChatMessageItem): Unit {
        item = item
        val chatMessageTextItemBinding: ChatMessageTextItemBinding = binding
        chatMessageTextItemBinding.messageTextView.setText(item.getText())
        chatMessageTextItemBinding.translationTextView.setText(item.getTranslation())
        val f: Float = 1.0f
        if (item.getCoverImage().length() > 0) {
        val messageImage: ShapeableImageView = chatMessageTextItemBinding.messageImage
        Intrinsics.checkNotNullExpressionValue(messageImage, "messageImage")
        DownloadImageTask.execute$default(DownloadImageTask(messageImage), item.getCoverImage(), false, null, 4, null)
        chatMessageTextItemBinding.messageImageContainer.setVisibility(0)
        val messageImageContainer: FrameLayout = chatMessageTextItemBinding.messageImageContainer
        Intrinsics.checkNotNullExpressionValue(messageImageContainer, "messageImageContainer")
        val frameLayout: FrameLayout = messageImageContainer
        val layoutParams: LayoutParams = frameLayout.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams2: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams
        val layoutParams3: LayoutParams = layoutParams2
        if (item.getTranslation().length() <= 0 && !item.getShowFavorites()) {
        f = 0.0f
        layoutParams3.horizontalBias = f
        frameLayout.setLayoutParams(layoutParams2)
        } else {
        chatMessageTextItemBinding.messageImage.setImageResource(R.color.transparent)
        chatMessageTextItemBinding.messageImageContainer.setVisibility(8)
        val messageImageContainer2: FrameLayout = chatMessageTextItemBinding.messageImageContainer
        Intrinsics.checkNotNullExpressionValue(messageImageContainer2, "messageImageContainer")
        val frameLayout2: FrameLayout = messageImageContainer2
        val layoutParams4: LayoutParams = frameLayout2.getLayoutParams()
        if (layoutParams4 != null) {
        val layoutParams5: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams4
        layoutParams5.horizontalBias = 1.0f
        frameLayout2.setLayoutParams(layoutParams5)
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        chatMessageTextItemBinding.translateButton.setVisibility(item.getTranslation().length() == 0 ? 8 : 0)
        chatMessageTextItemBinding.favoritesButton.setVisibility(item.getShowFavorites() ? 0 : 8)
        chatMessageTextItemBinding.textMessageContainer.setBackgroundResource(item.getPartnerMessageTheme().getBackgroundRes())
        val textMessageContainer: ConstraintLayout = chatMessageTextItemBinding.textMessageContainer
        Intrinsics.checkNotNullExpressionValue(textMessageContainer, "textMessageContainer")
        val constraintLayout: ConstraintLayout = textMessageContainer
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), getHasVisibleButtons() ? adapter.getDp64() : adapter.getDp16())
        val dp96: Int = (!item.getShowFavorites() || item.getTranslation().length() <= 0) ? adapter.getDp96() : adapter.getDp160()
        chatMessageTextItemBinding.messageTextView.setMinimumWidth(dp96)
        chatMessageTextItemBinding.translationTextView.setMinimumWidth(dp96)
        setEnabledState(adapter.getIsEnabled())
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
        return
        binding.getRoot().postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        ChatMessageTextViewHolder.bind$lambda$1(ChatMessageTextViewHolder.this)
        }, 500L)
    }
    fun getHasVisibleButtons(): Boolean {
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem == null || !chatMessageItem.getShowFavorites()) {
        val chatMessageItem2: ChatMessageItem = item
        val translation: String = chatMessageItem2 != null ? chatMessageItem2.getTranslation() : null
        if (translation == null || translation.length() == 0) {
        val chatMessageItem3: ChatMessageItem = item
        val coverImage: String = chatMessageItem3 != null ? chatMessageItem3.getCoverImage() : null
        if (coverImage == null || coverImage.length() == 0) {
        return false
        return true
    }
    fun setEnabledState(enabled: Boolean): Unit {
        binding.favoritesButton.setAlpha(enabled ? 0.5f : 0.25f)
        binding.translateButton.setAlpha(enabled ? 0.5f : 0.25f)
    }
}
