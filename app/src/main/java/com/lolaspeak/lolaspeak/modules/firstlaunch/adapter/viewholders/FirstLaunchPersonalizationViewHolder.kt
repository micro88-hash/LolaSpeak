package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.view.animation.LinearInterpolator
import androidx.annotation.StringRes
import androidx.core.graphics.Insets
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.invisible
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic
import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import kotlin.math.roundToInt

/**
 * "Creating Your Program" / "Program Created!": only the progress arc with its percentage and the phase text,
 * in the centre of the screen (the video behind it, the topic cards and the reviews are removed).
 */
class FirstLaunchPersonalizationViewHolder(
    private val binding: FirstLaunchPersonalizationViewBinding,
    private val parentAdapter: FirstLaunchPageAdapter,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private val textColorWhite: Int
    private val textColorRed: Int
    private val textColorGreen: Int
    private val textColorBlue: Int
    private var animator: ValueAnimator? = null
    private var started = false
    private var shownPhase = 0

    init {
        val context = itemView.context
        textColorWhite = context.getColor(R.color.text_label01)
        textColorRed = context.getColor(R.color.bittersweet)
        textColorGreen = context.getColor(R.color.inchworm)
        textColorBlue = context.getColor(R.color.maya_blue)
        binding.progressAnimation.setDbAnimation("progressbar_slow.json")
    }

    override fun applyWindowInsets() {
        val context = itemView.context ?: return
        val systemInsets: Insets = context.getSystemInsets()
        binding.controlsContainer.setPadding(
            binding.controlsContainer.paddingLeft,
            systemInsets.top,
            binding.controlsContainer.paddingRight,
            systemInsets.bottom,
        )
    }

    override fun bind(item: FirstLaunchPageItem) {
        super.bind(item)
    }

    @Suppress("UNUSED_PARAMETER")
    fun startPersonalizing(topics: List<Topic>) {
        if (started) return
        started = true
        itemView.postDelayed({
            animatePhaseText(R.string.personalizing_choosing_episodes, textColorGreen)
            animator = ValueAnimator.ofFloat(0f, 1f).apply {
                duration = PROGRESS_DURATION_MS
                interpolator = LinearInterpolator()
                addUpdateListener { update ->
                    val fraction = update.animatedValue as Float
                    binding.progressAnimation.progress = fraction
                    val percent = (fraction * 100).roundToInt()
                    binding.progressTextView.text = percent.toString()
                    showPhaseFor(percent)
                }
                addListener(object : AnimatorListenerAdapter() {
                    private var cancelled = false
                    override fun onAnimationCancel(animation: Animator) {
                        cancelled = true
                    }

                    override fun onAnimationEnd(animation: Animator) {
                        if (!cancelled) finishPersonalizing()
                    }
                })
                start()
            }
        }, 300L)
    }

    private fun showPhaseFor(percent: Int) {
        val phase = when {
            percent >= 60 -> 2
            percent >= 30 -> 1
            else -> 0
        }
        if (phase == shownPhase) return
        shownPhase = phase
        if (phase == 1) animatePhaseText(R.string.personalizing_adding_chats, textColorBlue)
        if (phase == 2) animatePhaseText(R.string.personalizing_adding_interests, textColorRed)
    }

    private fun finishPersonalizing() {
        binding.progressAnimation.progress = 1f
        binding.progressTextView.text = "100"
        binding.creatingProgramTextView.invisible()
        animatePhaseText(R.string.personalizing_program_created, textColorWhite)
        parentAdapter.onPersonalizationComplete()
    }

    private fun animatePhaseText(@StringRes textRes: Int, color: Int) {
        binding.phaseTextView.alpha = 0f
        binding.phaseTextView.scaleX = 0.8f
        binding.phaseTextView.scaleY = 0.8f
        binding.phaseTextView.setText(textRes)
        binding.phaseTextView.setTextColor(color)
        binding.phaseTextView.animate()
            .setDuration(300L)
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .withLayer()
            .start()
    }

    private companion object {
        private const val PROGRESS_DURATION_MS = 6000L
    }
}
