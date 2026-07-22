package com.lolaspeak.lolaspeak.modules.streakaward.activity

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityStreakAwardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconSelectorHelper
import com.lolaspeak.lolaspeak.modules.streakaward.StreakAwardConfigurator
import com.lolaspeak.lolaspeak.modules.streakaward.interactor.StreakAwardInteractorInput
import com.lolaspeak.lolaspeak.modules.streakaward.model.StreaksReachedGoalType
import com.lolaspeak.lolaspeak.modules.streakaward.router.StreakAwardRouterInput

class StreakAwardActivity : LocalizedActivity(), StreakAwardActivityInput {

    private lateinit var interactor: StreakAwardInteractorInput
    private lateinit var router: StreakAwardRouterInput
    private lateinit var binding: ActivityStreakAwardBinding

    private var starImageAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStreakAwardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        StreakAwardConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: StreakAwardInteractorInput, router: StreakAwardRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            interactor.requestContinue()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayStreakDay(goal: Int) {
        binding.streakDayText.text = goal.toString()
    }

    override fun displayStarImage(visible: Boolean) {
        if (visible) {
            binding.starImage.visibility = View.VISIBLE
            val animator = ObjectAnimator.ofFloat(binding.starImage, View.ROTATION, 0f, 360f)
            animator.duration = 30000L
            animator.repeatCount = ObjectAnimator.INFINITE
            animator.interpolator = LinearInterpolator()
            animator.start()
            starImageAnimator = animator
        } else {
            binding.starImage.visibility = View.GONE
        }
    }

    override fun displayGiftText(type: StreaksReachedGoalType, count: Int) {
        when (type) {
            StreaksReachedGoalType.VIDEOS -> {
                binding.giftTextView.setText(R.string.achievements_streak_exclusive_content_unlocked)
            }
            StreaksReachedGoalType.ICONS -> {
                binding.giftTextView.setText(R.string.achievements_streak_new_icon_unlocked)
            }
            StreaksReachedGoalType.FREEZES -> {
                binding.giftTextView.text = resources.getQuantityString(
                    R.plurals.achievements_plural_streak_freezes,
                    count,
                    count
                )
            }
        }
    }

    override fun displayGiftImage(type: StreaksReachedGoalType, count: Int, iconId: Int) {
        when (type) {
            StreaksReachedGoalType.VIDEOS -> {
                binding.giftImageView.setImageResource(R.drawable.ic_gift_video)
                val layoutParams = binding.giftImageView.layoutParams
                layoutParams.width = UIHelper.dip2px(this, 250f)
                layoutParams.height = UIHelper.dip2px(this, 100f)
                binding.giftImageView.layoutParams = layoutParams
            }
            StreaksReachedGoalType.ICONS -> {
                val iconResource = if (AppIconSelectorHelper.INSTANCE.hasIcon(iconId)) {
                    AppIconSelectorHelper.INSTANCE.getIconData(iconId).iconResource
                } else {
                    R.drawable.icon_lola_unknown
                }
                binding.giftImageView.setImageResource(iconResource)
                val layoutParams = binding.giftImageView.layoutParams
                layoutParams.width = UIHelper.dip2px(this, 100f)
                layoutParams.height = UIHelper.dip2px(this, 100f)
                binding.giftImageView.layoutParams = layoutParams
            }
            StreaksReachedGoalType.FREEZES -> {
                val freezeResource = when (count) {
                    1 -> R.drawable.ic_freeze_one
                    2 -> R.drawable.ic_freeze_two
                    else -> R.drawable.ic_freeze_three
                }
                binding.giftImageView.setImageResource(freezeResource)
            }
        }
    }

    override fun displayContinueButton(type: StreaksReachedGoalType) {
        val textRes = when (type) {
            StreaksReachedGoalType.VIDEOS -> R.string.achievements_streak_see_exclusive_content
            StreaksReachedGoalType.ICONS -> R.string.achievements_streak_choose_icon
            StreaksReachedGoalType.FREEZES -> R.string.common_continue
        }
        binding.continueButton.setText(textRes)
    }

    override fun displayContinueBroadcast(type: StreaksReachedGoalType) {
        val intent = Intent(STREAK_AWARD_CONTINUE_ACTION)
        intent.putExtra(STREAK_AWARD_TYPE, type)
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent)
    }

    override fun displayUpdateModal() {
        router.openUpdateModal()
    }

    override fun onDestroy() {
        super.onDestroy()
        starImageAnimator?.cancel()
    }

    companion object {
        const val REACHED_GOAL_EXTRA = "REACHED_GOAL_EXTRA"
        const val STREAK_AWARD_CONTINUE_ACTION = "STREAK_AWARD_CONTINUE_ACTION"
        const val STREAK_AWARD_TYPE = "STREAK_AWARD_TYPE"
    }
}
