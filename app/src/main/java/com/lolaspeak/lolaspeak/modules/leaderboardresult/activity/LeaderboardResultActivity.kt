package com.lolaspeak.lolaspeak.modules.leaderboardresult.activity

import android.animation.ObjectAnimator
import android.os.Bundle
import android.util.Property
import android.view.LayoutInflater
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.ImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardResultBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultMiddleOrDemotionBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultPromotionBinding
import com.lolaspeak.lolaspeak.databinding.LeaderboardResultTopThreeBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboardresult.LeaderboardResultConfigurator
import com.lolaspeak.lolaspeak.modules.leaderboardresult.interactor.LeaderboardResultInteractorInput
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultLeague
import com.lolaspeak.lolaspeak.modules.leaderboardresult.router.LeaderboardResultRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
class LeaderboardResultActivity : LocalizedActivity implements LeaderboardResultActivityInput {
    private var xi: ,
    private var binding: ActivityLeaderboardResultBinding
    private var interactor: LeaderboardResultInteractorInput
    private var router: LeaderboardResultRouterInput
    private var starImageAnimator: ObjectAnimator
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityLeaderboardResultBinding = ActivityLeaderboardResultBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val leaderboardResultInteractorInput: LeaderboardResultInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        LeaderboardResultConfigurator.INSTANCE.configure(this)
        configureView()
        val leaderboardResultInteractorInput2: LeaderboardResultInteractorInput = interactor
        if (leaderboardResultInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        leaderboardResultInteractorInput = leaderboardResultInteractorInput2
        leaderboardResultInteractorInput.initialize()
    }
    fun configure(interactor: LeaderboardResultInteractorInput, router: LeaderboardResultRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityLeaderboardResultBinding: ActivityLeaderboardResultBinding = binding
        val activityLeaderboardResultBinding2: ActivityLeaderboardResultBinding = null
        if (activityLeaderboardResultBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding = null
        activityLeaderboardResultBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        val activityLeaderboardResultBinding3: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding3 = null
        activityLeaderboardResultBinding3.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardResultActivity.configureView$lambda$0(LeaderboardResultActivity.this, view)
        })
        val activityLeaderboardResultBinding4: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityLeaderboardResultBinding2 = activityLeaderboardResultBinding4
        activityLeaderboardResultBinding2.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardResultActivity.configureView$lambda$1(LeaderboardResultActivity.this, view)
        })
    }
    private var leaderboardResultInteractorInput: LeaderboardResultInteractorInput
    private var leaderboardResultInteractorInput: LeaderboardResultInteractorInput
    fun close(): Unit {
        val leaderboardResultRouterInput: LeaderboardResultRouterInput = router
        if (leaderboardResultRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        leaderboardResultRouterInput = null
        leaderboardResultRouterInput.close()
    }
    fun displayMiddleOrDemotionResult(data: LeaderboardResultData): Unit {
        val activityLeaderboardResultBinding: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding = null
        activityLeaderboardResultBinding.rootView.setBackgroundResource(R.drawable.background_linear_gradient_black)
        val from: LayoutInflater = LayoutInflater.from(this)
        val activityLeaderboardResultBinding2: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding2 = null
        val inflate: LeaderboardResultMiddleOrDemotionBinding = LeaderboardResultMiddleOrDemotionBinding.inflate(from, activityLeaderboardResultBinding2.contentContainer, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val activityLeaderboardResultBinding3: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding3 = null
        activityLeaderboardResultBinding3.contentContainer.removeAllViews()
        val activityLeaderboardResultBinding4: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding4 = null
        activityLeaderboardResultBinding4.contentContainer.addView(inflate.getRoot())
        if (data.getZone() == LeaderboardZone.MIDDLE) {
        inflate.titleTextView.setText(R.string.screen_leaderboard_result_neutral_title)
        inflate.descriptionTextView.setText(R.string.screen_leaderboard_result_neutral_description)
        inflate.wishTextView.setText(R.string.screen_leaderboard_result_neutral_wish)
        inflate.redArrowIcon.setVisibility(8)
        } else if (data.getZone() == LeaderboardZone.DEMOTION) {
        inflate.titleTextView.setText(R.string.screen_leaderboard_result_demotion_title)
        inflate.descriptionTextView.setText(R.string.screen_leaderboard_result_demotion_description)
        inflate.wishTextView.setText(R.string.screen_leaderboard_result_demotion_wish)
        inflate.redArrowIcon.setVisibility(0)
        val lowerLeague: LeaderboardResultLeague = data.getLowerLeague()
        if (lowerLeague != null) {
        val lowerLeagueImage: ImageView = inflate.lowerLeagueImage
        Intrinsics.checkNotNullExpressionValue(lowerLeagueImage, "lowerLeagueImage")
        DownloadImageTask.execute$default(DownloadImageTask(lowerLeagueImage), lowerLeague.getImage(), null, 2, null)
        val upperLeague: LeaderboardResultLeague = data.getUpperLeague()
        if (upperLeague != null) {
        val upperLeagueImage: ImageView = inflate.upperLeagueImage
        Intrinsics.checkNotNullExpressionValue(upperLeagueImage, "upperLeagueImage")
        DownloadImageTask.execute$default(DownloadImageTask(upperLeagueImage), upperLeague.getImage(), null, 2, null)
        val newLeagueImage: ImageView = inflate.newLeagueImage
        Intrinsics.checkNotNullExpressionValue(newLeagueImage, "newLeagueImage")
        DownloadImageTask.execute$default(DownloadImageTask(newLeagueImage), data.getNewLeague().getImage(), null, 2, null)
        inflate.leagueNameTextView.setText(data.getNewLeague().getName())
    }
    fun displayTopThreeResult(data: LeaderboardResultData): Unit {
        val from: LayoutInflater = LayoutInflater.from(this)
        val activityLeaderboardResultBinding: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding = null
        val inflate: LeaderboardResultTopThreeBinding = LeaderboardResultTopThreeBinding.inflate(from, activityLeaderboardResultBinding.contentContainer, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val activityLeaderboardResultBinding2: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding2 = null
        activityLeaderboardResultBinding2.contentContainer.removeAllViews()
        val activityLeaderboardResultBinding3: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding3 = null
        activityLeaderboardResultBinding3.contentContainer.addView(inflate.getRoot())
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(30000L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        starImageAnimator = ofFloat
        val avatarImage: ImageView = inflate.avatarImage
        Intrinsics.checkNotNullExpressionValue(avatarImage, "avatarImage")
        DownloadImageTask.execute$default(DownloadImageTask(avatarImage), data.getUser().getAvatar(), null, 2, null)
        inflate.placeTextView.setText(String.valueOf(data.getPosition()))
        val position: Int = data.getPosition()
        if (position == 1) {
        inflate.crownImage.setImageResource(R.drawable.crown_gold)
        inflate.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_1_place_58)
        } else if (position == 2) {
        inflate.crownImage.setImageResource(R.drawable.crown_silver)
        inflate.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_2_place_58)
        } else {
        if (position != 3) {
        return
        inflate.crownImage.setImageResource(R.drawable.crown_bronze)
        inflate.placeIcon.setBackgroundResource(R.drawable.ic_leaderboard_3_place_58)
    }
    fun displayPromotionResult(data: LeaderboardResultData, currentLanguage: String): Unit {
        val from: LayoutInflater = LayoutInflater.from(this)
        val activityLeaderboardResultBinding: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding = null
        val inflate: LeaderboardResultPromotionBinding = LeaderboardResultPromotionBinding.inflate(from, activityLeaderboardResultBinding.contentContainer, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val activityLeaderboardResultBinding2: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding2 = null
        activityLeaderboardResultBinding2.contentContainer.removeAllViews()
        val activityLeaderboardResultBinding3: ActivityLeaderboardResultBinding = binding
        if (activityLeaderboardResultBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardResultBinding3 = null
        activityLeaderboardResultBinding3.contentContainer.addView(inflate.getRoot())
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(inflate.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(30000L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        starImageAnimator = ofFloat
        inflate.descriptionTextView.setText(getString(R.string.screen_leaderboard_result_promotion_description, Object[]{data.getNewLeague().getName()}))
        val newLeagueImage: ImageView = inflate.newLeagueImage
        Intrinsics.checkNotNullExpressionValue(newLeagueImage, "newLeagueImage")
        DownloadImageTask.execute$default(DownloadImageTask(newLeagueImage), data.getNewLeague().getImage(), null, 2, null)
        val avatarImage: ImageView = inflate.avatarImage
        Intrinsics.checkNotNullExpressionValue(avatarImage, "avatarImage")
        DownloadImageTask.execute$default(DownloadImageTask(avatarImage), data.getUser().getAvatar(), null, 2, null)
        inflate.placeTextView.setText(String.valueOf(data.getPosition()))
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val objectAnimator: ObjectAnimator = starImageAnimator
        if (objectAnimator != null) {
        objectAnimator.cancel()
    }
}
