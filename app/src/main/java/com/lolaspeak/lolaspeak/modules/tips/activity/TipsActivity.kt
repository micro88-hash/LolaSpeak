package com.lolaspeak.lolaspeak.modules.tips.activity

import android.animation.Animator
import android.animation.ObjectAnimator
import android.content.DialogInterface
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.text.Spannable
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.CompoundButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.FragmentActivity
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityTipsBinding
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.tips.TipsConfigurator
import com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed
import com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.ForwardToSettingsCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.permissionx.guolindev.request.ExplainScope
import com.permissionx.guolindev.request.ForwardScope
import com.skydoves.balloon.BalloonAlign
import java.io.Serializable
import java.util.Date
import java.util.List
import java.util.Locale
import java.util.UUID
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class TipsActivity {
    private var d2: ,
    private var k: ,
    private val EPISODE_ID_EXTRA: String
    private val FINISHED_TIPS_COUNT_EXTRA: String
    private val POLL_INTERVAL_MS: Long
    private val SHOW_FAVORITES_EXTRA: String
    private val SHOW_SETTINGS_EXTRA: String
    private val TAG: String
    private val TIPS_DATA_EXTRA: String
    private val TIPS_SOURCE_EXTRA: String
    private val TIP_ID_EXTRA: String
    private val TOUCH_DELAY: Int
    private val UNIT_ID_EXTRA: String
    private var binding: ActivityTipsBinding
    private var congratulateSound: MediaPlayer
    private var favoritesJustClosed: Boolean
    private var favoritesOpen: Boolean
    private val favoritesResultLauncher: ActivityResultLauncher<Intent>
    private var interactor: TipsInteractorInput
    private var lastTouchMillis: Long
    private var nextVideButtonAnimator: ObjectAnimator
    private var player: ExoPlayer
    private var router: TipsRouterInput
    private var seekByTouchingScreenSides: Boolean
    private var settingAlertDialog: AlertDialog
    private var speakAnimate: Boolean
    private var textToSpeech: TextToSpeech
    private val wordsCollectionSelectorLauncher: ActivityResultLauncher<Intent>
    private var progressUpdateHandler: Handler
    private var subtitleText: String
    fun TipsActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        TipsActivity.wordsCollectionSelectorLauncher$lambda$0(TipsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        wordsCollectionSelectorLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        TipsActivity.favoritesResultLauncher$lambda$0(TipsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        favoritesResultLauncher = registerForActivityResult2
    }
    fun getCurrentPlayerPosition(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        Intrinsics.checkNotNull(exoPlayer)
        if (exoPlayer.isPlaying()) {
        val exoPlayer2: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer2)
        if (exoPlayer2.getDuration() > 0) {
        val tipsInteractorInput: TipsInteractorInput = interactor
        if (tipsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        tipsInteractorInput = null
        val exoPlayer3: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer3)
        val currentPosition: Int = (int) exoPlayer3.getCurrentPosition()
        val exoPlayer4: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer4)
        tipsInteractorInput.setProgress(currentPosition, (int) exoPlayer4.getDuration())
        progressUpdateHandler.postDelayed(Runnable() {                         override // java.lang.Runnable
        void run() {
        TipsActivity.getCurrentPlayerPosition()
        }, POLL_INTERVAL_MS)
    }
    fun displayTipsCount(count: Int): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.progressBar.setVisibility(0)
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding3
        activityTipsBinding2.progressBar.configure(count)
    }
    fun displayProgress(idx: Int, progress: Int): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.progressBar.setProgress(idx, progress)
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding3
        activityTipsBinding2.progressBottom.setProgress(progress)
    }
    fun displayTitle(title: String): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.titleLabel.setText(title)
    }
    fun setSeekByTouchingScreenSides(enabled: Boolean): Unit {
        seekByTouchingScreenSides = enabled
    }
    fun play(): Unit {
        ExoPlayer exoPlayer
        val exoPlayer2: ExoPlayer = player
        if ((exoPlayer2 == null || !exoPlayer2.isPlaying()) && (exoPlayer = player) != null) {
        exoPlayer.play()
    }
    fun pause(): Unit {
        ExoPlayer exoPlayer
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 == null || !exoPlayer2.isPlaying() || (exoPlayer = player) == null) {
        return
        exoPlayer.pause()
    }
    fun closeModule(): Unit {
        val tipsRouterInput: TipsRouterInput = router
        if (tipsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        tipsRouterInput = null
        tipsRouterInput.closeModule()
    }
    fun displayMicButtonState(visibility: Int): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.mic.setVisibility(visibility)
    }
    fun displayRecognitionProgressState(visibility: Int): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.recognitionProgressContainer.setVisibility(visibility)
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding3
        activityTipsBinding2.micAnimationContainer.setVisibility(visibility)
    }
    fun displaySubtitleText(text: String): Unit {
        subtitleText = text
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.subtitle.setText(text)
    }
    fun displaySubtitleState(visibility: Int): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.subtitleContainer.setVisibility(visibility)
    }
    fun displayTranslationText(text: String): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.subtitleTranslation.setText(text)
    }
    fun displayTranslationState(visibility: Int): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.subtitleTranslation.setVisibility(visibility)
    }
    fun displaySubtitleStyles(color: Int, background: Int, favoritesButtonRes: Int): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.subtitleContainer.setBackgroundResource(background)
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding3 = null
        activityTipsBinding3.subtitle.setTextColor(color)
        val activityTipsBinding4: ActivityTipsBinding = binding
        if (activityTipsBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding4
        activityTipsBinding2.favoritesButton.setImageResource(favoritesButtonRes)
    }
    fun displayFavoritesButtonState(enabled: Boolean): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.favoritesButton.setEnabled(enabled)
        if (enabled) {
        return
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding3
        activityTipsBinding2.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_gray_24)
    }
    fun displayRecognitionProgress(progress: Float): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.arcProgress.setProgress(progress)
    }
    fun displayRecognitionAnimation(isHear: Boolean): Unit {
        speakAnimate = isHear
    }
    fun displayRecognitionPhrases(spannable: Spannable): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE)
    }
    fun seekVideoTo(millis: Int): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.seekTo(millis)
    }
    fun displayRateState(playbackSpeed: TipsPlaybackSpeed): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.speedButton.setText(playbackSpeed.getTextRes())
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding3
        activityTipsBinding2.speedButton.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, playbackSpeed.getIconRes(), 0)
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setPlaybackSpeed(playbackSpeed.getValue())
    }
    fun displaySettingsMenu(subtitles: Boolean, translations: Boolean, translationIsNeeded: Boolean): Unit {
        Window window
        Window window2
        Window window3
        val tipsActivity: TipsActivity = this
        val builder: Builder = AlertDialog.Builder(tipsActivity, R.style.SettingAlertDialog)
        val inflate: MenuEpisodeSettingBinding = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(tipsActivity), null, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(tipsActivity).getWidth())
        val root: ConstraintLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val constraintLayout: ConstraintLayout = root
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), ContextExtKt.getSystemInsets(tipsActivity).bottom)
        inflate.switchParentPhrases.setChecked(subtitles)
        inflate.switchTranslations.setChecked(translations)
        inflate.switchParentPhrases.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener() {             override // android.widget.CompoundButton.OnCheckedChangeListener
        void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        TipsActivity.displaySettingsMenu$lambda$0(TipsActivity.this, compoundButton, z)
        })
        inflate.switchTranslations.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener() {             override // android.widget.CompoundButton.OnCheckedChangeListener
        void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        TipsActivity.displaySettingsMenu$lambda$1(TipsActivity.this, compoundButton, z)
        })
        if (!translationIsNeeded) {
        inflate.translationContainer.setVisibility(8)
        inflate.dividerTop.setVisibility(8)
        inflate.issueContainer.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        TipsActivity.displaySettingsMenu$lambda$2(TipsActivity.this, view)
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
        try {
        val alertDialog: AlertDialog = settingAlertDialog
        if (alertDialog != null) {
        alertDialog.show()
        val alertDialog2: AlertDialog = settingAlertDialog
        if (alertDialog2 != null && (window2 = alertDialog2.getWindow()) != null) {
        window2.setGravity(80)
        val alertDialog3: AlertDialog = settingAlertDialog
        if (alertDialog3 != null && (window = alertDialog3.getWindow()) != null) {
        window.setLayout(-1, -2)
        val alertDialog4: AlertDialog = settingAlertDialog
        if (alertDialog4 != null) {
        alertDialog4.setOnCancelListener(DialogInterface.OnCancelListener() {                     override // android.content.DialogInterface.OnCancelListener
        void onCancel(DialogInterface dialogInterface) {
        TipsActivity.displaySettingsMenu$lambda$4(TipsActivity.this, dialogInterface)
        })
        } catch (WindowManager.BadTokenException unused) {
    }
    private var tipsInteractorInput: TipsInteractorInput
    private var tipsInteractorInput: TipsInteractorInput
    private var tipsInteractorInput: TipsInteractorInput
    private var tipsInteractorInput: TipsInteractorInput
    private var tipsInteractorInput2: TipsInteractorInput
    private var tipsInteractorInput3: TipsInteractorInput
    fun congratulate(): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.fire.setVisibility(0)
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding3
        val fire: ImageView = activityTipsBinding2.fire
        Intrinsics.checkNotNullExpressionValue(fire, "fire")
        ViewExtKt.performHapticFeedback(fire)
        if (congratulateSound == null) {
        congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        val mediaPlayer: MediaPlayer = congratulateSound
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.start()
        val mediaPlayer2: MediaPlayer = congratulateSound
        Intrinsics.checkNotNull(mediaPlayer2)
        mediaPlayer2.setOnCompletionListener(MediaPlayer.OnCompletionListener() {             override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer3) {
        TipsActivity.congratulate$lambda$0(TipsActivity.this, mediaPlayer3)
        })
    }
    private var activityTipsBinding: ActivityTipsBinding
    fun textToSpeech(word: String): Unit {
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.speak(word, 0, null, UUID.randomUUID().toString())
    }
    fun setTextToSpeechEnabled(value: Boolean): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.subtitle.setEnabled(value)
    }
    fun displayIssueReportModal(tipId: Int, contentType: IssueReportSource): Unit {
        val alertDialog: AlertDialog = settingAlertDialog
        if (alertDialog != null) {
        alertDialog.dismiss()
        val tipsRouterInput: TipsRouterInput = null
        settingAlertDialog = null
        val tipsRouterInput2: TipsRouterInput = router
        if (tipsRouterInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        } else {
        tipsRouterInput = tipsRouterInput2
        tipsRouterInput.openIssueReportModal(tipId, contentType)
    }
    fun displayPermissionsRequest(): Unit {
        checkPermission("android.permission.RECORD_AUDIO", Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayPermissionsRequest$lambda$0
        displayPermissionsRequest$lambda$0 = TipsActivity.displayPermissionsRequest$lambda$0(TipsActivity.this, ((Boolean) obj).booleanValue())
        return displayPermissionsRequest$lambda$0
        })
    }
    private var tipsInteractorInput: TipsInteractorInput
    private var tipsInteractorInput2: TipsInteractorInput
    private var tipsInteractorInput3: TipsInteractorInput
    fun displaySettingsButton(visible: Boolean): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.settingButton.setVisibility(visible ? 0 : 8)
    }
    fun displayFavoritesButton(visible: Boolean): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.favoritesButton.setVisibility(visible ? 0 : 8)
    }
    fun setFinishedTipsCountResult(count: Int): Unit {
        val intent: Intent = Intent()
        intent.putExtra(FINISHED_TIPS_COUNT_EXTRA, count)
        setResult(-1, intent)
    }
    fun showNextVideoModal(): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.videoSurfaceView.setAlpha(0.0f)
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding3
        activityTipsBinding2.nextVideoContainer.getRoot().setVisibility(0)
    }
    fun hideNextVideoModal(): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        activityTipsBinding.nextVideoContainer.getRoot().setVisibility(8)
    }
    fun bindNextVideoModalData(nextVideo: TipsNextVideo): Unit {
        DownloadImageTask.INSTANCE.preload(this, nextVideo.getCoverImage())
        val activityTipsBinding: ActivityTipsBinding = binding
        val activityTipsBinding2: ActivityTipsBinding = null
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        val nextVideoCoverImage: ImageView = activityTipsBinding.nextVideoContainer.nextVideoCoverImage
        Intrinsics.checkNotNullExpressionValue(nextVideoCoverImage, "nextVideoCoverImage")
        DownloadImageTask.execute$default(DownloadImageTask(nextVideoCoverImage), nextVideo.getCoverImage(), false, null, 4, null)
        val activityTipsBinding3: ActivityTipsBinding = binding
        if (activityTipsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding3 = null
        activityTipsBinding3.nextVideoContainer.nextVideoPackTitle.setText(nextVideo.getPackTitle())
        val activityTipsBinding4: ActivityTipsBinding = binding
        if (activityTipsBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding2 = activityTipsBinding4
        activityTipsBinding2.nextVideoContainer.nextVideoName.setText(nextVideo.getName())
    }
    fun startNextVideoTimer(): Unit {
        stopNextVideoTimer()
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        val ofInt: ObjectAnimator = ObjectAnimator.ofInt(activityTipsBinding.nextVideoContainer.nextVideButtonProgress, "progress", 0, 1000)
        nextVideButtonAnimator = ofInt
        if (ofInt != null) {
        ofInt.setDuration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
        val objectAnimator: ObjectAnimator = nextVideButtonAnimator
        if (objectAnimator != null) {
        objectAnimator.addListener(Animator.AnimatorListener() {                 override // android.animation.Animator.AnimatorListener
        void onAnimationCancel(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationRepeat(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationStart(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animator) {
        TipsInteractorInput tipsInteractorInput
        tipsInteractorInput = TipsActivity.interactor
        if (tipsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        tipsInteractorInput = null
        tipsInteractorInput.requestNextRecommendedVideo()
        })
        val objectAnimator2: ObjectAnimator = nextVideButtonAnimator
        if (objectAnimator2 != null) {
        objectAnimator2.start()
    }
    fun stopNextVideoTimer(): Unit {
        val objectAnimator: ObjectAnimator = nextVideButtonAnimator
        if (objectAnimator != null) {
        objectAnimator.removeAllListeners()
        val objectAnimator2: ObjectAnimator = nextVideButtonAnimator
        if (objectAnimator2 != null) {
        objectAnimator2.cancel()
        val activityTipsBinding: ActivityTipsBinding = null
        nextVideButtonAnimator = null
        val activityTipsBinding2: ActivityTipsBinding = binding
        if (activityTipsBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityTipsBinding = activityTipsBinding2
        activityTipsBinding.nextVideoContainer.nextVideButtonProgress.setProgress(0)
    }
    fun displayFavoritesScreen(phraseId: Int, phraseText: String, phraseTranslation: String, wordsAddedSource: FavoritesWordsAddedSource, tipId: Int, episodeId: Int, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val tipsRouterInput: TipsRouterInput = router
        if (tipsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        tipsRouterInput = null
        tipsRouterInput.openFavoritesScreen(favoritesResultLauncher, phraseId, phraseText, phraseTranslation, wordsAddedSource, tipId, episodeId, wordsCollectionKind, wordsUserPackId)
    }
    fun displaySlowDownTooltip(): Unit {
        val tipsActivity: TipsActivity = this
        val tipsActivity2: TipsActivity = this
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        val speedButton: TextView = activityTipsBinding.speedButton
        Intrinsics.checkNotNullExpressionValue(speedButton, "speedButton")
        ModalTextTooltip(tipsActivity, tipsActivity2, speedButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.video_hint_slow_down).setOnDismissListener(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displaySlowDownTooltip$lambda$0
        displaySlowDownTooltip$lambda$0 = TipsActivity.displaySlowDownTooltip$lambda$0(TipsActivity.this, ((Boolean) obj).booleanValue())
        return displaySlowDownTooltip$lambda$0
        }).show()
    }
    private var tipsInteractorInput: TipsInteractorInput
    fun displayWordsCollectionSelector(): Unit {
        favoritesOpen = true
        val tipsRouterInput: TipsRouterInput = router
        if (tipsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        tipsRouterInput = null
        tipsRouterInput.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }
    fun checkPermission(permission: String, result: Function1<Boolean, Unit>): Unit {
        try {
        PermissionX.init(this).permissions(permission).onExplainRequestReason(ExplainReasonCallback() {                 override // com.permissionx.guolindev.callback.ExplainReasonCallback
        void onExplainReason(ExplainScope explainScope, List list) {
        TipsActivity.checkPermission$lambda$0(TipsActivity.this, explainScope, list)
        }).onForwardToSettings(ForwardToSettingsCallback() {                 override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
        void onForwardToSettings(ForwardScope forwardScope, List list) {
        TipsActivity.checkPermission$lambda$1(TipsActivity.this, forwardScope, list)
        }).request(RequestCallback() {                 override // com.permissionx.guolindev.callback.RequestCallback
        void onResult(boolean z, List list, List list2) {
        TipsActivity.checkPermission$lambda$2(Function1.this, z, list, list2)
        })
        } catch (Exception unused) {
        result.invoke(false)
    }
    private var string: String
    private var string2: String
    private var string: String
    private var string2: String
    fun displayLoaderState(showLoader: Boolean): Unit {
        val activityTipsBinding: ActivityTipsBinding = binding
        if (activityTipsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityTipsBinding = null
        val loader: LinearLayout = activityTipsBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(showLoader ? 0 : 8)
    }
    fun onPause(): Unit {
        super.onPause()
        val tipsInteractorInput: TipsInteractorInput = interactor
        val tipsInteractorInput2: TipsInteractorInput = null
        if (tipsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        tipsInteractorInput = null
        tipsInteractorInput.requestStopNextVideoTimer()
        val tipsInteractorInput3: TipsInteractorInput = interactor
        if (tipsInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        tipsInteractorInput2 = tipsInteractorInput3
        tipsInteractorInput2.requestPause()
    }
    fun onResume(): Unit {
        super.onResume()
        if (favoritesOpen) {
        return
        val tipsInteractorInput: TipsInteractorInput = interactor
        val tipsInteractorInput2: TipsInteractorInput = null
        if (tipsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        tipsInteractorInput = null
        tipsInteractorInput.requestStartNextVideoTimer()
        if (favoritesJustClosed) {
        favoritesJustClosed = false
        val tipsInteractorInput3: TipsInteractorInput = interactor
        if (tipsInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        tipsInteractorInput2 = tipsInteractorInput3
        tipsInteractorInput2.favoritesClosed()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        val textToSpeech2: TextToSpeech = textToSpeech
        if (textToSpeech2 != null) {
        textToSpeech2.shutdown()
        textToSpeech = null
        val tipsInteractorInput: TipsInteractorInput = interactor
        if (tipsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        tipsInteractorInput = null
        tipsInteractorInput.requestPause()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        player = null
    }
    fun onFeedbackDialogDismissed(): Unit {
        val tipsInteractorInput: TipsInteractorInput = interactor
        val tipsInteractorInput2: TipsInteractorInput = null
        if (tipsInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        tipsInteractorInput = null
        tipsInteractorInput.requestPlay()
        val tipsInteractorInput3: TipsInteractorInput = interactor
        if (tipsInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        tipsInteractorInput2 = tipsInteractorInput3
        tipsInteractorInput2.requestStartNextVideoTimer()
    }
    fun displayVideo(src: String): Unit {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.parse(src))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.setPlayWhenReady(false)
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.setMediaItem(fromUri)
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.prepare()
    }
}
