package com.lolaspeak.lolaspeak.modules.review.activity

import android.content.DialogInterface
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Spannable
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.widget.CompoundButton
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.facebook.share.internal.ShareConstants
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.google.android.material.tabs.TabLayout
import com.google.firebase.messaging.Constants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityReviewBinding
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding
import com.lolaspeak.lolaspeak.databinding.TabLayoutBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.review.ReviewConfiguration
import com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractorInput
import com.lolaspeak.lolaspeak.modules.review.router.ReviewRouterInput
import java.io.File
class ReviewActivity {
    private var k: ,
    private val EPISODE_EXTRA: String
    private val EPISODE_MODE_EXTRA: String
    private var binding: ActivityReviewBinding
    private var interactor: ReviewInteractorInput
    private var mediaPlayer: MediaPlayer
    private var progressUpdateRunnable: Runnable
    private var reviewOutputFile: File
    private var router: ReviewRouterInput
    private var settingAlertDialog: AlertDialog
    private var progressUpdateHandler: Handler
    private var mainHandler: Handler
    fun onProgressChanged(p0: SeekBar, p1: Int, p2: Boolean): Unit {

    }
    fun onTabReselected(tab: Tab): Unit {

    }
    fun onTabUnselected(tab: Tab): Unit {

    }
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityReviewBinding = ActivityReviewBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val file: File = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        configureView()
        ReviewConfiguration.INSTANCE.configure(this)
        reviewOutputFile = File(getFilesDir().getAbsolutePath() + "/review_output.mp4")
        val reviewInteractorInput: ReviewInteractorInput = interactor
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        val file2: File = reviewOutputFile
        if (file2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reviewOutputFile")
        } else {
        file = file2
        val absolutePath: String = file.getAbsolutePath()
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)")
        reviewInteractorInput.initialize(absolutePath)
    }
    fun configure(interactor: ReviewInteractorInput, router: ReviewRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityReviewBinding: ActivityReviewBinding = binding
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        activityReviewBinding.progressLoaderAnimation.setAnimation("logo-loader.json")
        activityReviewBinding.progressLoaderAnimation.setRepeatMode(1)
        activityReviewBinding.progressLoaderAnimation.setRepeatCount(-1)
        activityReviewBinding.progressLoaderAnimation.playAnimation()
        setActiveTabItem(false, true)
        activityReviewBinding.videoView.setOnPreparedListener(this)
        activityReviewBinding.videoView.setOnCompletionListener(this)
        activityReviewBinding.videoView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.configureView$lambda$0$0(ReviewActivity.this, view)
        })
        activityReviewBinding.tabLayout.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this)
        activityReviewBinding.seekBar.setOnSeekBarChangeListener(this)
        activityReviewBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.configureView$lambda$0$1(ReviewActivity.this, view)
        })
        activityReviewBinding.settingButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.configureView$lambda$0$2(ReviewActivity.this, view)
        })
        activityReviewBinding.playButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.configureView$lambda$0$3(ReviewActivity.this, view)
        })
        activityReviewBinding.playAgainButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.configureView$lambda$0$4(ReviewActivity.this, view)
        })
        activityReviewBinding.forward.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.configureView$lambda$0$5(ReviewActivity.this, view)
        })
        activityReviewBinding.backward.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.configureView$lambda$0$6(ReviewActivity.this, view)
        })
        progressUpdateRunnable = Runnable() {             override // java.lang.Runnable
        void run() {
        ReviewActivity.configureView$lambda$1(ReviewActivity.this)
        }
    }
    private var mediaPlayer: MediaPlayer
    private var reviewInteractorInput: ReviewInteractorInput
    private var reviewInteractorInput2: ReviewInteractorInput
    private var reviewInteractorInput3: ReviewInteractorInput
    private var reviewInteractorInput: ReviewInteractorInput
    private var reviewInteractorInput: ReviewInteractorInput
    private var reviewInteractorInput: ReviewInteractorInput
    private var reviewInteractorInput: ReviewInteractorInput
    private var mediaPlayer: MediaPlayer
    private var reviewInteractorInput: ReviewInteractorInput
    private var mediaPlayer: MediaPlayer
    private var reviewInteractorInput: ReviewInteractorInput
    private var r1: MediaPlayer
    fun displayLoadingProgress(progress: Int, label: String, description: String): Unit {
        mainHandler.post(Runnable() {             override // java.lang.Runnable
        void run() {
        ReviewActivity.displayLoadingProgress$lambda$0(ReviewActivity.this, progress, label, description)
        })
    }
    private var activityReviewBinding: ActivityReviewBinding
    private var progressLoaderContainer: RelativeLayout
    fun displayVideo(uri: Uri, isNative: Boolean): Unit {
        val mediaPlayer: MediaPlayer = mediaPlayer
        if (mediaPlayer != null) {
        mediaPlayer.stop()
        val activityReviewBinding: ActivityReviewBinding = null
        mediaPlayer = null
        val activityReviewBinding2: ActivityReviewBinding = binding
        if (activityReviewBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding2 = null
        activityReviewBinding2.loader.setVisibility(8)
        try {
        val activityReviewBinding3: ActivityReviewBinding = binding
        if (activityReviewBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityReviewBinding = activityReviewBinding3
        activityReviewBinding.videoView.setVideoURI(uri)
        } catch (Exception unused) {
        setActiveTabItem(isNative, false)
    }
    fun play(): Unit {
        val runnable: Runnable = progressUpdateRunnable
        if (runnable != null) {
        progressUpdateHandler.post(runnable)
        val activityReviewBinding: ActivityReviewBinding = binding
        val activityReviewBinding2: ActivityReviewBinding = null
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        activityReviewBinding.videoView.start()
        val activityReviewBinding3: ActivityReviewBinding = binding
        if (activityReviewBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding3 = null
        activityReviewBinding3.playButton.setVisibility(8)
        val activityReviewBinding4: ActivityReviewBinding = binding
        if (activityReviewBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding4 = null
        val playAgainContainer: LinearLayout = activityReviewBinding4.playAgainContainer
        Intrinsics.checkNotNullExpressionValue(playAgainContainer, "playAgainContainer")
        if (playAgainContainer.getVisibility() == 0) {
        val activityReviewBinding5: ActivityReviewBinding = binding
        if (activityReviewBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityReviewBinding2 = activityReviewBinding5
        activityReviewBinding2.playAgainContainer.setVisibility(8)
    }
    fun pause(): Unit {
        val runnable: Runnable = progressUpdateRunnable
        if (runnable != null) {
        progressUpdateHandler.removeCallbacks(runnable)
        val activityReviewBinding: ActivityReviewBinding = binding
        val activityReviewBinding2: ActivityReviewBinding = null
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        activityReviewBinding.videoView.pause()
        val activityReviewBinding3: ActivityReviewBinding = binding
        if (activityReviewBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding3 = null
        activityReviewBinding3.playButton.setVisibility(0)
        val activityReviewBinding4: ActivityReviewBinding = binding
        if (activityReviewBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding4 = null
        val playAgainContainer: LinearLayout = activityReviewBinding4.playAgainContainer
        Intrinsics.checkNotNullExpressionValue(playAgainContainer, "playAgainContainer")
        if (playAgainContainer.getVisibility() == 0) {
        val activityReviewBinding5: ActivityReviewBinding = binding
        if (activityReviewBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityReviewBinding2 = activityReviewBinding5
        activityReviewBinding2.playAgainContainer.setVisibility(8)
    }
    fun close(): Unit {
        val reviewRouterInput: ReviewRouterInput = router
        if (reviewRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        reviewRouterInput = null
        reviewRouterInput.close()
    }
    fun seekTo(millis: Int): Unit {
        val reviewInteractorInput: ReviewInteractorInput = interactor
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        reviewInteractorInput.requestPause()
        val mediaPlayer: MediaPlayer = mediaPlayer
        if (mediaPlayer != null) {
        mediaPlayer.seekTo(millis)
    }
    fun displayProgress(progress: Int): Unit {
        val activityReviewBinding: ActivityReviewBinding = binding
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        activityReviewBinding.seekBar.setProgress(progress)
    }
    fun displaySettingMenu(active: Boolean, translation: Boolean, parentPhrases: Boolean, translationIsNeeded: Boolean): Unit {
        if (active) {
        showSettingDialog(translation, parentPhrases, translationIsNeeded)
        return
        val alertDialog: AlertDialog = settingAlertDialog
        if (alertDialog != null) {
        if (alertDialog != null) {
        alertDialog.dismiss()
        settingAlertDialog = null
    }
    fun displaySubtitles(subtitles: Subtitles): Unit {
        val activityReviewBinding: ActivityReviewBinding = binding
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        activityReviewBinding.subtitle.setText(subtitles.original)
        activityReviewBinding.subtitleTranslation.setText(subtitles.translation)
        val original: String = subtitles.original
        Intrinsics.checkNotNullExpressionValue(original, "original")
        if (original.length() == 0) {
        activityReviewBinding.subtitle.setVisibility(8)
        } else {
        activityReviewBinding.subtitle.setVisibility(0)
        val translation: String = subtitles.translation
        Intrinsics.checkNotNullExpressionValue(translation, "translation")
        if (translation.length() == 0) {
        activityReviewBinding.subtitleTranslation.setVisibility(8)
        } else {
        activityReviewBinding.subtitleTranslation.setVisibility(0)
    }
    fun displayRecognitionPhrase(spannable: Spannable): Unit {
        val activityReviewBinding: ActivityReviewBinding = binding
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        activityReviewBinding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE)
    }
    fun displayIssueReportModal(episodeId: Int): Unit {
        val reviewRouterInput: ReviewRouterInput = router
        if (reviewRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        reviewRouterInput = null
        reviewRouterInput.openIssueReportModal(episodeId)
    }
    fun onPrepared(mp: MediaPlayer): Unit {
        if (mp == null) {
        return
        mediaPlayer = mp
        Intrinsics.checkNotNull(mp)
        mp.setOnSeekCompleteListener(this)
        val mediaPlayer: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        val videoWidth: Float = mediaPlayer.getVideoWidth()
        Intrinsics.checkNotNull(mediaPlayer)
        val videoHeight: Float = videoWidth / r0.getVideoHeight()
        val activityReviewBinding: ActivityReviewBinding = binding
        val reviewInteractorInput: ReviewInteractorInput = null
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        val width: Float = activityReviewBinding.videoView.getWidth()
        val activityReviewBinding2: ActivityReviewBinding = binding
        if (activityReviewBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding2 = null
        val height: Float = videoHeight / (width / activityReviewBinding2.videoView.getHeight())
        if (height >= 1.0f) {
        val activityReviewBinding3: ActivityReviewBinding = binding
        if (activityReviewBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding3 = null
        activityReviewBinding3.videoView.setScaleX(height)
        } else {
        val activityReviewBinding4: ActivityReviewBinding = binding
        if (activityReviewBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding4 = null
        activityReviewBinding4.videoView.setScaleY(1.0f / height)
        val reviewInteractorInput2: ReviewInteractorInput = interactor
        if (reviewInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        reviewInteractorInput = reviewInteractorInput2
        reviewInteractorInput.requestPlay()
    }
    fun onCompletion(mp: MediaPlayer): Unit {
        val reviewInteractorInput: ReviewInteractorInput = interactor
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        reviewInteractorInput.notifyVideoFinished()
    }
    fun onSeekComplete(mp: MediaPlayer): Unit {
        val reviewInteractorInput: ReviewInteractorInput = interactor
        val reviewInteractorInput2: ReviewInteractorInput = null
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        reviewInteractorInput.notifySeekingWasCompleted()
        val reviewInteractorInput3: ReviewInteractorInput = interactor
        if (reviewInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        reviewInteractorInput2 = reviewInteractorInput3
        reviewInteractorInput2.requestPlay()
    }
    fun onTabSelected(tab: Tab): Unit {
        val reviewInteractorInput: ReviewInteractorInput = interactor
        val activityReviewBinding: ActivityReviewBinding = null
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        val activityReviewBinding2: ActivityReviewBinding = binding
        if (activityReviewBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityReviewBinding = activityReviewBinding2
        reviewInteractorInput.requestToChangeVideo(Intrinsics.areEqual(tab, activityReviewBinding.tabLayout.getTabAt(1)))
    }
    fun onStartTrackingTouch(p0: SeekBar): Unit {
        val reviewInteractorInput: ReviewInteractorInput = interactor
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        reviewInteractorInput.requestPause()
    }
    fun onStopTrackingTouch(p0: SeekBar): Unit {
        val mediaPlayer: MediaPlayer = mediaPlayer
        if (mediaPlayer == null) {
        return
        try {
        val reviewInteractorInput: ReviewInteractorInput = interactor
        val activityReviewBinding: ActivityReviewBinding = null
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        val activityReviewBinding2: ActivityReviewBinding = binding
        if (activityReviewBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityReviewBinding = activityReviewBinding2
        reviewInteractorInput.requestSeekTo(activityReviewBinding.seekBar.getProgress() / 1000, mediaPlayer.getDuration())
        } catch (Exception unused) {
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val reviewInteractorInput: ReviewInteractorInput = interactor
        val file: File = null
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        reviewInteractorInput.requestPause()
        mediaPlayer = null
        try {
        val file2: File = reviewOutputFile
        if (file2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("reviewOutputFile")
        } else {
        file = file2
        file.delete()
        } catch (Exception unused) {
    }
    fun onPause(): Unit {
        super.onPause()
        val reviewInteractorInput: ReviewInteractorInput = interactor
        if (reviewInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        reviewInteractorInput = null
        reviewInteractorInput.requestPause()
    }
    fun setActiveTabItem(isNativeSpeaker: Boolean, needInitializeText: Boolean): Unit {
        val activityReviewBinding: ActivityReviewBinding = binding
        val activityReviewBinding2: ActivityReviewBinding = null
        if (activityReviewBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityReviewBinding = null
        val tabAt: Tab = activityReviewBinding.tabLayout.getTabAt(0)
        Intrinsics.checkNotNull(tabAt)
        val customView: View = tabAt.getCustomView()
        Intrinsics.checkNotNull(customView)
        val bind: TabLayoutBinding = TabLayoutBinding.bind(customView)
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)")
        val activityReviewBinding3: ActivityReviewBinding = binding
        if (activityReviewBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityReviewBinding2 = activityReviewBinding3
        val tabAt2: Tab = activityReviewBinding2.tabLayout.getTabAt(1)
        Intrinsics.checkNotNull(tabAt2)
        val customView2: View = tabAt2.getCustomView()
        Intrinsics.checkNotNull(customView2)
        val bind2: TabLayoutBinding = TabLayoutBinding.bind(customView2)
        Intrinsics.checkNotNullExpressionValue(bind2, "bind(...)")
        if (needInitializeText) {
        bind2.label.setText(getResources().getString(R.string.screen_practice_review_voice_actor))
        bind.label.setText(getResources().getString(R.string.screen_practice_review_voice_my))
        if (isNativeSpeaker) {
        bind.container.setBackgroundResource(R.drawable.change_speeker_left)
        bind2.container.setBackgroundResource(R.drawable.change_speeker_right_active)
        bind.label.setTextColor(getResources().getColor(R.color.text_label01))
        bind2.label.setTextColor(getResources().getColor(R.color.text_label07))
        return
        bind.container.setBackgroundResource(R.drawable.change_speeker_left_active)
        bind2.container.setBackgroundResource(R.drawable.change_speeker_right)
        bind.label.setTextColor(getResources().getColor(R.color.text_label07))
        bind2.label.setTextColor(getResources().getColor(R.color.text_label01))
    }
    fun showSettingDialog(translation: Boolean, parentPhrases: Boolean, translationIsNeeded: Boolean): Unit {
        Window window
        Window window2
        Window window3
        val reviewActivity: ReviewActivity = this
        val builder: Builder = AlertDialog.Builder(reviewActivity, R.style.SettingAlertDialog)
        val inflate: MenuEpisodeSettingBinding = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(reviewActivity), null, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(reviewActivity).getWidth())
        val root: ConstraintLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val constraintLayout: ConstraintLayout = root
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), ContextExtKt.getSystemInsets(reviewActivity).bottom)
        inflate.switchParentPhrases.setChecked(parentPhrases)
        inflate.switchTranslations.setChecked(translation)
        inflate.switchParentPhrases.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener() {             override // android.widget.CompoundButton.OnCheckedChangeListener
        void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        ReviewActivity.showSettingDialog$lambda$0(ReviewActivity.this, compoundButton, z)
        })
        inflate.switchTranslations.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener() {             override // android.widget.CompoundButton.OnCheckedChangeListener
        void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        ReviewActivity.showSettingDialog$lambda$1(ReviewActivity.this, compoundButton, z)
        })
        if (!translationIsNeeded) {
        inflate.translationContainer.setVisibility(8)
        inflate.dividerTop.setVisibility(8)
        inflate.issueContainer.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReviewActivity.showSettingDialog$lambda$2(ReviewActivity.this, view)
        })
        builder.setView(inflate.getRoot())
        val create: AlertDialog = builder.create()
        settingAlertDialog = create
        if (create != null && (window3 = create.getWindow()) != null) {
        WindowCompat.enableEdgeToEdge(window3)
        val insetsController: WindowInsetsControllerCompat = WindowCompat.getInsetsController(window3, window3.getDecorView())
        insetsController.setAppearanceLightStatusBars(false)
        insetsController.setAppearanceLightNavigationBars(false)
        window3.setNavigationBarContrastEnforced(false)
        val alertDialog: AlertDialog = settingAlertDialog
        Intrinsics.checkNotNull(alertDialog)
        alertDialog.setOnDismissListener(DialogInterface.OnDismissListener() {             override // android.content.DialogInterface.OnDismissListener
        void onDismiss(DialogInterface dialogInterface) {
        ReviewActivity.showSettingDialog$lambda$4(ReviewActivity.this, dialogInterface)
        })
        val alertDialog2: AlertDialog = settingAlertDialog
        if (alertDialog2 != null) {
        alertDialog2.show()
        val alertDialog3: AlertDialog = settingAlertDialog
        if (alertDialog3 != null && (window2 = alertDialog3.getWindow()) != null) {
        window2.setGravity(80)
        val alertDialog4: AlertDialog = settingAlertDialog
        if (alertDialog4 == null || (window = alertDialog4.getWindow()) == null) {
        return
        window.setLayout(-1, -2)
    }
    private var reviewInteractorInput: ReviewInteractorInput
    private var reviewInteractorInput: ReviewInteractorInput
    private var reviewInteractorInput: ReviewInteractorInput
    private var reviewInteractorInput: ReviewInteractorInput
}
