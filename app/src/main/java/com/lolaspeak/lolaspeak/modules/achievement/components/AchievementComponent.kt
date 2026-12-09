package com.lolaspeak.lolaspeak.modules.achievement.components

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.animation.LinearInterpolator
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.AchievementComponentBinding
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class AchievementComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: AchievementComponentBinding =
        AchievementComponentBinding.inflate(LayoutInflater.from(context), this)

    private var starImageAnimator: ObjectAnimator? = null
    private var onShareClickListener: (() -> Unit)? = null

    init {
        starImageAnimator = ObjectAnimator.ofFloat(binding.starImage, ROTATION, 0f, 360f).apply {
            duration = 30000L
            repeatCount = ObjectAnimator.INFINITE
            interpolator = LinearInterpolator()
            start()
        }
        binding.shareAchievementButton.setOnClickListener {
            onShareClickListener?.invoke()
        }
    }

    fun showShareButton(show: Boolean) {
        binding.shareAchievementButton.visibility = if (show) VISIBLE else GONE
    }

    fun showTitle(isNewAchievement: Boolean) {
        if (isNewAchievement) {
            binding.congratulationsText.visibility = VISIBLE
            binding.congratulationsSubtitle.visibility = VISIBLE
            binding.awardEarnedText.visibility = GONE
        } else {
            binding.congratulationsText.visibility = GONE
            binding.congratulationsSubtitle.visibility = GONE
            binding.awardEarnedText.visibility = VISIBLE
        }
    }

    fun setLogo(image: String) {
        DownloadImageTask(binding.achievementLogo).execute(image)
    }

    fun setLogo(@DrawableRes resId: Int) {
        binding.achievementLogo.setImageResource(resId)
    }

    fun setKind(kind: AchievementKind) {
        binding.achievementKindText.visibility = VISIBLE
        binding.courseLogo.visibility = GONE
        val titleRes = when (kind) {
            AchievementKind.LOSCAR_AWARDS -> 0
            AchievementKind.LORD_OF_TIME -> R.string.achievements_lord_of_time_title
            AchievementKind.PRONUNCIATION_GURU -> R.string.achievements_pronunciation_guru_title
            AchievementKind.SPEAKING_MASTER -> R.string.achievements_speaking_master_title
            AchievementKind.STREAKS_POWER -> R.string.achievements_streak_power_title
            AchievementKind.UNSPEAKABLE -> R.string.achievements_word_wizard_title
        }
        if (titleRes != 0) {
            binding.achievementKindText.text = resources.getString(titleRes)
        } else {
            binding.achievementKindText.visibility = GONE
        }
    }

    fun setLevel(level: Int) {
        binding.achievementLevelText.visibility = VISIBLE
        binding.courseLogo.visibility = GONE
        binding.achievementLevelText.text = resources.getString(R.string.achievements_level, level)
    }

    fun setCourseLogo(image: String) {
        binding.achievementKindText.visibility = GONE
        binding.achievementLevelText.visibility = GONE
        binding.courseLogo.visibility = VISIBLE
        DownloadImageTask(binding.courseLogo).execute(image)
    }

    fun setResult(kind: AchievementKind, totalAmount: Int) {
        val resultText = when (kind) {
            AchievementKind.LOSCAR_AWARDS -> ""
            AchievementKind.LORD_OF_TIME -> {
                val quantity = resources.getQuantityString(
                    R.plurals.common_plural_minutes,
                    totalAmount,
                    totalAmount
                )
                resources.getString(R.string.achievements_lord_of_time_result, quantity)
            }
            AchievementKind.PRONUNCIATION_GURU -> {
                val quantity = resources.getQuantityString(
                    R.plurals.common_plural_phrases,
                    totalAmount,
                    totalAmount
                )
                resources.getString(R.string.achievements_pronunciation_guru_result, quantity)
            }
            AchievementKind.SPEAKING_MASTER -> {
                val quantity = resources.getQuantityString(
                    R.plurals.common_plural_unique_words,
                    totalAmount,
                    totalAmount
                )
                resources.getString(R.string.achievements_speaking_master_result, quantity)
            }
            AchievementKind.STREAKS_POWER -> {
                val quantity = resources.getQuantityString(
                    R.plurals.common_plural_days,
                    totalAmount,
                    totalAmount
                )
                resources.getString(R.string.achievements_streak_power_result, quantity)
            }
            AchievementKind.UNSPEAKABLE -> {
                resources.getQuantityString(
                    R.plurals.common_plural_words_learned,
                    totalAmount,
                    totalAmount
                )
            }
        }
        binding.achievementResultText.text = resultText
    }

    fun setResult(@StringRes resId: Int) {
        binding.achievementResultText.setText(resId)
    }

    fun setOnShareClickListener(listener: () -> Unit) {
        onShareClickListener = listener
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        starImageAnimator?.cancel()
        starImageAnimator = null
    }
}
