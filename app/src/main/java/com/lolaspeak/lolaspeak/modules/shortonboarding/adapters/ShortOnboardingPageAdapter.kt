package com.lolaspeak.lolaspeak.modules.shortonboarding.adapters

import android.content.Context
import android.content.res.Resources
import android.net.Uri
import android.view.LayoutInflater
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingAiPoweredPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingExerciseYourBrainPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingFreeTrialEnabledPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingGetFeedbackPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingImprovePronunciationPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingLearnNewWordsPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingProgressGrowPageBinding
import com.lolaspeak.lolaspeak.databinding.ShortOnboardingWhatYouGetPageBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageItem
import com.lolaspeak.lolaspeak.modules.shortonboarding.model.ShortOnboardingPageType
import java.util.ArrayList
import java.util.Iterator
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
class ShortOnboardingPageAdapter {
    private var xi: ,
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        if (viewType == ShortOnboardingPageType.AI_POWERED.ordinal()) {
        val inflate: ShortOnboardingAiPoweredPageBinding = ShortOnboardingAiPoweredPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val root: ConstraintLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val edgeToEdgeContentContainer: ConstraintLayout = inflate.edgeToEdgeContentContainer
        Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer, "edgeToEdgeContentContainer")
        val videoTexture: TextureView = inflate.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture, "videoTexture")
        return VideoItemViewHolder(root, edgeToEdgeContentContainer, videoTexture)
        if (viewType == ShortOnboardingPageType.GET_FEEDBACK.ordinal()) {
        val inflate2: ShortOnboardingGetFeedbackPageBinding = ShortOnboardingGetFeedbackPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        val root2: ConstraintLayout = inflate2.getRoot()
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)")
        val edgeToEdgeContentContainer2: ConstraintLayout = inflate2.edgeToEdgeContentContainer
        Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer2, "edgeToEdgeContentContainer")
        val videoTexture2: TextureView = inflate2.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture2, "videoTexture")
        return VideoItemViewHolder(root2, edgeToEdgeContentContainer2, videoTexture2)
        if (viewType == ShortOnboardingPageType.LEARN_NEW_WORDS.ordinal()) {
        val inflate3: ShortOnboardingLearnNewWordsPageBinding = ShortOnboardingLearnNewWordsPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        val root3: ConstraintLayout = inflate3.getRoot()
        Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)")
        val edgeToEdgeContentContainer3: ConstraintLayout = inflate3.edgeToEdgeContentContainer
        Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer3, "edgeToEdgeContentContainer")
        val videoTexture3: TextureView = inflate3.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture3, "videoTexture")
        return VideoItemViewHolder(root3, edgeToEdgeContentContainer3, videoTexture3)
        if (viewType == ShortOnboardingPageType.IMPROVE_PRONUNCIATION.ordinal()) {
        val inflate4: ShortOnboardingImprovePronunciationPageBinding = ShortOnboardingImprovePronunciationPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)")
        val root4: ConstraintLayout = inflate4.getRoot()
        Intrinsics.checkNotNullExpressionValue(root4, "getRoot(...)")
        val edgeToEdgeContentContainer4: ConstraintLayout = inflate4.edgeToEdgeContentContainer
        Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer4, "edgeToEdgeContentContainer")
        val videoTexture4: TextureView = inflate4.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture4, "videoTexture")
        return VideoItemViewHolder(root4, edgeToEdgeContentContainer4, videoTexture4)
        if (viewType == ShortOnboardingPageType.PROGRESS_GROW.ordinal()) {
        val inflate5: ShortOnboardingProgressGrowPageBinding = ShortOnboardingProgressGrowPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)")
        val root5: ConstraintLayout = inflate5.getRoot()
        Intrinsics.checkNotNullExpressionValue(root5, "getRoot(...)")
        val edgeToEdgeContentContainer5: ConstraintLayout = inflate5.edgeToEdgeContentContainer
        Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer5, "edgeToEdgeContentContainer")
        val videoTexture5: TextureView = inflate5.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture5, "videoTexture")
        return VideoItemViewHolder(root5, edgeToEdgeContentContainer5, videoTexture5)
        if (viewType == ShortOnboardingPageType.EXERCISE_YOUR_BRAIN.ordinal()) {
        val inflate6: ShortOnboardingExerciseYourBrainPageBinding = ShortOnboardingExerciseYourBrainPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)")
        val root6: ConstraintLayout = inflate6.getRoot()
        Intrinsics.checkNotNullExpressionValue(root6, "getRoot(...)")
        val edgeToEdgeContentContainer6: ConstraintLayout = inflate6.edgeToEdgeContentContainer
        Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer6, "edgeToEdgeContentContainer")
        val videoTexture6: TextureView = inflate6.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture6, "videoTexture")
        return VideoItemViewHolder(root6, edgeToEdgeContentContainer6, videoTexture6)
        if (viewType == ShortOnboardingPageType.WHAT_YOU_GET.ordinal()) {
        val inflate7: ShortOnboardingWhatYouGetPageBinding = ShortOnboardingWhatYouGetPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)")
        return WhatYouGetViewHolder(inflate7)
        if (viewType == ShortOnboardingPageType.FREE_TRIAL_ENABLED.ordinal()) {
        val inflate8: ShortOnboardingFreeTrialEnabledPageBinding = ShortOnboardingFreeTrialEnabledPageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)")
        return FreeTrialItemViewHolder(inflate8)
        throw IllegalStateException("viewType " + viewType + " does not satisfy ShortOnboardingPageType enum")
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: ShortOnboardingPageItem = getItem(position)
        if (holder instanceof VideoItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((VideoItemViewHolder) holder).bind(item)
        } else if (holder instanceof WhatYouGetViewHolder) {
        ((WhatYouGetViewHolder) holder).bind()
        } else if (holder instanceof FreeTrialItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((FreeTrialItemViewHolder) holder).bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return getItem(position).getType().ordinal()
    }
    fun onViewRecycled(holder: ViewHolder): Unit {
        super.onViewRecycled(holder)
        if (holder instanceof VideoItemViewHolder) {
        ((VideoItemViewHolder) holder).release()
    }
    fun VideoItemViewHolder(root: View, edgeToEdgeContentContainer: View, textureView: TextureView): public {
        super(root)
        edgeToEdgeContentContainer = edgeToEdgeContentContainer
        textureView = textureView
        currentVideoResId = -1
        loopListener = Player.Listener() {                 /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
        r0 = r0.this$0.player
        */
        override // androidx.media3.common.Player.Listener
        /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
        */
        void onMediaItemTransition(androidx.media3.common.MediaItem r1, int r2) {
        /*
        r0 = this
        val r1: ShortOnboardingPageAdapter$VideoItemViewHolder = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.this
        val r1: ExoPlayer = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.access$getPlayer$p(r1)
        if (r1 == 0) goto L1a
        val r1: Int = r1.getCurrentMediaItemIndex()
        r2 = 1
        if (r1 != r2) goto L1a
        val r0: ShortOnboardingPageAdapter$VideoItemViewHolder = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.this
        val r0: ExoPlayer = com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter.VideoItemViewHolder.access$getPlayer$p(r0)
        if (r0 == 0) goto L1a
        r0.setRepeatMode(r2)
        L1a:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.shortonboarding.adapters.ShortOnboardingPageAdapter$VideoItemViewHolder$loopListener$1.onMediaItemTransition(androidx.media3.common.MediaItem, int):void")
        }
        val context: Context = itemView.getContext()
        if (context != null) {
        val width: Float = ContextExtKt.getFullScreenSize(context).getWidth()
        val height: Float = ContextExtKt.getFullScreenSize(context).getHeight()
        if (width == 0.0f || height == 0.0f) {
        return
        val f: Float = width / height
        try {
        if (f > 0.46666667f) {
        textureView.setScaleX(1.0f)
        textureView.setScaleY(f / 0.46666667f)
        } else {
        textureView.setScaleX(0.46666667f / f)
        textureView.setScaleY(1.0f)
        } catch (Exception unused) {
    }
    fun bind(item: ShortOnboardingPageItem): Unit {
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val systemInsets: Insets = ContextExtKt.getSystemInsets(context)
        val view: View = edgeToEdgeContentContainer
        view.setPadding(view.getPaddingLeft(), systemInsets.top, view.getPaddingRight(), systemInsets.bottom)
        val bgVideoResId: Int = item.getType().getBgVideoResId()
        val loopVideoResId: Int = item.getType().getLoopVideoResId()
        if (player == null) {
        val build: ExoPlayer = ExoPlayer.Builder(itemView.getContext()).build()
        build.setRepeatMode(0)
        build.setVolume(0.0f)
        build.setPlayWhenReady(false)
        build.setVideoTextureView(textureView)
        player = build
        if (currentVideoResId != bgVideoResId) {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        if (loopVideoResId != 0) {
        exoPlayer.setMediaItems(listOf((Object[]) MediaItem[]{MediaItem.fromUri(bind$resIdToUri(bgVideoResId)), MediaItem.fromUri(bind$resIdToUri(loopVideoResId))}))
        exoPlayer.addListener(loopListener)
        } else {
        exoPlayer.setMediaItem(MediaItem.fromUri(bind$resIdToUri(bgVideoResId)))
        exoPlayer.prepare()
        currentVideoResId = bgVideoResId
    }
    fun seekToStart(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        if (exoPlayer.getMediaItemCount() > 1) {
        exoPlayer.setRepeatMode(0)
        exoPlayer.seekTo(0, 0L)
        } else {
        exoPlayer.seekTo(0L)
    }
    fun startPlayback(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.play()
    }
    fun release(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.release()
        player = null
        currentVideoResId = -1
    }
    fun WhatYouGetViewHolder(binding: ShortOnboardingWhatYouGetPageBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val systemInsets: Insets = ContextExtKt.getSystemInsets(context)
        val shortOnboardingWhatYouGetPageBinding: ShortOnboardingWhatYouGetPageBinding = binding
        val edgeToEdgeContentContainer: ConstraintLayout = shortOnboardingWhatYouGetPageBinding.edgeToEdgeContentContainer
        Intrinsics.checkNotNullExpressionValue(edgeToEdgeContentContainer, "edgeToEdgeContentContainer")
        val constraintLayout: ConstraintLayout = edgeToEdgeContentContainer
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), systemInsets.top, constraintLayout.getPaddingRight(), systemInsets.bottom)
        shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setOffscreenPageLimit(3)
        shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setAdapter(WhatYouGetAdapter(listOf((Object[]) Integer[]{0, 0, 0, 0})))
        shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setCurrentItem(1)
        shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.removeAllTabs()
        for (int i = 0 i < 2 i++) {
        val dip2px: Int = UIHelper.dip2px(context, 8.0f)
        val imageView: ImageView = ImageView(context)
        imageView.setLayoutParams(ViewGroup.LayoutParams(dip2px, dip2px))
        imageView.setImageResource(R.drawable.tab_selector)
        val newTab: Tab = shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.newTab()
        Intrinsics.checkNotNullExpressionValue(newTab, "newTab(...)")
        newTab.setCustomView(imageView)
        shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.addTab(newTab)
        shortOnboardingWhatYouGetPageBinding.whatYouGetPager.setOnIndicatorProgress(Function2() {                 override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit bind$lambda$0$1
        bind$lambda$0$1 = ShortOnboardingPageAdapter.WhatYouGetViewHolder.bind$lambda$0$1(ShortOnboardingWhatYouGetPageBinding.this, ((Integer) obj).intValue(), ((Float) obj2).floatValue())
        return bind$lambda$0$1
        })
        val touchables: ArrayList = shortOnboardingWhatYouGetPageBinding.whatYouGetPageIndicator.getTouchables()
        Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)")
        val it: Iterator = touchables.iterator()
        while (it.hasNext()) {
        ((View) it.next()).setClickable(false)
    }
    fun FreeTrialItemViewHolder(binding: ShortOnboardingFreeTrialEnabledPageBinding): public {
        super(binding.getRoot())
        binding = binding
    }
    fun bind(item: ShortOnboardingPageItem): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        binding.title.setText(context.getString(R.string.onboarding_short_trial_is_enabled, Integer.valueOf(item.getValue())))
    }
    fun playAnimation(onComplete: Function0<Unit>): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val shortOnboardingFreeTrialEnabledPageBinding: ShortOnboardingFreeTrialEnabledPageBinding = binding
        shortOnboardingFreeTrialEnabledPageBinding.switchContainer.postDelayed(Runnable() {                 override // java.lang.Runnable
        void run() {
        ShortOnboardingPageAdapter.FreeTrialItemViewHolder.playAnimation$lambda$0$0(context, shortOnboardingFreeTrialEnabledPageBinding, onComplete)
        }, 1000L)
    }
    private var resources: Resources
    private var dip2px: Float
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        ShortOnboardingPageAdapter.FreeTrialItemViewHolder.playAnimation$lambda$0$0$0(ShortOnboardingFreeTrialEnabledPageBinding.this, function0)
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        Function0.invoke()
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: ShortOnboardingPageItem, newItem: ShortOnboardingPageItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
