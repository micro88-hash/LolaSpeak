package com.lolaspeak.lolaspeak.modules.practice.activity

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.animation.Animator
import android.animation.ValueAnimator
import android.content.Intent
import android.graphics.BlurMaskFilter
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.speech.tts.TextToSpeech
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.text.style.MaskFilterSpan
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.view.animation.AccelerateInterpolator
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import com.airbnb.lottie.LottieDrawable
import com.bumptech.glide.Glide
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.ModeChooserComponent
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent
import com.lolaspeak.lolaspeak.databinding.ActivityPracticeBinding
import com.lolaspeak.lolaspeak.databinding.MenuCloseDialogBinding
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding
import com.lolaspeak.lolaspeak.extensions.getFullScreenSize
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.gone
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.visible
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.WizardAnimationListener
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.practice.PracticeConfiguration
import com.lolaspeak.lolaspeak.modules.practice.interactor.PracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.router.PracticeRouterInput
import com.lolaspeak.lolaspeak.modules.practice.services.AudioService
import com.lolaspeak.lolaspeak.modules.practice.services.AudioServiceInput
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.modules.practice.services.TitleState
import com.lolaspeak.lolaspeak.modules.practice.services.UIService
import com.lolaspeak.lolaspeak.modules.practice.services.UIServiceInput
import com.lolaspeak.lolaspeak.modules.reward.activity.RewardActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import com.lolaspeak.lolaspeak.services.obb.EpisodeMedia
import com.skydoves.balloon.BalloonAlign
import java.util.Locale
import java.util.UUID
import kotlin.math.max
import rm.com.audiowave.OnProgressListener

