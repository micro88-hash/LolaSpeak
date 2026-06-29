package com.lolaspeak.lolaspeak.modules.episodes.component

import android.content.Context
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import com.google.firebase.remoteconfig.RemoteConfigComponent
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EpisodeProgressIconsViewBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import io.sentry.Session
class EpisodeProgressIconsView : LinearLayout {
    private var xi: ,
    private val indicatorActive: Drawable
    private val indicatorDisabled: Drawable
    fun EpisodeProgressIconsView(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun EpisodeProgressIconsView(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun EpisodeProgressIconsView(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: EpisodeProgressIconsViewBinding = EpisodeProgressIconsViewBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        indicatorActive = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null)
        indicatorDisabled = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null)
    }
    fun clean(): Unit {
        val episodeProgressIconsViewBinding: EpisodeProgressIconsViewBinding = binding
        episodeProgressIconsViewBinding.training.setImageResource(R.drawable.ic_training_disabled)
        episodeProgressIconsViewBinding.trainingIndicator.setBackground(indicatorDisabled)
        episodeProgressIconsViewBinding.pronunciation.setImageResource(R.drawable.ic_pronunciation_disabled)
        episodeProgressIconsViewBinding.pronunciationIndicator.setBackground(indicatorDisabled)
        episodeProgressIconsViewBinding.tips.setImageResource(R.drawable.ic_tips_disabled)
        episodeProgressIconsViewBinding.tipsIndicator.setBackground(indicatorDisabled)
        episodeProgressIconsViewBinding.action.setImageResource(R.drawable.ic_action_disabled)
        episodeProgressIconsViewBinding.actionIndicator.setBackground(indicatorDisabled)
    }
    fun setTipsAreAvailable(isAvailable: Boolean): Unit {
        val tipsContainer: LinearLayout = binding.tipsContainer
        Intrinsics.checkNotNullExpressionValue(tipsContainer, "tipsContainer")
        tipsContainer.setVisibility(isAvailable ? 0 : 8)
    }
    fun activate(practiceFinished: Boolean, quality: Integer, pronunciationPassed: Boolean, tipsPassed: Boolean): Unit {
        int i
        int i2
        int i3
        int i4
        val episodeProgressIconsViewBinding: EpisodeProgressIconsViewBinding = binding
        val imageView: ImageView = episodeProgressIconsViewBinding.training
        if (practiceFinished) {
        i = R.drawable.ic_training_completed
        } else {
        i = R.drawable.ic_training_disabled
        imageView.setImageResource(i)
        episodeProgressIconsViewBinding.trainingIndicator.setBackground(practiceFinished ? indicatorActive : indicatorDisabled)
        val imageView2: ImageView = episodeProgressIconsViewBinding.pronunciation
        if (practiceFinished && pronunciationPassed) {
        i2 = R.drawable.ic_pronunciation_completed
        } else {
        i2 = R.drawable.ic_pronunciation_disabled
        imageView2.setImageResource(i2)
        episodeProgressIconsViewBinding.pronunciationIndicator.setBackground((practiceFinished && pronunciationPassed) ? indicatorActive : indicatorDisabled)
        val imageView3: ImageView = episodeProgressIconsViewBinding.tips
        if (practiceFinished && tipsPassed) {
        i3 = R.drawable.ic_tips_completed
        } else {
        i3 = R.drawable.ic_tips_disabled
        imageView3.setImageResource(i3)
        episodeProgressIconsViewBinding.tipsIndicator.setBackground((practiceFinished && tipsPassed) ? indicatorActive : indicatorDisabled)
        val imageView4: ImageView = episodeProgressIconsViewBinding.action
        if ((quality != null ? quality.intValue() : 0) >= 80) {
        i4 = R.drawable.ic_action_completed
        } else {
        i4 = R.drawable.ic_action_disabled
        imageView4.setImageResource(i4)
        episodeProgressIconsViewBinding.actionIndicator.setBackground((quality != null ? quality.intValue() : 0) >= 80 ? indicatorActive : indicatorDisabled)
    }
}
