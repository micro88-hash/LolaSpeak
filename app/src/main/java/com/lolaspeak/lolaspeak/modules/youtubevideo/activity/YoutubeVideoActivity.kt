package com.lolaspeak.lolaspeak.modules.youtubevideo.activity

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityYoutubeVideoBinding
import com.lolaspeak.lolaspeak.modules.youtubevideo.YoutubeVideoConfigurator
import com.lolaspeak.lolaspeak.modules.youtubevideo.interactor.YoutubeVideoInteractorInput
import com.lolaspeak.lolaspeak.modules.youtubevideo.router.YoutubeVideoRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView
import io.sentry.protocol.Device
class YoutubeVideoActivity : LocalizedActivity implements YoutubeVideoActivityInput {
    private var xi: ,
    private val VIDEO_ID_EXTRA: String
    private var binding: ActivityYoutubeVideoBinding
    private var closeButton: ImageButton
    private var interactor: YoutubeVideoInteractorInput
    private var router: YoutubeVideoRouterInput
    private var youTubePlayerView: YouTubePlayerView
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityYoutubeVideoBinding = ActivityYoutubeVideoBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val youtubeVideoInteractorInput: YoutubeVideoInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        YoutubeVideoConfigurator.INSTANCE.configure(this)
        configureView()
        val youtubeVideoInteractorInput2: YoutubeVideoInteractorInput = interactor
        if (youtubeVideoInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        youtubeVideoInteractorInput = youtubeVideoInteractorInput2
        youtubeVideoInteractorInput.initialize()
    }
    fun configure(interactor: YoutubeVideoInteractorInput, router: YoutubeVideoRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityYoutubeVideoBinding: ActivityYoutubeVideoBinding = binding
        val activityYoutubeVideoBinding2: ActivityYoutubeVideoBinding = null
        if (activityYoutubeVideoBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityYoutubeVideoBinding = null
        val imageButton: ImageButton = activityYoutubeVideoBinding.closeButton
        closeButton = imageButton
        Intrinsics.checkNotNull(imageButton)
        imageButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        YoutubeVideoActivity.configureView$lambda$0(YoutubeVideoActivity.this, view)
        })
        val activityYoutubeVideoBinding3: ActivityYoutubeVideoBinding = binding
        if (activityYoutubeVideoBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityYoutubeVideoBinding2 = activityYoutubeVideoBinding3
        youTubePlayerView = activityYoutubeVideoBinding2.youtubePlayerView
        val lifecycle: Lifecycle = getLifecycle()
        val youTubePlayerView: YouTubePlayerView = youTubePlayerView
        Intrinsics.checkNotNull(youTubePlayerView)
        lifecycle.addObserver(youTubePlayerView)
        updateUIByOrientation(getResources().getConfiguration().orientation)
    }
    private var youtubeVideoInteractorInput: YoutubeVideoInteractorInput
    fun updateUIByOrientation(orientation: Int): Unit {
        val windowInsetsControllerCompat: WindowInsetsControllerCompat = WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView())
        if (orientation == 1) {
        val imageButton: ImageButton = closeButton
        if (imageButton != null) {
        imageButton.setVisibility(0)
        val youTubePlayerView: YouTubePlayerView = youTubePlayerView
        if (youTubePlayerView != null) {
        youTubePlayerView.wrapContent()
        windowInsetsControllerCompat.show(WindowInsetsCompat.Type.statusBars())
        windowInsetsControllerCompat.show(WindowInsetsCompat.Type.navigationBars())
        return
        if (orientation != 2) {
        return
        val imageButton2: ImageButton = closeButton
        if (imageButton2 != null) {
        imageButton2.setVisibility(8)
        val youTubePlayerView2: YouTubePlayerView = youTubePlayerView
        if (youTubePlayerView2 != null) {
        youTubePlayerView2.matchParent()
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.statusBars())
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.navigationBars())
    }
    fun onConfigurationChanged(newConfig: Configuration): Unit {
        super.onConfigurationChanged(newConfig)
        updateUIByOrientation(newConfig.orientation)
    }
    fun close(): Unit {
        val youtubeVideoRouterInput: YoutubeVideoRouterInput = router
        if (youtubeVideoRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        youtubeVideoRouterInput = null
        youtubeVideoRouterInput.close()
    }
    fun displayVideo(videoId: String, videoCover: String): Unit {
        val activityYoutubeVideoBinding: ActivityYoutubeVideoBinding = binding
        if (activityYoutubeVideoBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityYoutubeVideoBinding = null
        val videoCoverImage: ShapeableImageView = activityYoutubeVideoBinding.videoCoverImage
        Intrinsics.checkNotNullExpressionValue(videoCoverImage, "videoCoverImage")
        DownloadImageTask.execute$default(DownloadImageTask(videoCoverImage), videoCover, false, null, 4, null)
        val youTubePlayerView: YouTubePlayerView = youTubePlayerView
        if (youTubePlayerView != null) {
        youTubePlayerView.addYouTubePlayerListener(AbstractYouTubePlayerListener() {                 override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
        void onReady(YouTubePlayer youTubePlayer) {
        youTubePlayer.loadVideo(videoId, 0.0f)
        override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
        void onStateChange(YouTubePlayer youTubePlayer, PlayerConstants.PlayerState state) {
        ActivityYoutubeVideoBinding activityYoutubeVideoBinding2
        YouTubePlayerView youTubePlayerView2
        super.onStateChange(youTubePlayer, state)
        if (state == PlayerConstants.PlayerState.PLAYING) {
        activityYoutubeVideoBinding2 = binding
        if (activityYoutubeVideoBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityYoutubeVideoBinding2 = null
        activityYoutubeVideoBinding2.loader.setVisibility(8)
        youTubePlayerView2 = youTubePlayerView
        if (youTubePlayerView2 != null) {
        youTubePlayerView2.setVisibility(0)
        })
    }
}