class PracticeActivity : LocalizedActivity(), PracticeActivityInput,
    MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener,
    MediaPlayer.OnCompletionListener, MediaPlayer.OnInfoListener {

    private var audioService: AudioServiceInput? = null
    private lateinit var binding: ActivityPracticeBinding
    private var blurAnimator: ValueAnimator? = null
    private var closeAlertDialog: AlertDialog? = null
    private var congratulateSound: MediaPlayer? = null
    private var destroyed = false
    private var favoritesJustClosed = false
    private var favoritesOpen = false
    private var interactor: PracticeInteractorInput? = null
    private var lastText = ""
    private var mediaPlayer: MediaPlayer? = null
    private var progressUpdateHandler = Handler()
    private val progressUpdateInterval = 40
    private var progressUpdateRunnable: Runnable? = null
    private var rate = 1.0f
    private var readyToPlay = false
    private var router: PracticeRouterInput? = null
    private var settingAlertDialog: AlertDialog? = null
    private var speakAnimate = false
    private var textToSpeech: TextToSpeech? = null
    private lateinit var uiService: UIServiceInput

    private val rewardResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data
            if (result.resultCode == RESULT_OK && data != null) {
                if (data.getBooleanExtra(RewardActivity.TRY_AGAIN_EXTRA, false)) {
                    interactor!!.requestRepeat()
                } else {
                    interactor!!.backToEpisodeInfo()
                }
            } else {
                interactor!!.backToEpisodeInfo()
            }
        }

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data
            if (result.resultCode == RESULT_OK && data != null) {
                val packId = data.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val collectionKind =
                    data.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA) as WordsCollectionKind?
                if (collectionKind != null) {
                    interactor!!.requestAddToFavorites(collectionKind, packId)
                }
            } else {
                favoritesJustClosed = true
                favoritesOpen = false
            }
        }

    private val favoritesResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            favoritesJustClosed = true
            favoritesOpen = false
        }

    override fun onError(mp: MediaPlayer?, what: Int, extra: Int): Boolean = false

    override fun onInfo(mp: MediaPlayer?, what: Int, extra: Int): Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPracticeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        PracticeConfiguration.configure(this)
        configureView()
        interactor!!.initialize()
    }

    fun configure(interactor: PracticeInteractorInput, router: PracticeRouterInput) {
        if (this.interactor == null) {
            this.interactor = interactor
        }
        if (this.router == null) {
            this.router = router
        }
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, insets ->
            val systemInsets = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            updateTopMargin(binding.settingButton, systemInsets.top + UIHelper.dip2px(this, 24f))
            updateTopMargin(binding.closeButton, systemInsets.top + UIHelper.dip2px(this, 24f))
            updateTopMargin(binding.wizardClose, systemInsets.top + UIHelper.dip2px(this, 24f))
            updateBottomMargin(binding.rewindBack, systemInsets.bottom + UIHelper.dip2px(this, 8f))
            updateBottomMargin(binding.rewindForward, systemInsets.bottom + UIHelper.dip2px(this, 8f))
            updateBottomMargin(
                binding.pressToSpeakWizardAnimation,
                systemInsets.bottom + UIHelper.dip2px(this, 110f)
            )
            updateBottomMargin(binding.wizardSpeed, systemInsets.bottom + UIHelper.dip2px(this, 60f))
            binding.modeChooser.setPaddingBottom(systemInsets.bottom)
            insets
        }

        progressUpdateHandler = Handler(Looper.getMainLooper())
        textToSpeech = TextToSpeech(this) { status ->
            if (status != TextToSpeech.ERROR) {
                textToSpeech?.language = Locale.US
            }
        }

        binding.favoritesButton.setOnClickListener {
            interactor!!.requestWordsCollectionSelector()
        }
        binding.subtitleView.setWordClickListener { word, _ ->
            interactor!!.onWordClicked(word)
        }
        binding.modeChooserButton.setOnClickListener {
            interactor!!.requestPause()
            binding.modeChooser.visibility = View.VISIBLE
            interactor!!.notifyModeSettingOpened()
        }

        binding.audioWavePlayAnimation.setDbAnimation("playbutton.json")
        binding.audioWavePlayAnimation.repeatMode = LottieDrawable.RESTART
        binding.audioWavePlayAnimation.repeatCount = LottieDrawable.INFINITE
        binding.audioWavePlayAnimation.playAnimation()

        uiService = UIService(binding)
        setPlayerListeners()
        configureVideo()
        setModeButtonsListeners()
        animationScaleUp()

        binding.micAnimation.setDbAnimation("DancingDots.json")
        binding.micAnimation.repeatMode = LottieDrawable.RESTART
        binding.micAnimation.repeatCount = LottieDrawable.INFINITE
        binding.micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationStart(animation: Animator) {}
            override fun onAnimationEnd(animation: Animator) {}
            override fun onAnimationCancel(animation: Animator) {}
            override fun onAnimationRepeat(animation: Animator) {
                if (speakAnimate) {
                    binding.micAnimation.setDbAnimation("Amplitude.json")
                } else {
                    binding.micAnimation.setDbAnimation("DancingDots.json")
                }
                binding.micAnimation.playAnimation()
            }
        })
        binding.micAnimation.playAnimation()

        binding.pressToSpeakWizardText.text =
            resources.getString(R.string.wizard_practice_press_and_speak, "Hey!")
        binding.subtitlesSettingsWizardAnimation.addAnimatorListener(
            WizardAnimationListener(binding.subtitlesSettingsWizardText)
        )

        binding.audioWaveIndicator.onProgressListener = object : OnProgressListener {
            override fun onProgressChanged(progress: Float, byUser: Boolean) {}
            override fun onStartTracking(progress: Float) {}
            override fun onStopTracking(progress: Float) {
                audioService!!.seekToPercent(progress)
            }
        }

        binding.playAudioButton.setOnClickListener {
            val service = audioService
            if (service != null && !service.isPlaying()) {
                interactor!!.requestPlayAudio()
            }
        }
        binding.audioWavePlayAnimation.setOnClickListener {
            val service = audioService
            if (service != null) {
                if (service.isPlaying()) {
                    interactor!!.requestPauseAudio()
                } else {
                    interactor!!.requestPlayAudio()
                }
            }
        }
        binding.audioWaveButton.setOnClickListener {
            val service = audioService
            if (service != null) {
                if (service.isPlaying()) {
                    interactor!!.requestPauseAudio()
                } else {
                    interactor!!.requestPlayAudio()
                }
            }
        }
        binding.videoView.setOnClickListener {
            if (binding.videoView.isPlaying) {
                interactor!!.requestPause()
            } else {
                interactor!!.requestPlay()
            }
        }
        binding.micButton.setOnClickListener {
            val service = audioService
            if (service != null && service.isPlaying()) {
                interactor!!.requestPauseAudio()
            }
            binding.micButton.performHapticFeedback()
            interactor!!.requestRecognition()
        }
        binding.rewindBack.setOnClickListener { interactor!!.requestRewindBackward() }
        binding.rewindForward.setOnClickListener { interactor!!.requestRewindForward() }
        binding.speedButton.setOnClickListener { interactor!!.requestUpdateSpeed() }
        binding.settingButton.setOnClickListener { interactor!!.requestToggleSettingMenu() }
        binding.closeButton.setOnClickListener { interactor!!.requestToggleCloseMenu() }
        binding.subtitleView.setShadowLayer(20f, 0f, 0f, 0)
        binding.wizardClose.setOnClickListener { interactor!!.requestWizardClose() }
        binding.wizardSpeed.setOnClickListener { interactor!!.requestWizardSlowSpeed() }
        Glide.with(this).asGif().load(R.drawable.fire_animation).into(binding.fire)
    }

    private fun updateTopMargin(view: View, margin: Int) {
        val params = view.layoutParams as ConstraintLayout.LayoutParams
        params.topMargin = margin
        view.layoutParams = params
    }

    private fun updateBottomMargin(view: View, margin: Int) {
        val params = view.layoutParams as ConstraintLayout.LayoutParams
        params.bottomMargin = margin
        view.layoutParams = params
    }

    override fun textToSpeech(text: String) {
        val tts = textToSpeech
        if (tts != null) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
        }
    }

    override fun setTextToSpeechEnabled(enabled: Boolean) {
        binding.subtitleView.isEnabled = enabled
    }

    private fun destroyAudio() {
        val service = audioService ?: return
        binding.audioWaveButton.visibility = View.GONE
        binding.audioWavePlayAnimation.visibility = View.VISIBLE
        service.stop()
    }

    private fun setPlayerListeners() {
        binding.videoView.setOnErrorListener(this)
        binding.videoView.setOnPreparedListener(this)
        binding.videoView.setOnCompletionListener(this)
        binding.videoView.setOnInfoListener(this)
    }

    private fun configureVideo() {
        progressUpdateRunnable = Runnable {
            if (destroyed) {
                progressUpdateHandler.removeCallbacks(progressUpdateRunnable!!)
                return@Runnable
            }
            if (binding.videoView.isPlaying) {
                interactor!!.setVideoProgress(binding.videoView.currentPosition)
            }
            progressUpdateHandler.postDelayed(progressUpdateRunnable!!, progressUpdateInterval.toLong())
        }
    }

    private fun play() {
        if (binding.videoView.isPlaying) {
            return
        }
        Thread {
            try {
                val playbackParams = mediaPlayer!!.playbackParams
                playbackParams.speed = rate
                progressUpdateHandler.post {
                    try {
                        mediaPlayer!!.playbackParams = playbackParams
                    } catch (_: Exception) {
                    }
                    progressUpdateHandler.post(progressUpdateRunnable!!)
                }
            } catch (_: Exception) {
            }
        }.start()
    }

    private fun pause() {
        if (!binding.videoView.isPlaying) {
            progressUpdateHandler.removeCallbacks(progressUpdateRunnable!!)
            return
        }
        binding.videoView.pause()
        progressUpdateHandler.removeCallbacks(progressUpdateRunnable!!)
    }

    private fun setModeButtonsListeners() {
        binding.modeChooser.setCallback(object : ModeChooserComponent.Callback {
            override fun onShuffleModeChanged(checked: Boolean) {
                if (checked) {
                    binding.modeChooserButton.setImageResource(R.drawable.ic_shuffle_dialog)
                }
                interactor!!.toggleShuffleMode()
            }

            override fun onCurrentModeChanged(index: Int) {
                when (PracticeMode.getItem(index)) {
                    PracticeMode.READ_SPEAK ->
                        binding.modeChooserButton.setImageResource(R.drawable.ic_read_speak)
                    PracticeMode.LISTEN_SPEAK ->
                        binding.modeChooserButton.setImageResource(R.drawable.ic_listen_speak)
                    PracticeMode.HIDDEN_WORDS ->
                        binding.modeChooserButton.setImageResource(R.drawable.ic_hidden_words)
                }
                interactor!!.setPracticeMode(PracticeMode.getItem(index))
            }

            override fun onCloseRequested() {
                binding.modeChooser.visibility = View.GONE
                interactor!!.requestPlay()
            }
        })
    }

    private fun animationScaleUp() {
        binding.micButton.animate()
            .scaleX(0.84f)
            .scaleY(0.84f)
            .setDuration(1000L)
            .withEndAction { animationScaleDown() }
    }

    private fun animationScaleDown() {
        binding.micButton.animate()
            .scaleX(1.0f)
            .scaleY(1.0f)
            .setDuration(1000L)
            .withEndAction {
                if (binding.micButton.visibility == View.VISIBLE) {
                    animationScaleUp()
                }
            }
    }

    private fun setPlayerRate(newRate: Float) {
        rate = newRate
        val player = mediaPlayer ?: return
        try {
            if (player.isPlaying) {
                Thread {
                    try {
                        val playbackParams = mediaPlayer!!.playbackParams
                        playbackParams.speed = newRate
                        progressUpdateHandler.post {
                            try {
                                mediaPlayer!!.playbackParams = playbackParams
                            } catch (_: Exception) {
                            }
                        }
                    } catch (_: Exception) {
                    }
                }.start()
            }
        } catch (_: Exception) {
        }
    }

    private fun stopBlurAnimation() {
        blurAnimator?.cancel()
        binding.subtitleView.text = binding.subtitleView.text.toString()
    }

    private fun setHiddenWords(indices: List<WordIndex>) {
        stopBlurAnimation()
        val animator = ValueAnimator.ofFloat(0f, 15f)
        blurAnimator = animator
        animator.interpolator = AccelerateInterpolator()
        animator.repeatCount = ValueAnimator.INFINITE
        animator.repeatMode = ValueAnimator.REVERSE
        animator.duration = 1000L
        animator.addUpdateListener { valueAnimator ->
            val blurRadius = valueAnimator.animatedValue as Float
            if (blurRadius <= 0f) {
                binding.subtitleView.text = binding.subtitleView.text.toString()
                return@addUpdateListener
            }
            val blur = BlurMaskFilter(blurRadius, BlurMaskFilter.Blur.NORMAL)
            val spannable = SpannableString(lastText)
            for (wordIndex in indices) {
                if (wordIndex.end > lastText.length) {
                    return@addUpdateListener
                }
                spannable.setSpan(
                    MaskFilterSpan(blur),
                    wordIndex.start,
                    wordIndex.end,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                )
                spannable.setSpan(
                    ForegroundColorSpan(
                        ContextCompat.getColor(this@PracticeActivity, R.color.m_subtitles_black_blur)
                    ),
                    wordIndex.start,
                    wordIndex.end,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
            binding.subtitleView.setText(spannable, TextView.BufferType.SPANNABLE)
        }
        animator.start()
    }

    private fun showCloseDialog() {
        val builder = AlertDialog.Builder(this, R.style.FullscreenDialogBlack)
        val dialogBinding = MenuCloseDialogBinding.inflate(
            LayoutInflater.from(binding.videoView.context),
            null,
            false
        )
        val fullScreenSize = getFullScreenSize()
        val systemInsets = getSystemInsets()
        dialogBinding.root.minimumWidth = fullScreenSize.width
        dialogBinding.root.minimumHeight = fullScreenSize.height
        dialogBinding.root.setPadding(0, systemInsets.top, 0, systemInsets.bottom)
        dialogBinding.dismissCloseMenuButton.setOnClickListener {
            interactor!!.requestToggleCloseMenu()
        }
        dialogBinding.buttonDismiss.setOnClickListener {
            interactor!!.requestToggleCloseMenu()
        }
        dialogBinding.leavingEpisode.setOnClickListener {
            interactor!!.requestLeavingEpisode()
        }
        dialogBinding.leavingEpisode.background =
            BackgroundFactory.primaryButton(this, 24f, 1f)
        builder.setView(dialogBinding.root)
        val dialog = builder.create()
        closeAlertDialog = dialog
        val window = dialog.window
        if (window != null) {
            WindowCompat.enableEdgeToEdge(window)
            val insetsController = WindowCompat.getInsetsController(window, window.decorView)
            insetsController.isAppearanceLightStatusBars = false
            insetsController.isAppearanceLightNavigationBars = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
        }
        try {
            closeAlertDialog!!.show()
        } catch (_: WindowManager.BadTokenException) {
        }
    }

    private fun showSettingDialog(
        translationsVisible: Boolean,
        phrasesVisible: Boolean,
        showTranslations: Boolean
    ) {
        val builder = AlertDialog.Builder(this, R.style.SettingAlertDialog)
        val dialogBinding = MenuEpisodeSettingBinding.inflate(
            LayoutInflater.from(binding.videoView.context),
            null,
            false
        )
        val fullScreenSize = getFullScreenSize()
        val systemInsets = getSystemInsets()
        dialogBinding.root.minimumWidth = fullScreenSize.width
        dialogBinding.root.setPadding(0, 0, 0, systemInsets.bottom)
        dialogBinding.switchParentPhrases.isChecked = phrasesVisible
        dialogBinding.switchTranslations.isChecked = translationsVisible
        dialogBinding.switchParentPhrases.setOnCheckedChangeListener { _, checked ->
            interactor!!.switchPhrases(checked)
        }
        dialogBinding.switchTranslations.setOnCheckedChangeListener { _, checked ->
            interactor!!.switchTranslations(checked)
        }
        if (!showTranslations) {
            dialogBinding.translationContainer.visibility = View.GONE
            dialogBinding.dividerTop.visibility = View.GONE
        }
        dialogBinding.issueContainer.setOnClickListener {
            interactor!!.reportIssue()
        }
        builder.setView(dialogBinding.root)
        val dialog = builder.create()
        settingAlertDialog = dialog
        val window = dialog.window
        if (window != null) {
            WindowCompat.enableEdgeToEdge(window)
            val insetsController = WindowCompat.getInsetsController(window, window.decorView)
            insetsController.isAppearanceLightStatusBars = false
            insetsController.isAppearanceLightNavigationBars = false
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                window.isNavigationBarContrastEnforced = false
            }
        }
        settingAlertDialog!!.setOnDismissListener {
            interactor!!.notifySettingMenuDismissed()
        }
        try {
            settingAlertDialog!!.show()
            settingAlertDialog!!.window!!.setGravity(Gravity.BOTTOM)
            settingAlertDialog!!.window!!.setLayout(
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.WRAP_CONTENT
            )
        } catch (_: WindowManager.BadTokenException) {
        }
    }

    private fun showPermissionsAlertDialog() {
        val builder = AlertDialog.Builder(this, R.style.Dialog)
        builder.setMessage(resources.getString(R.string.screen_onboarding_permissions_alert_message))
            .setTitle(R.string.screen_onboarding_permissions_alert_title_android)
            .setCancelable(false)
            .setPositiveButton(R.string.screen_setting_title) { _, _ ->
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                intent.data = Uri.fromParts("package", packageName, null)
                startActivity(intent)
                interactor!!.requestLeavingEpisode()
            }
            .setNegativeButton(R.string.common_cancel) { _, _ ->
                interactor!!.requestLeavingEpisode()
            }
        builder.create().show()
    }

    override fun onCompletion(mp: MediaPlayer?) {
        pause()
        interactor!!.destroyServices()
        interactor!!.setVideoCompleted()
    }

    override fun onPrepared(player: MediaPlayer) {
        // An audio-only episode has no picture size (0 x 0): nothing to scale, the cover is shown instead.
        if (!EpisodeMedia.isAudioOnly(player.videoWidth, player.videoHeight) &&
            binding.videoView.width > 0 && binding.videoView.height > 0
        ) {
            val videoRatio = player.videoWidth.toFloat() / player.videoHeight.toFloat()
            val viewRatio = binding.videoView.width.toFloat() / binding.videoView.height.toFloat()
            val scale = videoRatio / viewRatio
            if (scale >= 1.0f) {
                binding.videoView.scaleX = scale
            } else {
                binding.videoView.scaleY = 1.0f / scale
            }
        }
        mediaPlayer = player
        player.setOnSeekCompleteListener {
            interactor!!.notifySeekingCompleted()
        }
        if (binding.counter.visibility == View.GONE && !favoritesOpen) {
            if (favoritesJustClosed) {
                favoritesJustClosed = false
                interactor!!.favoritesClosed()
            } else {
                play()
            }
        }
        readyToPlay = true
    }

    override fun displayVideo(url: String) {
        if (EpisodeMedia.isBundled(url)) {
            EpisodeMedia.resolveThen(lifecycleScope, this, url) { uri ->
                if (!destroyed) {
                    try {
                        binding.videoView.setVideoURI(uri)
                    } catch (_: Exception) {
                    }
                }
            }
            return
        }
        try {
            binding.videoView.setVideoURI(Uri.parse(url))
        } catch (_: Exception) {
        }
    }

    override fun displayEpisodeCover(episodeId: Int) {
        EpisodeMedia.showCover(lifecycleScope, binding.audioCover, episodeId)
    }

    override fun displayFirstEpisodeLocalVideo() {
        try {
            val uri = com.lolaspeak.lolaspeak.services.obb.ObbAssets.videoUri(this, "remember_yesterday_16mb")
            binding.videoView.setVideoURI(uri)
        } catch (_: Exception) {
        }
    }

    override fun displayCurrentProgress(progress: Int) {
        binding.linearProgressBar.progress = progress
    }

    override fun displayMode(mode: PracticeMode) {
        uiService.setMode(mode)
        binding.modeChooser.setMode(mode.modeIndex)
        when (mode) {
            PracticeMode.READ_SPEAK ->
                binding.modeChooserButton.setImageResource(R.drawable.ic_read_speak)
            PracticeMode.LISTEN_SPEAK ->
                binding.modeChooserButton.setImageResource(R.drawable.ic_listen_speak)
            PracticeMode.HIDDEN_WORDS ->
                binding.modeChooserButton.setImageResource(R.drawable.ic_hidden_words)
        }
    }

    override fun displayModeLabel(mode: PracticeMode) {
        uiService.setMode(mode)
    }

    override fun displaySubtitles(subtitles: SubtitlesService.Subtitles) {
        stopBlurAnimation()
        lastText = subtitles.original
        binding.subtitleView.text = subtitles.original
        binding.subtitleTranslation.text = subtitles.translation
        var titleState = TitleState.HIDDEN
        if (subtitles.original.isNotEmpty() && subtitles.isInteractive) {
            titleState = TitleState.USER
        } else if (subtitles.original.isNotEmpty()) {
            titleState = TitleState.PARENT
        }
        var translationState = TitleState.HIDDEN
        if (subtitles.translation.isNotEmpty()) {
            translationState = TitleState.USER
        }
        uiService.setSubtitlesState(titleState, translationState)
    }

    override fun congratulate() {
        binding.fire.visibility = View.VISIBLE
        binding.fire.performHapticFeedback()
        if (congratulateSound == null) {
            congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        }
        congratulateSound!!.start()
        congratulateSound!!.setOnCompletionListener {
            binding.fire.visibility = View.GONE
        }
    }

    override fun backToEpisodeInfo() {
        router!!.finishEpisode()
    }

    override fun displayRewardActivity(
        episodeId: Int,
        episodeName: String,
        quality: Int,
        finished: Boolean,
        tipsPassed: Boolean,
        tipsCount: Int,
        tipsWithProgress: Int,
        courseId: String,
        pronunciationScore: Int,
        pronunciationPassed: Int,
        readAndSpeakOnly: Int
    ) {
        router!!.goToReward(
            rewardResultLauncher,
            episodeId,
            episodeName,
            quality,
            finished,
            tipsPassed,
            tipsCount,
            tipsWithProgress,
            courseId,
            pronunciationScore,
            pronunciationPassed,
            readAndSpeakOnly
        )
    }

    override fun displayCounter(current: String, total: String) {
        binding.counter.start(
            current,
            total,
            com.lolaspeak.lolaspeak.services.obb.ObbAssets.videoUri(this, "start_counter").toString(),
            object : PracticeCounterComponent.Callback {
                override fun onSkipClicked() {
                    binding.counter.visibility = View.GONE
                    if (readyToPlay) {
                        play()
                    }
                }

                override fun onCloseClicked() {
                    interactor!!.requestLeavingEpisode()
                }

                override fun onCompleted() {
                    binding.counter.visibility = View.GONE
                    if (readyToPlay) {
                        play()
                    }
                }
            }
        )
    }

    override fun repeatEpisode() {
        recreate()
    }

    override fun displayTooFastWizard(visible: Boolean) {
        binding.tooFastWizard.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayIssueReportModal(episodeId: Int) {
        router!!.openIssueReportModal(episodeId)
    }

    override fun displayPressToSpeakWizard(visible: Boolean) {
        if (visible) {
            val x = max(
                binding.subtitleTranslation.x + binding.subtitleTranslation.width +
                    UIHelper.dip2px(this, 12f),
                binding.subtitleContainer.x + binding.subtitleContainer.width +
                    UIHelper.dip2px(this, 24f)
            )
            binding.pressToSpeakWizardText.x = x
            binding.pressToSpeakWizardAnimation.x = x
            binding.pressToSpeakWizard.visible()
            binding.pressToSpeakWizardAnimation.setDbAnimation("PressButtonArrow.json")
            binding.micButton.elevation = 10f
            binding.subtitleTranslation.elevation = 10f
            binding.subtitleContainer.elevation = 10f
            binding.playAudioButton.elevation = 10f
            binding.pressToSpeakWizard.postDelayed({
                binding.pressToSpeakWizardAnimation.playAnimation()
            }, 200L)
            return
        }
        if (binding.pressToSpeakWizard.visibility == View.VISIBLE) {
            binding.pressToSpeakWizard.gone()
            binding.pressToSpeakWizard.postDelayed({
                binding.micButton.elevation = 0f
                binding.subtitleTranslation.elevation = 0f
                binding.subtitleContainer.elevation = 0f
                binding.playAudioButton.elevation = 0f
            }, 200L)
        }
    }

    override fun displaySubtitlesSettingsWizard() {
        binding.subtitlesSettingsWizardAnimation.setDbAnimation("SettingsArrow.json")
        binding.subtitlesSettingsWizardAnimation.playAnimation()
    }

    override fun displayAlignedText(position: Int) {
        if (position > lastText.length) {
            return
        }
        val spannable = SpannableString(lastText)
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)),
            0,
            position,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        binding.subtitleView.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displayFavoritesScreen(
        episodeId: Int,
        phraseId: String,
        phraseText: String,
        source: FavoritesWordsAddedSource,
        wordId: Int,
        wordText: String,
        collectionKind: WordsCollectionKind,
        collectionId: Int
    ) {
        router!!.openFavoritesScreen(
            favoritesResultLauncher,
            episodeId,
            phraseId,
            phraseText,
            source,
            wordId,
            wordText,
            collectionKind,
            collectionId
        )
    }

    override fun displayFavoritesButton(visible: Boolean) {
        binding.favoritesButton.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayActivityResult(result: Int) {
        val intent = Intent()
        intent.putExtra(EPISODE_QUALITY_EXTRA, result)
        setResult(RESULT_OK, intent)
    }

    override fun displayPracticeModeTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.modeChooserButton,
            BalloonAlign.TOP,
            200,
            ModalTextTooltip.HighlightShape.OVAL,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.video_hint_training_setting
        ).setOnDismissListener { anchorTouched ->
            if (!anchorTouched) {
                interactor!!.requestPlay()
            }
        }.show()
    }

    override fun displayWordsCollectionSelector() {
        favoritesOpen = true
        router!!.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun displayCurrentState(state: PracticeState, mode: PracticeMode) {
        if (audioService != null) {
            destroyAudio()
        }
        try {
            if (state == PracticeState.RECOGNITION) {
                if (binding.videoView.isEnabled) {
                    mediaPlayer!!.setVolume(0.01f, 0.01f)
                }
            } else {
                if (binding.videoView.isEnabled) {
                    mediaPlayer!!.setVolume(1.0f, 1.0f)
                }
            }
        } catch (_: IllegalStateException) {
        } catch (_: NullPointerException) {
        }
        val paused =
            state == PracticeState.PAUSED || state == PracticeState.WAITING_FOR_RECOGNITION
        if (binding.videoView.isPlaying && paused) {
            pause()
        }
        if (!binding.videoView.isPlaying && !paused) {
            play()
        }
        uiService.setState(state)
    }

    override fun displaySegmentProgress(progress: Float) {
        binding.arcProgress.progress = progress
    }

    override fun seekVideoTo(positionMs: Int) {
        try {
            val player = mediaPlayer
            if (player != null) {
                player.seekTo(positionMs.toLong(), MediaPlayer.SEEK_CLOSEST)
            } else {
                binding.videoView.seekTo(positionMs)
            }
        } catch (_: Exception) {
        }
    }

    override fun displayRecognitionPhrase(correct: List<WordIndex>, incorrect: List<WordIndex>) {
        stopBlurAnimation()
        val spannable = SpannableString(lastText)
        val blur = BlurMaskFilter(15f, BlurMaskFilter.Blur.NORMAL)
        for (wordIndex in incorrect) {
            if (wordIndex.end <= lastText.length && !correct.contains(wordIndex)) {
                spannable.setSpan(
                    MaskFilterSpan(blur),
                    wordIndex.start,
                    wordIndex.end,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                )
                spannable.setSpan(
                    ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_black_80)),
                    wordIndex.start,
                    wordIndex.end,
                    Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
        }
        for (wordIndex in correct) {
            if (wordIndex.end > lastText.length) {
                return
            }
            spannable.setSpan(
                ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_green)),
                wordIndex.start,
                wordIndex.end,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
        }
        binding.subtitleView.setText(spannable, TextView.BufferType.SPANNABLE)
    }

    override fun displaySpeakAnimation(visible: Boolean) {
        speakAnimate = visible
    }

    override fun displayRateState(visible: Boolean) {
        if (!visible) {
            binding.speedButton.setImageResource(R.drawable.ic_1x)
            setPlayerRate(1.0f)
        } else {
            binding.speedButton.setImageResource(R.drawable.ic_75x)
            setPlayerRate(0.75f)
        }
    }

    override fun playAudio(trackIndex: Int) {
        val service = audioService ?: return
        service.play(trackIndex)
        binding.audioWaveButton.visibility = View.VISIBLE
        binding.audioWavePlayAnimation.visibility = View.GONE
    }

    override fun displayAudioWave(amplitude: Int) {
        val service = audioService ?: return
        service.drawWave(binding.audioWaveIndicator, amplitude)
    }

    override fun pauseAudio() {
        val service = audioService ?: return
        service.pause()
        binding.audioWaveButton.visibility = View.GONE
        binding.audioWavePlayAnimation.visibility = View.VISIBLE
    }

    override fun displayAudioProgress(progress: Int) {
        var clamped = progress
        if (clamped > 100) {
            clamped = 100
        }
        if (clamped < 0) {
            clamped = 0
        }
        binding.audioWaveIndicator.progress = clamped.toFloat()
    }

    override fun displayHiddenWords(words: List<WordIndex>) {
        setHiddenWords(words)
    }

    override fun displayCloseMenu(visible: Boolean) {
        if (visible) {
            if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                showCloseDialog()
            }
        } else if (closeAlertDialog != null) {
            binding.counter.visibility = View.GONE
            closeAlertDialog!!.dismiss()
            closeAlertDialog = null
        }
    }

    override fun displaySettingMenu(
        subtitlesVisible: Boolean,
        audioVisible: Boolean,
        modesVisible: Boolean,
        shuffleVisible: Boolean
    ) {
        if (subtitlesVisible) {
            if (lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                showSettingDialog(audioVisible, modesVisible, shuffleVisible)
            }
        } else {
            val dialog = settingAlertDialog
            if (dialog != null) {
                dialog.dismiss()
                settingAlertDialog = null
            }
        }
    }

    override fun leaveEpisode() {
        displayCloseMenu(false)
        pause()
        router!!.finishEpisode()
    }

    override fun displayModesSetting(visible: Boolean) {
        if (visible) {
            binding.modeChooserButton.visibility = View.VISIBLE
            binding.modeLabel.visibility = View.VISIBLE
        } else {
            binding.modeChooserButton.visibility = View.GONE
            binding.modeLabel.visibility = View.GONE
        }
    }

    override fun destroy() {
        pause()
        destroyAudio()
        destroyed = true
    }

    override fun prepareAudioTracks(tracks: Map<Int, String>) {
        audioService = AudioService(
            tracks,
            binding.playAudioButton,
            object : AudioServiceInput.Callback {
                override fun onProgress(currentPosition: Int, duration: Int) {
                    interactor!!.setProgressAudio(currentPosition, duration)
                }

                override fun onCompleted() {
                    interactor!!.requestPauseAudio()
                    binding.audioWaveIndicator.progress = 0f
                }
            }
        )
    }

    override fun displayShuffleMode(enabled: Boolean) {
        binding.modeChooser.setShuffle(enabled)
        if (enabled) {
            binding.modeChooserButton.setImageResource(R.drawable.ic_shuffle_dialog)
        }
    }

    override fun onPause() {
        super.onPause()
        stopBlurAnimation()
        interactor!!.setActivityPaused()
    }

    override fun onResume() {
        super.onResume()
        interactor!!.setActivityResume()
        destroyed = false
    }

    override fun onStop() {
        super.onStop()
        interactor!!.setActivityStop()
    }

    override fun onDestroy() {
        super.onDestroy()
        val tts = textToSpeech
        if (tts != null) {
            tts.stop()
            tts.shutdown()
            textToSpeech = null
        }
        val closeDialog = closeAlertDialog
        if (closeDialog != null) {
            closeDialog.dismiss()
            closeAlertDialog = null
        }
        val settingDialog = settingAlertDialog
        if (settingDialog != null) {
            settingDialog.dismiss()
            settingAlertDialog = null
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1) {
            for (i in permissions.indices) {
                if (grantResults[i] == 0) {
                    interactor!!.trackMicrophonePermissionsResult(PermissionsResult.GRANTED)
                } else {
                    interactor!!.trackMicrophonePermissionsResult(PermissionsResult.DENIED)
                    showPermissionsAlertDialog()
                }
            }
        }
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val EPISODE_QUALITY_EXTRA = "EPISODE_QUALITY_EXTRA"
        const val IMPROVE_EPISODES_PRONUNCIATION_EXTRA = "IMPROVE_EPISODES_PRONUNCIATION_EXTRA"
        const val NON_PAUSE_MODE_EXTRA = "NON_PAUSE_MODE_EXTRA"
        const val UNIT_ID_EXTRA = "UNIT_ID_EXTRA"
        const val USE_READ_AND_SPEAK_MODE_EXTRA = "USE_READ_AND_SPEAK_MODE_EXTRA"
    }
}
