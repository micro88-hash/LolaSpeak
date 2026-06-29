package com.lolaspeak.lolaspeak.modules.getstarted.activity

import android.net.Uri
import android.os.Bundle
import android.view.SurfaceView
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.google.android.material.tabs.TabLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGetStartedBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.getstarted.GetStartedConfigurator
import com.lolaspeak.lolaspeak.modules.getstarted.adapters.AppAchievementsAdapter
import com.lolaspeak.lolaspeak.modules.getstarted.interactor.GetStartedInteractorInput
import com.lolaspeak.lolaspeak.modules.getstarted.router.GetStartedRouterInput
import java.util.ArrayList
import java.util.Iterator
import kotlin.collections.CollectionsKt
class GetStartedActivity : LocalizedActivity implements GetStartedActivityInput {
    private var xi: ,
    private var interactor: GetStartedInteractorInput
    private var router: GetStartedRouterInput
    private var videoPlayer: ExoPlayer
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGetStartedBinding = ActivityGetStartedBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val getStartedInteractorInput: GetStartedInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GetStartedConfigurator.INSTANCE.configure(this)
        configureView()
        val getStartedInteractorInput2: GetStartedInteractorInput = interactor
        if (getStartedInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        getStartedInteractorInput = getStartedInteractorInput2
        getStartedInteractorInput.initialize()
    }
    fun configure(interactor: GetStartedInteractorInput, router: GetStartedRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGetStartedBinding: ActivityGetStartedBinding = binding
        if (activityGetStartedBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGetStartedBinding = null
        activityGetStartedBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GetStartedActivity.configureView$lambda$0$0(GetStartedActivity.this, view)
        })
        val getStartedActivity: GetStartedActivity = this
        activityGetStartedBinding.getStartedButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, getStartedActivity, 0.0f, 0.0f, 6, null))
        activityGetStartedBinding.getStartedButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GetStartedActivity.configureView$lambda$0$1(GetStartedActivity.this, view)
        })
        activityGetStartedBinding.haveAccountButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, getStartedActivity, 0.0f, 0.0f, 6, null))
        activityGetStartedBinding.haveAccountButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GetStartedActivity.configureView$lambda$0$2(GetStartedActivity.this, view)
        })
        val backgroundVideoSurfaceView: SurfaceView = activityGetStartedBinding.backgroundVideoSurfaceView
        Intrinsics.checkNotNullExpressionValue(backgroundVideoSurfaceView, "backgroundVideoSurfaceView")
        setupVideoPlayer(backgroundVideoSurfaceView, R.raw.paywall_background_video)
        activityGetStartedBinding.achievementsPager.setOffscreenPageLimit(2)
        activityGetStartedBinding.achievementsPager.setAdapter(AppAchievementsAdapter(listOf((Object[]) Integer[]{Integer.valueOf(R.drawable.average_app_rating), Integer.valueOf(R.drawable.amount_of_app_users), Integer.valueOf(R.drawable.amount_of_app_ratings)})))
        activityGetStartedBinding.achievementsPager.setCurrentItem(1)
        activityGetStartedBinding.achievementsPageIndicator.setupWithViewPager(activityGetStartedBinding.achievementsPager)
        val tabCount: Int = activityGetStartedBinding.achievementsPageIndicator.getTabCount() - 1
        for (int i = 1 i < tabCount i++) {
        val dip2px: Int = UIHelper.dip2px(getStartedActivity, 8.0f)
        val imageView: ImageView = ImageView(getStartedActivity)
        imageView.setLayoutParams(ViewGroup.LayoutParams(dip2px, dip2px))
        imageView.setImageResource(R.drawable.tab_selector)
        val tabAt: Tab = activityGetStartedBinding.achievementsPageIndicator.getTabAt(i)
        if (tabAt != null) {
        tabAt.setCustomView(imageView)
        val touchables: ArrayList = activityGetStartedBinding.achievementsPageIndicator.getTouchables()
        Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)")
        val it: Iterator = touchables.iterator()
        while (it.hasNext()) {
        ((View) it.next()).setClickable(false)
    }
    private var getStartedInteractorInput: GetStartedInteractorInput
    private var getStartedInteractorInput2: GetStartedInteractorInput
    private var getStartedInteractorInput3: GetStartedInteractorInput
    private var getStartedInteractorInput: GetStartedInteractorInput
    private var getStartedInteractorInput2: GetStartedInteractorInput
    private var getStartedInteractorInput3: GetStartedInteractorInput
    private var getStartedInteractorInput: GetStartedInteractorInput
    fun setupVideoPlayer(surfaceView: SurfaceView, videoResource: Int): Unit {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.Builder().scheme("android.resource").path(String.valueOf(videoResource)).build())
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val build: ExoPlayer = ExoPlayer.Builder(this).build()
        videoPlayer = build
        if (build != null) {
        build.setVideoSurfaceView(surfaceView)
        val exoPlayer: ExoPlayer = videoPlayer
        if (exoPlayer != null) {
        exoPlayer.setRepeatMode(1)
        val exoPlayer2: ExoPlayer = videoPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.setVolume(0.0f)
        val exoPlayer3: ExoPlayer = videoPlayer
        if (exoPlayer3 != null) {
        exoPlayer3.addListener(Player.Listener() {                 override // androidx.media3.common.Player.Listener
        void onIsPlayingChanged(boolean isPlaying) {
        GetStartedInteractorInput getStartedInteractorInput
        if (isPlaying) {
        getStartedInteractorInput = GetStartedActivity.interactor
        if (getStartedInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        getStartedInteractorInput = null
        getStartedInteractorInput.onVideoIsPlaying()
        })
        val exoPlayer4: ExoPlayer = videoPlayer
        if (exoPlayer4 != null) {
        exoPlayer4.setMediaItem(fromUri)
        val exoPlayer5: ExoPlayer = videoPlayer
        if (exoPlayer5 != null) {
        exoPlayer5.prepare()
        val exoPlayer6: ExoPlayer = videoPlayer
        if (exoPlayer6 != null) {
        exoPlayer6.play()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityGetStartedBinding: ActivityGetStartedBinding = binding
        if (activityGetStartedBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGetStartedBinding = null
        val loader: FrameLayout = activityGetStartedBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayLanguagesActivity(): Unit {
        val getStartedRouterInput: GetStartedRouterInput = router
        if (getStartedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        getStartedRouterInput = null
        getStartedRouterInput.openLanguagesActivity()
    }
    fun displayUserLoginModal(): Unit {
        val getStartedRouterInput: GetStartedRouterInput = router
        if (getStartedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        getStartedRouterInput = null
        getStartedRouterInput.openUserLoginModal()
    }
    fun displayShortOnboardingActivity(isSubscribed: Boolean, freeTrialAvailable: Boolean, freeTrialDays: Int): Unit {
        val getStartedRouterInput: GetStartedRouterInput = router
        if (getStartedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        getStartedRouterInput = null
        getStartedRouterInput.openShortOnboardingActivity(isSubscribed, freeTrialAvailable, freeTrialDays)
    }
    fun onResume(): Unit {
        super.onResume()
        val exoPlayer: ExoPlayer = videoPlayer
        if (exoPlayer != null) {
        exoPlayer.play()
    }
    fun onPause(): Unit {
        super.onPause()
        val exoPlayer: ExoPlayer = videoPlayer
        if (exoPlayer != null) {
        exoPlayer.pause()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val exoPlayer: ExoPlayer = videoPlayer
        if (exoPlayer != null) {
        exoPlayer.release()
        videoPlayer = null
    }
}
