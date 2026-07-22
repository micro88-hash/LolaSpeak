package com.lolaspeak.lolaspeak.modules.leaderboardresult.activity

import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.animation.LinearInterpolator
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardResultBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultMiddleOrDemotionBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultPromotionBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultTopThreeBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboardresult.LeaderboardResultConfigurator
import com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractorInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.router.LeaderboardResultRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class LeaderboardResultActivity : LocalizedActivity(), LeaderboardResultActivityInput {

    private lateinit var interactor: LeaderboardResultInteractorInput
    private lateinit var router: LeaderboardResultRouterInput
    private lateinit var binding: ActivityLeaderboardResultBinding
    private var starImageAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLeaderboardResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        LeaderboardResultConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(
        interactor: LeaderboardResultInteractorInput,
        router: LeaderboardResultRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.requestClose()
        }
        binding.closeButton.setOnClickListener {
            interactor.requestClose()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayMiddleOrDemotionResult(data: LeaderboardResultData) {
        binding.rootView.setBackgroundResource(R.drawable.background_linear_gradient_black)
        val contentBinding = LeaderboardResultMiddleOrDemotionBinding.inflate(
            LayoutInflater.from(this),
            binding.contentContainer,
            false
        )
        binding.contentContainer.removeAllViews()
        binding.contentContainer.addView(contentBinding.root)
        if (data.zone == LeaderboardZone.MIDDLE) {
            contentBinding.titleTextView.setText(R.string.screen_leaderboard_result_neutral_title)
            contentBinding.descriptionTextView.setText(R.string.screen_leaderboard_result_neutral_description)
            contentBinding.wishTextView.setText(R.string.screen_leaderboard_result_neutral_wish)
            contentBinding.redArrowIcon.visibility = View.GONE
        } else if (data.zone == LeaderboardZone.DEMOTION) {
            contentBinding.titleTextView.setText(R.string.screen_leaderboard_result_demotion_title)
            contentBinding.descriptionTextView.setText(R.string.screen_leaderboard_result_demotion_description)
            contentBinding.wishTextView.setText(R.string.screen_leaderboard_result_demotion_wish)
            contentBinding.redArrowIcon.visibility = View.VISIBLE
        }
        val lowerLeague = data.lowerLeague
        if (lowerLeague != null) {
            DownloadImageTask(contentBinding.lowerLeagueImage).execute(lowerLeague.image)
        }
        val upperLeague = data.upperLeague
        if (upperLeague != null) {
            DownloadImageTask(contentBinding.upperLeagueImage).execute(upperLeague.image)
        }
        DownloadImageTask(contentBinding.newLeagueImage).execute(data.newLeague.image)
        contentBinding.leagueNameTextView.text = data.newLeague.name
    }

    override fun displayTopThreeResult(data: LeaderboardResultData) {
        val contentBinding = LeaderboardResultTopThreeBinding.inflate(
            LayoutInflater.from(this),
            binding.contentContainer,
            false
        )
        binding.contentContainer.removeAllViews()
        binding.contentContainer.addView(contentBinding.root)
        starImageAnimator = ObjectAnimator.ofFloat(contentBinding.starImage, View.ROTATION, 0f, 360f).apply {
            duration = 30000L
            repeatCount = ObjectAnimator.INFINITE
            interpolator = LinearInterpolator()
            start()
        }
        DownloadImageTask(contentBinding.avatarImage).execute(data.user.avatar)
        contentBinding.placeTextView.text = data.position.toString()
        when (data.position) {
            1 -> {
                contentBinding.crownImage.setImageResource(R.drawable.crown_gold)
                contentBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_1_place_58)
            }
            2 -> {
                contentBinding.crownImage.setImageResource(R.drawable.crown_silver)
                contentBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_2_place_58)
            }
            3 -> {
                contentBinding.crownImage.setImageResource(R.drawable.crown_bronze)
                contentBinding.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_3_place_58)
            }
        }
    }

    override fun displayPromotionResult(data: LeaderboardResultData, currentLanguage: String) {
        val contentBinding = LeaderboardResultPromotionBinding.inflate(
            LayoutInflater.from(this),
            binding.contentContainer,
            false
        )
        binding.contentContainer.removeAllViews()
        binding.contentContainer.addView(contentBinding.root)
        starImageAnimator = ObjectAnimator.ofFloat(contentBinding.starImage, View.ROTATION, 0f, 360f).apply {
            duration = 30000L
            repeatCount = ObjectAnimator.INFINITE
            interpolator = LinearInterpolator()
            start()
        }
        contentBinding.descriptionTextView.text = getString(
            R.string.screen_leaderboard_result_promotion_description,
            data.newLeague.name
        )
        DownloadImageTask(contentBinding.newLeagueImage).execute(data.newLeague.image)
        DownloadImageTask(contentBinding.avatarImage).execute(data.user.avatar)
        contentBinding.placeTextView.text = data.position.toString()
    }

    override fun onDestroy() {
        super.onDestroy()
        starImageAnimator?.cancel()
    }

    companion object {
        const val LEADERBOARD_RESULT_DATA_EXTRA = "LEADERBOARD_RESULT_DATA_EXTRA"
    }
}
