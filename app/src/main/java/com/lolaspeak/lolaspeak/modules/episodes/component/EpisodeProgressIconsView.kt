package com.lolaspeak.lolaspeak.modules.episodes.component

import android.content.Context
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EpisodeProgressIconsViewBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory

class EpisodeProgressIconsView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding: EpisodeProgressIconsViewBinding =
        EpisodeProgressIconsViewBinding.inflate(LayoutInflater.from(context), this, true)
    private val indicatorActive: Drawable =
        BackgroundFactory.segmentedProgressCurrent(context)
    private val indicatorDisabled: Drawable =
        BackgroundFactory.segmentedProgressNormal(context)

    fun clean() {
        binding.training.setImageResource(R.drawable.ic_training_disabled)
        binding.trainingIndicator.background = indicatorDisabled
        binding.pronunciation.setImageResource(R.drawable.ic_pronunciation_disabled)
        binding.pronunciationIndicator.background = indicatorDisabled
        binding.tips.setImageResource(R.drawable.ic_tips_disabled)
        binding.tipsIndicator.background = indicatorDisabled
        binding.action.setImageResource(R.drawable.ic_action_disabled)
        binding.actionIndicator.background = indicatorDisabled
    }

    fun setTipsAreAvailable(isAvailable: Boolean) {
        binding.tipsContainer.visibility = if (isAvailable) View.VISIBLE else View.GONE
    }

    fun activate(
        practiceFinished: Boolean,
        quality: Int?,
        pronunciationPassed: Boolean,
        tipsPassed: Boolean
    ) {
        binding.training.setImageResource(
            if (practiceFinished) R.drawable.ic_training_completed else R.drawable.ic_training_disabled
        )
        binding.trainingIndicator.background =
            if (practiceFinished) indicatorActive else indicatorDisabled

        binding.pronunciation.setImageResource(
            if (practiceFinished && pronunciationPassed) {
                R.drawable.ic_pronunciation_completed
            } else {
                R.drawable.ic_pronunciation_disabled
            }
        )
        binding.pronunciationIndicator.background =
            if (practiceFinished && pronunciationPassed) indicatorActive else indicatorDisabled

        binding.tips.setImageResource(
            if (practiceFinished && tipsPassed) R.drawable.ic_tips_completed else R.drawable.ic_tips_disabled
        )
        binding.tipsIndicator.background =
            if (practiceFinished && tipsPassed) indicatorActive else indicatorDisabled

        val qualityValue = quality ?: 0
        binding.action.setImageResource(
            if (qualityValue >= 80) R.drawable.ic_action_completed else R.drawable.ic_action_disabled
        )
        binding.actionIndicator.background =
            if (qualityValue >= 80) indicatorActive else indicatorDisabled
    }
}
