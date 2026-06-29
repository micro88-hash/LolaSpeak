package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.drawable.Drawable
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewPropertyAnimator
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView
import com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.components.RoundMediaPlayer
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessagePlaybackSpeed
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatPhraseContentType
import com.lolaspeak.lolaspeak.modules.chatpractice.model.MessageViewState
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.common.AlignedTextItem
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.io.IOException
import java.util.Iterator
import java.util.List
import java.util.Locale
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.text.Regex
class ChatMessageGenericViewHolder {
    private var k: ,
    private val LARGE_PLAYER_X: Float
    private val MINIMIZED_PLAYER_SIZE: Float
    private val SUBTITLES_CONTAINER_SIZE: Float
    private val adapter: ChatMessageAdapter
    private var audioPlayer: MediaPlayer
    private val binding: ChatMessageGenericItemBinding
    private var currentAlignedTextItem: AlignedTextItem
    private var currentSubtitlesLine: Int
    private var isAudioPlaying: Boolean
    private var item: ChatMessageItem
    private val mainHandler: Handler
    private val partnerBackground: Drawable
    private val subtitlesViews: List<TextView>
    private var translationButtonHold: Boolean
    private val userBackground: Drawable
    fun ChatMessageGenericViewHolder(r7: ChatMessageGenericItemBinding, r8: ChatMessageAdapter): public {
        /*
        Method dump skipped, instructions count: 303
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders.ChatMessageGenericViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.ChatMessageGenericItemBinding, com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter):void")
    }
    fun isPlayingVideo(): Boolean {
        if (binding.mediaPlayer.isPlaying()) {
        return true
        val chatMessageItem: ChatMessageItem = item
        return (chatMessageItem != null ? chatMessageItem.getCurrentState() : null) == MessageViewState.LARGE_VIDEO_PLAYER
    }
    private var mediaPlayer: RoundMediaPlayer
    private var playMediaButton: LinearLayout
    private var chatMessageItem: ChatMessageItem
    private var videoSource: String
    private var favoritesButton: ImageButton
    private var grammarButton: ImageButton
    private var translateButton: FrameLayout
    private var chatMessageItem: ChatMessageItem
    private var translation: String
    private var translateButton2: FrameLayout
    private var speedButton: ImageView
    private var closeButton: ImageView
    private var messageWaveContainer: FrameLayout
    private var chatMessageItem: ChatMessageItem
    private var videoSource: String
    fun onTranslationReady(): Unit {
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        chatMessageGenericItemBinding.translateAnimation.cancelAnimation()
        chatMessageGenericItemBinding.translateAnimation.setAnimation("translation_downloaded_animation.json")
        chatMessageGenericItemBinding.translateAnimation.setRepeatCount(0)
        chatMessageGenericItemBinding.translateAnimation.playAnimation()
        val chatMessageItem: ChatMessageItem = item
        val translation: String = chatMessageItem != null ? chatMessageItem.getTranslation() : null
        if (translation == null || translation.length() == 0) {
        return
        val textView: TextView = chatMessageGenericItemBinding.translationTextView
        val chatMessageItem2: ChatMessageItem = item
        textView.setText(chatMessageItem2 != null ? chatMessageItem2.getTranslation() : null)
        if (translationButtonHold) {
        chatMessageGenericItemBinding.messageTextView.setVisibility(8)
        chatMessageGenericItemBinding.messageWaveContainer.setVisibility(8)
        chatMessageGenericItemBinding.translationTextView.setVisibility(0)
    }
    fun onVideoCompleted(): Unit {
        resetSubtitles()
        animateViewState(MessageViewState.MINIMIZED_VIDEO_PLAYER, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit onVideoCompleted$lambda$0
        onVideoCompleted$lambda$0 = ChatMessageGenericViewHolder.onVideoCompleted$lambda$0(ChatMessageGenericViewHolder.this)
        return onVideoCompleted$lambda$0
        })
    }
    fun onPositionChanged(position: Float): Unit {
        Object obj
        Object obj2
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem == null || chatMessageItem.getAlignedTextItems().isEmpty()) {
        return
        val it: Iterator<T> = chatMessageItem.getAlignedTextItems().iterator()
        while (true) {
        obj = null
        if (!it.hasNext()) {
        obj2 = null
        break
        obj2 = it.next()
        val alignedTextItem: AlignedTextItem = (AlignedTextItem) obj2
        if (alignedTextItem.getStart() < position && alignedTextItem.getEnd() > position) {
        break
        val alignedTextItem2: AlignedTextItem = (AlignedTextItem) obj2
        if (alignedTextItem2 == null || Intrinsics.areEqual(alignedTextItem2, currentAlignedTextItem)) {
        return
        currentAlignedTextItem = alignedTextItem2
        val it2: Iterator<T> = chatMessageItem.getMessageWords().iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next: Any = it2.next()
        val lowerCase: String = ((String) next).toLowerCase(Locale.ROOT)
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)")
        if (Intrinsics.areEqual(Regex("[.,:?!]").replace(lowerCase, ""), alignedTextItem2.getWord())) {
        obj = next
        break
        val str: String = (String) obj
        if (str != null) {
        val textView: TextView = subtitlesViews.get(currentSubtitlesLine)
        Intrinsics.checkNotNullExpressionValue(textView, "get(...)")
        val textView2: TextView = textView
        val str2: String = ((Object) textView2.getText()) + " " + str
        if (textView2.getPaint().measureText(str2) < binding.subtitlesContainer.getWidth()) {
        textView2.setText(str2)
        return
        if (currentSubtitlesLine == 0) {
        currentSubtitlesLine = 1
        subtitlesViews.get(1).setText(str)
        return
        currentSubtitlesLine = 0
        val it3: Iterator<T> = subtitlesViews.iterator()
        while (it3.hasNext()) {
        ((TextView) it3.next()).setText("")
        subtitlesViews.get(currentSubtitlesLine).setText(str)
    }
    fun onSpeedButtonClick(): Unit {
        ChatMessagePlaybackSpeed chatMessagePlaybackSpeed
        val chatMessageAdapter: ChatMessageAdapter = adapter
        if (chatMessageAdapter.getCurrentPlaybackSpeed() == ChatMessagePlaybackSpeed.NORMAL) {
        chatMessagePlaybackSpeed = ChatMessagePlaybackSpeed.SLOW
        } else {
        chatMessagePlaybackSpeed = ChatMessagePlaybackSpeed.NORMAL
        chatMessageAdapter.setCurrentPlaybackSpeed(chatMessagePlaybackSpeed)
        applyMessagePlaybackSpeed(adapter.getCurrentPlaybackSpeed())
        adapter.getOnPlaybackSpeedChanged().invoke(adapter.getCurrentPlaybackSpeed())
    }
    fun onCloseButtonClick(): Unit {
        binding.mediaPlayer.stop()
        onVideoCompleted()
    }
    fun applyMessagePlaybackSpeed(speed: ChatMessagePlaybackSpeed): Unit {
        binding.speedButton.setImageResource(speed.getIcon())
        binding.mediaPlayer.setPlaybackSpeed(speed.getValue())
    }
    fun playItemVideo(): Unit {
        resetSubtitles()
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null) {
        Intrinsics.checkNotNull(chatMessageItem)
        if (chatMessageItem.getVideoSource().length() > 0) {
        val roundMediaPlayer: RoundMediaPlayer = chatMessageGenericItemBinding.mediaPlayer
        val chatMessageItem2: ChatMessageItem = item
        Intrinsics.checkNotNull(chatMessageItem2)
        roundMediaPlayer.setMediaItem(chatMessageItem2.getVideoSource(), RoundMediaPlayer.MediaType.VIDEO)
        } else {
        val roundMediaPlayer2: RoundMediaPlayer = chatMessageGenericItemBinding.mediaPlayer
        val chatMessageItem3: ChatMessageItem = item
        Intrinsics.checkNotNull(chatMessageItem3)
        roundMediaPlayer2.setMediaItem(chatMessageItem3.getAudioSource(), RoundMediaPlayer.MediaType.AUDIO)
        chatMessageGenericItemBinding.mediaPlayer.play()
    }
    fun resetSubtitles(): Unit {
        val it: Iterator<T> = subtitlesViews.iterator()
        while (it.hasNext()) {
        ((TextView) it.next()).setText("")
        currentAlignedTextItem = null
        currentSubtitlesLine = 0
    }
    fun setViewState(state: MessageViewState): Unit {
        int dip2px
        int width
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null) {
        chatMessageItem.setCurrentState(state)
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        val i: Int = WhenMappings.$EnumSwitchMapping$0[state.ordinal()]
        if (i == 1) {
        chatMessageGenericItemBinding.speedButton.setVisibility(0)
        chatMessageGenericItemBinding.closeButton.setVisibility(0)
        chatMessageGenericItemBinding.textMessageContainer.setVisibility(8)
        chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(4)
        chatMessageGenericItemBinding.mediaPlayer.setVisibility(0)
        dip2px = UIHelper.dip2px(context, LARGE_PLAYER_X)
        width = ContextExtKt.getFullScreenSize(context).getWidth() - (dip2px * 2)
        } else {
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        chatMessageGenericItemBinding.speedButton.setVisibility(8)
        chatMessageGenericItemBinding.closeButton.setVisibility(8)
        val chatMessageItem2: ChatMessageItem = item
        if (chatMessageItem2 != null && chatMessageItem2.getAutoplay()) {
        val chatMessageItem3: ChatMessageItem = item
        if ((chatMessageItem3 != null ? chatMessageItem3.getContentType() : null) != ChatPhraseContentType.FREE_SPEAKING) {
        chatMessageGenericItemBinding.textMessageContainer.setVisibility(8)
        chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(4)
        chatMessageGenericItemBinding.mediaPlayer.setVisibility(0)
        dip2px = getMediaPlayerMinimizedPositionX()
        width = UIHelper.dip2px(context, 64.0f)
        chatMessageGenericItemBinding.textMessageContainer.setVisibility(0)
        chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(0)
        chatMessageGenericItemBinding.mediaPlayer.setVisibility(8)
        dip2px = getMediaPlayerMinimizedPositionX()
        width = UIHelper.dip2px(context, 64.0f)
        val mediaPlayer: RoundMediaPlayer = chatMessageGenericItemBinding.mediaPlayer
        Intrinsics.checkNotNullExpressionValue(mediaPlayer, "mediaPlayer")
        val roundMediaPlayer: RoundMediaPlayer = mediaPlayer
        val layoutParams: LayoutParams = roundMediaPlayer.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = width
        layoutParams.height = width
        roundMediaPlayer.setLayoutParams(layoutParams)
        val roundMediaPlayer2: RoundMediaPlayer = chatMessageGenericItemBinding.mediaPlayer
        Intrinsics.checkNotNullExpressionValue(itemView.getResources(), "getResources(...)")
        roundMediaPlayer2.setTranslationX(dip2px * ResourcesExtKt.getLayoutDirectionSign(r3))
        val subtitlesContainer: LinearLayout = chatMessageGenericItemBinding.subtitlesContainer
        Intrinsics.checkNotNullExpressionValue(subtitlesContainer, "subtitlesContainer")
        val linearLayout: LinearLayout = subtitlesContainer
        val layoutParams2: LayoutParams = linearLayout.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = -3
        linearLayout.setLayoutParams(layoutParams2)
        val chatMessageItem4: ChatMessageItem = item
        val videoSource: String = chatMessageItem4 != null ? chatMessageItem4.getVideoSource() : null
        if (videoSource == null || videoSource.length() == 0) {
        chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(8)
        chatMessageGenericItemBinding.playMediaImage.setImageResource(R.drawable.ic_sound_glassy)
        val playMediaButton: LinearLayout = chatMessageGenericItemBinding.playMediaButton
        Intrinsics.checkNotNullExpressionValue(playMediaButton, "playMediaButton")
        val linearLayout2: LinearLayout = playMediaButton
        val layoutParams3: LayoutParams = linearLayout2.getLayoutParams()
        if (layoutParams3 != null) {
        val layoutParams4: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams3
        layoutParams4.width = 0
        linearLayout2.setLayoutParams(layoutParams4)
        val favoritesButton: ImageButton = chatMessageGenericItemBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        val imageButton: ImageButton = favoritesButton
        val layoutParams5: LayoutParams = imageButton.getLayoutParams()
        if (layoutParams5 != null) {
        val layoutParams6: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams5
        layoutParams6.width = 0
        imageButton.setLayoutParams(layoutParams6)
        val grammarButton: ImageButton = chatMessageGenericItemBinding.grammarButton
        Intrinsics.checkNotNullExpressionValue(grammarButton, "grammarButton")
        val imageButton2: ImageButton = grammarButton
        val layoutParams7: LayoutParams = imageButton2.getLayoutParams()
        if (layoutParams7 != null) {
        val layoutParams8: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams7
        layoutParams8.width = 0
        imageButton2.setLayoutParams(layoutParams8)
        val translateButton: FrameLayout = chatMessageGenericItemBinding.translateButton
        Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton")
        val frameLayout: FrameLayout = translateButton
        val layoutParams9: LayoutParams = frameLayout.getLayoutParams()
        if (layoutParams9 != null) {
        val layoutParams10: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams9
        layoutParams10.width = 0
        frameLayout.setLayoutParams(layoutParams10)
        val textMessageButtonsContainer: ConstraintLayout = chatMessageGenericItemBinding.textMessageButtonsContainer
        Intrinsics.checkNotNullExpressionValue(textMessageButtonsContainer, "textMessageButtonsContainer")
        val constraintLayout: ConstraintLayout = textMessageButtonsContainer
        val layoutParams11: LayoutParams = constraintLayout.getLayoutParams()
        if (layoutParams11 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams12: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams11
        val layoutParams13: LayoutParams = layoutParams12
        layoutParams13.setMarginStart(adapter.getDp8())
        layoutParams13.setMarginEnd(adapter.getDp8())
        constraintLayout.setLayoutParams(layoutParams12)
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        } else {
        chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(0)
        chatMessageGenericItemBinding.playMediaImage.setImageResource(R.drawable.ic_play_round_glassy)
        val playMediaButton2: LinearLayout = chatMessageGenericItemBinding.playMediaButton
        Intrinsics.checkNotNullExpressionValue(playMediaButton2, "playMediaButton")
        val linearLayout3: LinearLayout = playMediaButton2
        val layoutParams14: LayoutParams = linearLayout3.getLayoutParams()
        if (layoutParams14 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams15: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams14
        layoutParams15.width = adapter.getDp96()
        linearLayout3.setLayoutParams(layoutParams15)
        val favoritesButton2: ImageButton = chatMessageGenericItemBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton2, "favoritesButton")
        val imageButton3: ImageButton = favoritesButton2
        val layoutParams16: LayoutParams = imageButton3.getLayoutParams()
        if (layoutParams16 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams17: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams16
        layoutParams17.width = adapter.getDp64()
        imageButton3.setLayoutParams(layoutParams17)
        val grammarButton2: ImageButton = chatMessageGenericItemBinding.grammarButton
        Intrinsics.checkNotNullExpressionValue(grammarButton2, "grammarButton")
        val imageButton4: ImageButton = grammarButton2
        val layoutParams18: LayoutParams = imageButton4.getLayoutParams()
        if (layoutParams18 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams19: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams18
        layoutParams19.width = adapter.getDp64()
        imageButton4.setLayoutParams(layoutParams19)
        val translateButton2: FrameLayout = chatMessageGenericItemBinding.translateButton
        Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton")
        val frameLayout2: FrameLayout = translateButton2
        val layoutParams20: LayoutParams = frameLayout2.getLayoutParams()
        if (layoutParams20 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams21: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams20
        layoutParams21.width = adapter.getDp64()
        frameLayout2.setLayoutParams(layoutParams21)
        val textMessageButtonsContainer2: ConstraintLayout = chatMessageGenericItemBinding.textMessageButtonsContainer
        Intrinsics.checkNotNullExpressionValue(textMessageButtonsContainer2, "textMessageButtonsContainer")
        val constraintLayout2: ConstraintLayout = textMessageButtonsContainer2
        val layoutParams22: LayoutParams = constraintLayout2.getLayoutParams()
        if (layoutParams22 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams23: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams22
        val layoutParams24: LayoutParams = layoutParams23
        layoutParams24.setMarginStart(0)
        layoutParams24.setMarginEnd(0)
        constraintLayout2.setLayoutParams(layoutParams23)
        resetSubtitles()
        setEnabledState(adapter.getIsEnabled())
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    fun getMediaPlayerMinimizedPositionX(): Int {
        val context: Context = itemView.getContext()
        val chatMessageItem: ChatMessageItem = item
        val dp24: Int = (chatMessageItem == null || !chatMessageItem.isUserPhrase()) ? adapter.getDp24() : adapter.getDp40()
        val chatMessageItem2: ChatMessageItem = item
        val dp40: Int = (chatMessageItem2 == null || !chatMessageItem2.isUserPhrase()) ? adapter.getDp40() : adapter.getDp24()
        Intrinsics.checkNotNull(context)
        val width: Int = (ContextExtKt.getFullScreenSize(context).getWidth() - dp24) - dp40
        val favoritesButton: ImageButton = binding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        val i: Int = (favoritesButton.getVisibility() == 0 ? 1 : 0) + 1
        val grammarButton: ImageButton = binding.grammarButton
        Intrinsics.checkNotNullExpressionValue(grammarButton, "grammarButton")
        val i2: Int = i + (grammarButton.getVisibility() == 0 ? 1 : 0)
        val translateButton: FrameLayout = binding.translateButton
        Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton")
        val i3: Int = i2 + (translateButton.getVisibility() == 0 ? 1 : 0)
        return dp24 + ((width - (adapter.getDp96() + ((i3 - 1) * adapter.getDp64()))) / (i3 + 1)) + ((adapter.getDp96() - (adapter.getDp64() * 2)) / 2) + UIHelper.dip2px(context, 18.0f)
    }
    fun animateViewState(state: MessageViewState, complete: Function0<Unit>): Unit {
        int dip2px
        ChatMessageItem chatMessageItem
        List<AlignedTextItem> alignedTextItems
        int i
        ChatMessageItem chatMessageItem2
        List<AlignedTextItem> alignedTextItems2
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val chatMessageItem3: ChatMessageItem = item
        if (chatMessageItem3 != null) {
        chatMessageItem3.setCurrentState(state)
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[state.ordinal()]
        if (i2 == 1) {
        hideTextMessageContainer()
        chatMessageGenericItemBinding.maskedCoverImageContainer.setVisibility(4)
        chatMessageGenericItemBinding.mediaPlayer.setVisibility(0)
        dip2px = UIHelper.dip2px(context, LARGE_PLAYER_X)
        val width: Int = ContextExtKt.getFullScreenSize(context).getWidth() - (dip2px * 2)
        val chatMessageItem4: ChatMessageItem = item
        if ((chatMessageItem4 == null || !chatMessageItem4.isUserPhrase()) && ((chatMessageItem = item) == null || !chatMessageItem.getShowAudioOnly())) {
        val chatMessageItem5: ChatMessageItem = item
        if (chatMessageItem5 != null && (alignedTextItems = chatMessageItem5.getAlignedTextItems()) != null && (!alignedTextItems.isEmpty())) {
        animateSubtitlesSizeTo(UIHelper.dip2px(context, SUBTITLES_CONTAINER_SIZE))
        applyMessagePlaybackSpeed(adapter.getCurrentPlaybackSpeed())
        i = width
        } else {
        if (i2 != 2) {
        throw NoWhenBranchMatchedException()
        showTextMessageContainer()
        chatMessageGenericItemBinding.speedButton.setVisibility(8)
        chatMessageGenericItemBinding.closeButton.setVisibility(8)
        dip2px = getMediaPlayerMinimizedPositionX()
        i = UIHelper.dip2px(context, 64.0f)
        val chatMessageItem6: ChatMessageItem = item
        if ((chatMessageItem6 == null || !chatMessageItem6.isUserPhrase()) && (chatMessageItem2 = item) != null && (alignedTextItems2 = chatMessageItem2.getAlignedTextItems()) != null && (!alignedTextItems2.isEmpty())) {
        animateSubtitlesSizeTo(0)
        animatePlayerSizeTo(i, dip2px, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit animateViewState$lambda$0$0
        animateViewState$lambda$0$0 = ChatMessageGenericViewHolder.animateViewState$lambda$0$0(MessageViewState.this, chatMessageGenericItemBinding, this, complete)
        return animateViewState$lambda$0$0
        })
    }
    private var i: Int
    private var chatMessageItem: ChatMessageItem
    fun showTextMessageContainer(): Unit {
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        chatMessageGenericItemBinding.textMessageContainer.setAlpha(0.0f)
        chatMessageGenericItemBinding.textMessageContainer.setScaleX(0.7f)
        chatMessageGenericItemBinding.textMessageContainer.setScaleY(0.7f)
        chatMessageGenericItemBinding.textMessageContainer.setPivotX(0.0f)
        chatMessageGenericItemBinding.textMessageContainer.setPivotY(chatMessageGenericItemBinding.textMessageContainer.getHeight())
        chatMessageGenericItemBinding.textMessageContainer.setVisibility(0)
        chatMessageGenericItemBinding.textMessageContainer.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).withLayer().start()
    }
    fun hideTextMessageContainer(): Unit {
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        chatMessageGenericItemBinding.textMessageContainer.setPivotX(0.0f)
        chatMessageGenericItemBinding.textMessageContainer.setPivotY(chatMessageGenericItemBinding.textMessageContainer.getHeight())
        chatMessageGenericItemBinding.textMessageContainer.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(300L).withEndAction(Runnable() {             override // java.lang.Runnable
        void run() {
        ChatMessageGenericViewHolder.hideTextMessageContainer$lambda$0$0(ChatMessageGenericItemBinding.this)
        }).withLayer().start()
    }
    fun animateSubtitlesSizeTo(targetSize: Int): Unit {
        val ofInt: ValueAnimator = ValueAnimator.ofInt(binding.subtitlesContainer.getHeight(), targetSize)
        ofInt.setInterpolator(LinearInterpolator())
        ofInt.setDuration(300L)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChatMessageGenericViewHolder.animateSubtitlesSizeTo$lambda$0(ChatMessageGenericViewHolder.this, valueAnimator)
        })
        ofInt.start()
    }
    private var animatedValue: Any
    private var intValue: Int
    private var subtitlesContainer: LinearLayout
    private var linearLayout: LinearLayout
    private var layoutParams: LayoutParams
    fun animatePlayerSizeTo(targetSize: Int, targetX: Int, doOnEnd: Function0<Unit>): Unit {
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        val ofInt: ValueAnimator = ValueAnimator.ofInt(chatMessageGenericItemBinding.mediaPlayer.getWidth(), targetSize)
        ofInt.setInterpolator(LinearInterpolator())
        ofInt.setDuration(300L)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        ChatMessageGenericViewHolder.animatePlayerSizeTo$lambda$0$0(ChatMessageGenericItemBinding.this, valueAnimator)
        })
        Intrinsics.checkNotNull(ofInt)
        ofInt.addListener(Animator.AnimatorListener() {             override // android.animation.Animator.AnimatorListener
        void onAnimationCancel(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationRepeat(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationStart(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animator) {
        Function0.invoke()
        })
        ofInt.start()
        val interpolator: ViewPropertyAnimator = chatMessageGenericItemBinding.mediaPlayer.animate().setDuration(300L).setInterpolator(LinearInterpolator())
        Intrinsics.checkNotNullExpressionValue(itemView.getResources(), "getResources(...)")
        interpolator.translationX(targetX * ResourcesExtKt.getLayoutDirectionSign(r5)).withLayer().start()
    }
    private var animatedValue: Any
    private var intValue: Int
    private var mediaPlayer: RoundMediaPlayer
    private var roundMediaPlayer: RoundMediaPlayer
    private var layoutParams: LayoutParams
    fun stopPlaying(excludingIndex: Int): Unit {
        if (excludingIndex != getBindingAdapterPosition()) {
        stopAudio()
        binding.mediaPlayer.stop()
        val chatMessageItem: ChatMessageItem = item
        if ((chatMessageItem != null ? chatMessageItem.getCurrentState() : null) == MessageViewState.LARGE_VIDEO_PLAYER) {
        animateViewState(MessageViewState.MINIMIZED_VIDEO_PLAYER, Function0() {                     override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit stopPlaying$lambda$0
        stopPlaying$lambda$0 = ChatMessageGenericViewHolder.stopPlaying$lambda$0(ChatMessageGenericViewHolder.this)
        return stopPlaying$lambda$0
        })
    }
    fun setEnabledState(enabled: Boolean): Unit {
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null) {
        val z: Boolean = true
        if (chatMessageItem == null || !chatMessageItem.getAutoplay()) {
        val chatMessageItem2: ChatMessageItem = item
        if ((chatMessageItem2 != null ? chatMessageItem2.getCurrentState() : null) == MessageViewState.MINIMIZED_VIDEO_PLAYER && !enabled) {
        z = false
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        chatMessageGenericItemBinding.maskedCoverImage.setAlpha(z ? 1.0f : 0.5f)
        chatMessageGenericItemBinding.playMediaButton.setAlpha(enabled ? 1.0f : 0.5f)
        chatMessageGenericItemBinding.favoritesButton.setAlpha(z ? 1.0f : 0.5f)
        chatMessageGenericItemBinding.grammarButton.setAlpha(z ? 1.0f : 0.5f)
        chatMessageGenericItemBinding.translateButton.setAlpha(z ? 1.0f : 0.5f)
    }
    fun toggleUserAudio(): Unit {
        if (isAudioPlaying) {
        stopAudio()
        } else {
        playAudio()
    }
    fun playAudio(): Unit {
        String str
        val chatMessageItem: ChatMessageItem = item
        val audioSource: String = chatMessageItem != null ? chatMessageItem.getAudioSource() : null
        if (!adapter.getInteractionsEnabled() || (str = audioSource) == null || str.length() == 0) {
        return
        adapter.getOnAudioPlay().invoke(Integer.valueOf(getBindingAdapterPosition()))
        isAudioPlaying = true
        updateMediaButtonState()
        val mediaPlayer: MediaPlayer = MediaPlayer()
        audioPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.setOnCompletionListener(MediaPlayer.OnCompletionListener() {             override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer2) {
        ChatMessageGenericViewHolder.playAudio$lambda$0(ChatMessageGenericViewHolder.this, mediaPlayer2)
        })
        val mediaPlayer2: MediaPlayer = audioPlayer
        Intrinsics.checkNotNull(mediaPlayer2)
        mediaPlayer2.setOnErrorListener(MediaPlayer.OnErrorListener() {             override // android.media.MediaPlayer.OnErrorListener
        boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
        boolean playAudio$lambda$1
        playAudio$lambda$1 = ChatMessageGenericViewHolder.playAudio$lambda$1(ChatMessageGenericViewHolder.this, mediaPlayer3, i, i2)
        return playAudio$lambda$1
        })
        val mediaPlayer3: MediaPlayer = audioPlayer
        Intrinsics.checkNotNull(mediaPlayer3)
        mediaPlayer3.setAudioAttributes(AudioAttributes.Builder().setContentType(2).setUsage(1).build())
        try {
        val mediaPlayer4: MediaPlayer = audioPlayer
        Intrinsics.checkNotNull(mediaPlayer4)
        mediaPlayer4.setDataSource(audioSource)
        val mediaPlayer5: MediaPlayer = audioPlayer
        Intrinsics.checkNotNull(mediaPlayer5)
        mediaPlayer5.setOnPreparedListener(MediaPlayer.OnPreparedListener() {                 override // android.media.MediaPlayer.OnPreparedListener
        void onPrepared(MediaPlayer mediaPlayer6) {
        mediaPlayer6.start()
        })
        val mediaPlayer6: MediaPlayer = audioPlayer
        Intrinsics.checkNotNull(mediaPlayer6)
        mediaPlayer6.prepareAsync()
        } catch (IOException unused) {
    }
    private var false: return
    fun stopAudio(): Unit {
        MediaPlayer mediaPlayer
        isAudioPlaying = false
        updateMediaButtonState()
        try {
        val mediaPlayer2: MediaPlayer = audioPlayer
        if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = audioPlayer) != null) {
        mediaPlayer.stop()
        val mediaPlayer3: MediaPlayer = audioPlayer
        if (mediaPlayer3 != null) {
        mediaPlayer3.reset()
        val mediaPlayer4: MediaPlayer = audioPlayer
        if (mediaPlayer4 != null) {
        mediaPlayer4.release()
        audioPlayer = null
        } catch (Exception unused) {
        val mediaPlayer5: MediaPlayer = audioPlayer
        if (mediaPlayer5 != null) {
        mediaPlayer5.release()
        audioPlayer = null
        } catch (Throwable th) {
        val mediaPlayer6: MediaPlayer = audioPlayer
        if (mediaPlayer6 != null) {
        mediaPlayer6.release()
        audioPlayer = null
        throw th
    }
    fun updateMediaButtonState(): Unit {
        mainHandler.post(Runnable() {             override // java.lang.Runnable
        void run() {
        ChatMessageGenericViewHolder.updateMediaButtonState$lambda$0(ChatMessageGenericViewHolder.this)
        })
    }
    private var chatMessageGenericItemBinding: ChatMessageGenericItemBinding
    private var chatMessageItem: ChatMessageItem
    private var videoSource: String
    fun updateShowAudioOnlyState(): Unit {
        val chatMessageGenericItemBinding: ChatMessageGenericItemBinding = binding
        val chatMessageItem: ChatMessageItem = item
        if (chatMessageItem != null && chatMessageItem.getShowAudioOnly()) {
        chatMessageGenericItemBinding.messageTextView.setVisibility(8)
        chatMessageGenericItemBinding.messageWaveContainer.setVisibility(0)
        } else {
        chatMessageGenericItemBinding.messageTextView.setVisibility(0)
        chatMessageGenericItemBinding.messageWaveContainer.setVisibility(8)
    }
}
