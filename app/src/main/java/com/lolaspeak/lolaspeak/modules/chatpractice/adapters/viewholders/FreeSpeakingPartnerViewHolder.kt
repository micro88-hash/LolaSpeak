package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.os.Handler
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FreeSpeakingPartnerViewHolder {
    private var xi: ,
    private val binding: ChatFreeSpeakingPartnerMessageBinding
    private var isTextToSpeechPlaying: Boolean
    private var item: ChatMessageItem
    private val mainHandler: Handler
    private var translationButtonHold: Boolean
    fun FreeSpeakingPartnerViewHolder(r7: ChatFreeSpeakingPartnerMessageBinding, r8: ChatMessageAdapter): public {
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
        val r8: Handler = android.os.Handler
        val r0: Looper = android.os.Looper.getMainLooper()
        r8.<init>(r0)
        r6.mainHandler = r8
        val r8: View = r6.itemView
        val r8: Context = r8.getContext()
        if (r8 == 0) goto L45
        val r8: ConstraintLayout = r7.textMessageContainer
        val r0: BackgroundFactory = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
        val r1: View = r6.itemView
        val r1: Context = r1.getContext()
        val r2: String = "getContext(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        val r0: Drawable = r0.chatPartnerMessage(r1)
        r8.setBackground(r0)
        L45:
        val r8: FrameLayout = r7.playMediaButton
        val r0: FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda0 = com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda0
        r0.<init>()
        r8.setOnClickListener(r0)
        val r8: LottieAnimationView = r7.playMediaAnimation
        val r0: String = "PlayBack_wave.json"
        r8.setAnimation(r0)
        val r8: LottieAnimationView = r7.playMediaAnimation
        r0 = 1
        r8.setRepeatMode(r0)
        val r8: LottieAnimationView = r7.playMediaAnimation
        r1 = -1
        r8.setRepeatCount(r1)
        val r8: ImageButton = r7.favoritesButton
        val r2: FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda1 = com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda1
        r2.<init>()
        r8.setOnClickListener(r2)
        val r8: FrameLayout = r7.translateButton
        val r2: FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda2 = com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda2
        r2.<init>()
        r8.setOnTouchListener(r2)
        val r8: ImageView = r7.messageWaveImage
        r2 = 5
        val r2: Array<Integer> = java.lang.Integer[r2]
        val r3: Int = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_1
        val r3: Integer = java.lang.Integer.valueOf(r3)
        r4 = 0
        r2[r4] = r3
        val r3: Int = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_2
        val r3: Integer = java.lang.Integer.valueOf(r3)
        r2[r0] = r3
        val r3: Int = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_3
        val r3: Integer = java.lang.Integer.valueOf(r3)
        r5 = 2
        r2[r5] = r3
        val r3: Int = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_4
        val r3: Integer = java.lang.Integer.valueOf(r3)
        r5 = 3
        r2[r5] = r3
        val r3: Int = com.lolaspeak.lolaspeak.R.drawable.audio_wave_long_5
        val r3: Integer = java.lang.Integer.valueOf(r3)
        r5 = 4
        r2[r5] = r3
        val r2: List = kotlin.collections.listOf(r2)
        val r2: Collection = (java.util.Collection) r2
        val r3: Random$Default = kotlin.random.Random.INSTANCE
        val r3: Random = (kotlin.random.Random) r3
        val r2: Any = kotlin.collections.random(r2, r3)
        val r2: Number = (java.lang.Number) r2
        val r2: Int = r2.intValue()
        r8.setImageResource(r2)
        val r8: LottieAnimationView = r7.messageWaveAnimation
        val r2: String = "audio_wave_long.json"
        r8.setAnimation(r2)
        val r8: LottieAnimationView = r7.messageWaveAnimation
        r8.setRepeatMode(r0)
        val r8: LottieAnimationView = r7.messageWaveAnimation
        r8.setRepeatCount(r1)
        val r8: LottieAnimationView = r7.messageWaveAnimation
        r8.setClipToCompositionBounds(r4)
        val r8: FrameLayout = r7.messageWaveContainer
        val r0: FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda3 = com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder$$ExternalSyntheticLambda3
        r0.<init>()
        r8.setOnClickListener(r0)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.FreeSpeakingPartnerViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void")
    }
    private var playMediaButton: FrameLayout
    private var favoritesButton: ImageButton
    private var translateButton: FrameLayout
    private var chatMessageItem: ChatMessageItem
    private var translation: String
    private var translateButton2: FrameLayout
    private var messageWaveContainer: FrameLayout
    fun onTranslationReady(): Unit {
        val chatFreeSpeakingPartnerMessageBinding: ChatFreeSpeakingPartnerMessageBinding = binding
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.cancelAnimation()
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setAnimation("translation_downloaded_animation.json")
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setRepeatCount(0)
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.playAnimation()
        val chatMessageItem: ChatMessageItem = item
        val translation: String = chatMessageItem != null ? chatMessageItem.getTranslation() : null
        if (translation == null || translation.length() == 0) {
        return
        val textView: TextView = chatFreeSpeakingPartnerMessageBinding.translationTextView
        val chatMessageItem2: ChatMessageItem = item
        textView.setText(chatMessageItem2 != null ? chatMessageItem2.getTranslation() : null)
        if (translationButtonHold) {
        chatFreeSpeakingPartnerMessageBinding.messageTextView.setVisibility(8)
        chatFreeSpeakingPartnerMessageBinding.messageWaveContainer.setVisibility(8)
        chatFreeSpeakingPartnerMessageBinding.translationTextView.setVisibility(0)
    }
    fun bind(item: ChatMessageItem): Unit {
        item = item
        val chatFreeSpeakingPartnerMessageBinding: ChatFreeSpeakingPartnerMessageBinding = binding
        chatFreeSpeakingPartnerMessageBinding.messageTextView.setText(item.getText())
        chatFreeSpeakingPartnerMessageBinding.translationTextView.setText(item.getTranslation())
        chatFreeSpeakingPartnerMessageBinding.favoritesButton.setVisibility(item.getShowFavorites() ? 0 : 8)
        chatFreeSpeakingPartnerMessageBinding.translateButton.setVisibility(item.getTranslationsEnabled() ? 0 : 8)
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.cancelAnimation()
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setVisibility(0)
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setRepeatCount(0)
        if (item.getTranslation().length() > 0) {
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setAnimation("translation_downloaded_static.json")
        } else {
        chatFreeSpeakingPartnerMessageBinding.translateAnimation.setAnimation("translation_initial_static.json")
        setEnabledState(adapter.getIsEnabled())
        val chatMessageItem: ChatMessageItem = item
        val freeSpeakingPartnerImage: String = chatMessageItem != null ? chatMessageItem.getFreeSpeakingPartnerImage() : null
        if (freeSpeakingPartnerImage == null || freeSpeakingPartnerImage.length() == 0) {
        chatFreeSpeakingPartnerMessageBinding.partnerImageContainer.setVisibility(8)
        } else {
        chatFreeSpeakingPartnerMessageBinding.partnerImageContainer.setVisibility(0)
        val partnerImage: ImageView = chatFreeSpeakingPartnerMessageBinding.partnerImage
        Intrinsics.checkNotNullExpressionValue(partnerImage, "partnerImage")
        val downloadImageTask: DownloadImageTask = DownloadImageTask(partnerImage)
        val chatMessageItem2: ChatMessageItem = item
        DownloadImageTask.execute$default(downloadImageTask, chatMessageItem2 != null ? chatMessageItem2.getFreeSpeakingPartnerImage() : null, null, 2, null)
        val chatMessageItem3: ChatMessageItem = item
        val freeSpeakingPartnerImage2: String = chatMessageItem3 != null ? chatMessageItem3.getFreeSpeakingPartnerImage() : null
        if (freeSpeakingPartnerImage2 == null || freeSpeakingPartnerImage2.length() == 0 || !item.getTranslationsEnabled()) {
        val partnerImageContainer: FrameLayout = chatFreeSpeakingPartnerMessageBinding.partnerImageContainer
        Intrinsics.checkNotNullExpressionValue(partnerImageContainer, "partnerImageContainer")
        val frameLayout: FrameLayout = partnerImageContainer
        val layoutParams: LayoutParams = frameLayout.getLayoutParams()
        if (layoutParams != null) {
        val layoutParams2: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams
        layoutParams2.width = 0
        frameLayout.setLayoutParams(layoutParams2)
        val playMediaButton: FrameLayout = chatFreeSpeakingPartnerMessageBinding.playMediaButton
        Intrinsics.checkNotNullExpressionValue(playMediaButton, "playMediaButton")
        val frameLayout2: FrameLayout = playMediaButton
        val layoutParams3: LayoutParams = frameLayout2.getLayoutParams()
        if (layoutParams3 != null) {
        val layoutParams4: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams3
        layoutParams4.width = 0
        frameLayout2.setLayoutParams(layoutParams4)
        val favoritesButton: ImageButton = chatFreeSpeakingPartnerMessageBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        val imageButton: ImageButton = favoritesButton
        val layoutParams5: LayoutParams = imageButton.getLayoutParams()
        if (layoutParams5 != null) {
        val layoutParams6: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams5
        layoutParams6.width = 0
        imageButton.setLayoutParams(layoutParams6)
        val translateButton: FrameLayout = chatFreeSpeakingPartnerMessageBinding.translateButton
        Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton")
        val frameLayout3: FrameLayout = translateButton
        val layoutParams7: LayoutParams = frameLayout3.getLayoutParams()
        if (layoutParams7 != null) {
        val layoutParams8: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams7
        layoutParams8.width = 0
        frameLayout3.setLayoutParams(layoutParams8)
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        val partnerImageContainer2: FrameLayout = chatFreeSpeakingPartnerMessageBinding.partnerImageContainer
        Intrinsics.checkNotNullExpressionValue(partnerImageContainer2, "partnerImageContainer")
        val frameLayout4: FrameLayout = partnerImageContainer2
        val layoutParams9: LayoutParams = frameLayout4.getLayoutParams()
        if (layoutParams9 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams10: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams9
        layoutParams10.width = adapter.getDp64()
        frameLayout4.setLayoutParams(layoutParams10)
        val playMediaButton2: FrameLayout = chatFreeSpeakingPartnerMessageBinding.playMediaButton
        Intrinsics.checkNotNullExpressionValue(playMediaButton2, "playMediaButton")
        val frameLayout5: FrameLayout = playMediaButton2
        val layoutParams11: LayoutParams = frameLayout5.getLayoutParams()
        if (layoutParams11 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams12: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams11
        layoutParams12.width = adapter.getDp64()
        frameLayout5.setLayoutParams(layoutParams12)
        val favoritesButton2: ImageButton = chatFreeSpeakingPartnerMessageBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton2, "favoritesButton")
        val imageButton2: ImageButton = favoritesButton2
        val layoutParams13: LayoutParams = imageButton2.getLayoutParams()
        if (layoutParams13 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams14: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams13
        layoutParams14.width = adapter.getDp64()
        imageButton2.setLayoutParams(layoutParams14)
        val translateButton2: FrameLayout = chatFreeSpeakingPartnerMessageBinding.translateButton
        Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton")
        val frameLayout6: FrameLayout = translateButton2
        val layoutParams15: LayoutParams = frameLayout6.getLayoutParams()
        if (layoutParams15 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams16: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams15
        layoutParams16.width = adapter.getDp64()
        frameLayout6.setLayoutParams(layoutParams16)
        val chatMessageItem4: ChatMessageItem = item
        if (chatMessageItem4 == null || !chatMessageItem4.getAutoplay()) {
        return
        mainHandler.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        FreeSpeakingPartnerViewHolder.bind$lambda$0$8(FreeSpeakingPartnerViewHolder.this)
        }, 500L)
    }
    fun stopPlaying(excludingIndex: Int): Unit {
        if (excludingIndex != getBindingAdapterPosition()) {
        stopTextToSpeech()
    }
    fun onTtsCompleted(): Unit {
        if (isTextToSpeechPlaying) {
        isTextToSpeechPlaying = false
        updateMediaButtonState()
        adapter.getOnFreeSpeakingPartnerAudioCompleted().invoke()
    }
    fun setEnabledState(enabled: Boolean): Unit {
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null) {
        if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
        binding.playMediaButton.setAlpha(enabled ? 1.0f : 0.5f)
        binding.favoritesButton.setAlpha(enabled ? 1.0f : 0.5f)
        binding.translateButton.setAlpha(enabled ? 0.8f : 0.5f)
    }
    fun toggleTextToSpeech(): Unit {
        if (isTextToSpeechPlaying) {
        stopTextToSpeech()
        adapter.getOnFreeSpeakingPartnerAudioCompleted().invoke()
        } else {
        playTextToSpeech()
    }
    fun playTextToSpeech(): Unit {
        if (!adapter.getInteractionsEnabled() || item == null) {
        return
        adapter.getOnAudioPlay().invoke(Integer.valueOf(getBindingAdapterPosition()))
        isTextToSpeechPlaying = true
        updateMediaButtonState()
        Function1<String, Unit> onTtsPlayRequested = adapter.getOnTtsPlayRequested()
        val chatMessageItem: ChatMessageItem = item
        Intrinsics.checkNotNull(chatMessageItem)
        onTtsPlayRequested.invoke(chatMessageItem.getText())
    }
    fun stopTextToSpeech(): Unit {
        if (isTextToSpeechPlaying) {
        isTextToSpeechPlaying = false
        updateMediaButtonState()
        adapter.getOnTtsStopRequested().invoke()
    }
    fun updateMediaButtonState(): Unit {
        mainHandler.post(Runnable() {             override // java.lang.Runnable
        void run() {
        FreeSpeakingPartnerViewHolder.updateMediaButtonState$lambda$0(FreeSpeakingPartnerViewHolder.this)
        })
    }
    private var chatFreeSpeakingPartnerMessageBinding: ChatFreeSpeakingPartnerMessageBinding
    fun updateShowAudioOnlyState(): Unit {
        val chatFreeSpeakingPartnerMessageBinding: ChatFreeSpeakingPartnerMessageBinding = binding
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null && chatMessageItem.getShowAudioOnly()) {
        chatFreeSpeakingPartnerMessageBinding.messageTextView.setVisibility(8)
        chatFreeSpeakingPartnerMessageBinding.messageWaveContainer.setVisibility(0)
        } else {
        chatFreeSpeakingPartnerMessageBinding.messageTextView.setVisibility(0)
        chatFreeSpeakingPartnerMessageBinding.messageWaveContainer.setVisibility(8)
    }
}
