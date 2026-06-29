package com.lolaspeak.lolaspeak.modules.leaderboarduser.activity

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityLeaderboardUserBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.leaderboarduser.LeaderboardUserConfigurator
import com.lolaspeak.lolaspeak.modules.leaderboarduser.interactor.LeaderboardUserInteractorInput
import com.lolaspeak.lolaspeak.modules.leaderboarduser.router.LeaderboardUserRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.protocol.User
class LeaderboardUserActivity : LocalizedActivity implements LeaderboardUserActivityInput {
    private var xi: ,
    private val IS_EDIT_MODE_EXTRA: String
    private val USERNAME_EXTRA: String
    private var binding: ActivityLeaderboardUserBinding
    private var interactor: LeaderboardUserInteractorInput
    private var router: LeaderboardUserRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityLeaderboardUserBinding = ActivityLeaderboardUserBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val leaderboardUserInteractorInput: LeaderboardUserInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        LeaderboardUserConfigurator.INSTANCE.configure(this)
        configureView()
        val leaderboardUserInteractorInput2: LeaderboardUserInteractorInput = interactor
        if (leaderboardUserInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        leaderboardUserInteractorInput = leaderboardUserInteractorInput2
        leaderboardUserInteractorInput.initialize()
    }
    fun configure(interactor: LeaderboardUserInteractorInput, router: LeaderboardUserRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityLeaderboardUserBinding: ActivityLeaderboardUserBinding = binding
        val activityLeaderboardUserBinding2: ActivityLeaderboardUserBinding = null
        if (activityLeaderboardUserBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding = null
        activityLeaderboardUserBinding.editBackButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.configureView$lambda$0(LeaderboardUserActivity.this, view)
        })
        val activityLeaderboardUserBinding3: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding3 = null
        activityLeaderboardUserBinding3.editCloseButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.configureView$lambda$1(LeaderboardUserActivity.this, view)
        })
        val activityLeaderboardUserBinding4: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding4 = null
        activityLeaderboardUserBinding4.avatarUpdateButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.configureView$lambda$2(LeaderboardUserActivity.this, view)
        })
        val activityLeaderboardUserBinding5: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding5 = null
        activityLeaderboardUserBinding5.usernameUpdateButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.configureView$lambda$3(LeaderboardUserActivity.this, view)
        })
        val activityLeaderboardUserBinding6: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding6 = null
        val leaderboardUserActivity: LeaderboardUserActivity = this
        activityLeaderboardUserBinding6.invitationNextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null))
        val activityLeaderboardUserBinding7: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding7 = null
        activityLeaderboardUserBinding7.editContinueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null))
        val activityLeaderboardUserBinding8: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding8 = null
        activityLeaderboardUserBinding8.usernameUpdateButton.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null))
        val activityLeaderboardUserBinding9: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding9 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding9 = null
        activityLeaderboardUserBinding9.generateUsernameText.setBackground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null))
        val activityLeaderboardUserBinding10: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding10 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding10 = null
        activityLeaderboardUserBinding10.avatarUpdateButton.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null))
        val activityLeaderboardUserBinding11: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding11 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityLeaderboardUserBinding2 = activityLeaderboardUserBinding11
        activityLeaderboardUserBinding2.generateAvatarText.setBackground(BackgroundFactory.listItemNormal$default(BackgroundFactory.INSTANCE, leaderboardUserActivity, 0.0f, 0.0f, 6, null))
    }
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput2: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput3: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput2: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput3: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    fun close(): Unit {
        val leaderboardUserRouterInput: LeaderboardUserRouterInput = router
        if (leaderboardUserRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        leaderboardUserRouterInput = null
        leaderboardUserRouterInput.close()
    }
    fun displayOnboardingMode(): Unit {
        val activityLeaderboardUserBinding: ActivityLeaderboardUserBinding = binding
        val activityLeaderboardUserBinding2: ActivityLeaderboardUserBinding = null
        if (activityLeaderboardUserBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding = null
        activityLeaderboardUserBinding.invitationCloseButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.displayOnboardingMode$lambda$0(LeaderboardUserActivity.this, view)
        })
        val activityLeaderboardUserBinding3: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding3 = null
        activityLeaderboardUserBinding3.invitationNoThanks.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.displayOnboardingMode$lambda$1(LeaderboardUserActivity.this, view)
        })
        val activityLeaderboardUserBinding4: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding4 = null
        activityLeaderboardUserBinding4.invitationNextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.displayOnboardingMode$lambda$2(LeaderboardUserActivity.this, view)
        })
        val activityLeaderboardUserBinding5: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding5 = null
        activityLeaderboardUserBinding5.editBackButton.setVisibility(0)
        val activityLeaderboardUserBinding6: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding6 = null
        activityLeaderboardUserBinding6.editCloseButton.setVisibility(8)
        val activityLeaderboardUserBinding7: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding7 = null
        activityLeaderboardUserBinding7.editContinueButton.setText(R.string.screen_leaderboard_join_weekly_tournaments)
        val activityLeaderboardUserBinding8: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityLeaderboardUserBinding2 = activityLeaderboardUserBinding8
        activityLeaderboardUserBinding2.editContinueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.displayOnboardingMode$lambda$3(LeaderboardUserActivity.this, view)
        })
    }
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput2: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput3: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput2: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput3: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    fun displayEditMode(): Unit {
        val activityLeaderboardUserBinding: ActivityLeaderboardUserBinding = binding
        val activityLeaderboardUserBinding2: ActivityLeaderboardUserBinding = null
        if (activityLeaderboardUserBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding = null
        activityLeaderboardUserBinding.mainPager.removeViewAt(0)
        val activityLeaderboardUserBinding3: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding3 = null
        activityLeaderboardUserBinding3.editBackButton.setVisibility(8)
        val activityLeaderboardUserBinding4: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding4 = null
        activityLeaderboardUserBinding4.editCloseButton.setVisibility(0)
        val activityLeaderboardUserBinding5: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding5 = null
        activityLeaderboardUserBinding5.editContinueButton.setText(R.string.common_save)
        val activityLeaderboardUserBinding6: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityLeaderboardUserBinding2 = activityLeaderboardUserBinding6
        activityLeaderboardUserBinding2.editContinueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LeaderboardUserActivity.displayEditMode$lambda$0(LeaderboardUserActivity.this, view)
        })
    }
    private var leaderboardUserInteractorInput: LeaderboardUserInteractorInput
    fun displayGenerateScreen(): Unit {
        val activityLeaderboardUserBinding: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding = null
        activityLeaderboardUserBinding.mainPager.setCurrentItem(1)
    }
    fun displayInvitationScreen(): Unit {
        val activityLeaderboardUserBinding: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding = null
        activityLeaderboardUserBinding.mainPager.setCurrentItem(0)
    }
    fun displayLeaderboardScreen(): Unit {
        val leaderboardUserRouterInput: LeaderboardUserRouterInput = router
        if (leaderboardUserRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        leaderboardUserRouterInput = null
        leaderboardUserRouterInput.openLeaderboardScreen()
    }
    fun displayAvatar(avatarUrl: String): Unit {
        val activityLeaderboardUserBinding: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding = null
        val avatarImage: ImageView = activityLeaderboardUserBinding.avatarImage
        Intrinsics.checkNotNullExpressionValue(avatarImage, "avatarImage")
        DownloadImageTask.execute$default(DownloadImageTask(avatarImage), avatarUrl, null, 2, null)
    }
    fun displayUsername(username: String): Unit {
        val activityLeaderboardUserBinding: ActivityLeaderboardUserBinding = binding
        if (activityLeaderboardUserBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityLeaderboardUserBinding = null
        activityLeaderboardUserBinding.usernameTextView.setText(username)
    }
}
