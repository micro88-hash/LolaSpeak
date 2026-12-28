package com.lolaspeak.lolaspeak.modules.pronunciation.activity

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.Manifest
import android.animation.Animator
import android.animation.LayoutTransition
import android.content.Intent
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.doOnLayout
import androidx.core.view.get
import androidx.core.view.isVisible
import androidx.core.view.updateLayoutParams
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.airbnb.lottie.LottieDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityPronunciationBinding
import com.lolaspeak.lolaspeak.extensions.groupEnabled
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.pronunciation.PronunciationConfigurator
import com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter
import com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import com.skydoves.balloon.BalloonAlign
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.ArrayList
import java.util.Locale
import java.util.UUID
import kotlin.math.abs
import kotlin.math.roundToInt

class PronunciationActivity : LocalizedActivity(), PronunciationActivityInput {

    private lateinit var interactor: PronunciationInteractorInput
    private lateinit var router: PronunciationRouterInput
    private lateinit var scale: Animation
    private lateinit var binding: ActivityPronunciationBinding
    private var textToSpeech: TextToSpeech? = null
    private var player: ExoPlayer? = null
    private var speechAnimationActive = false
    private var micAnimationAmplitude = false
    private var adapter = PronunciationPhrasesAdapter(emptyList(), true)
    private var yellowButtonBackground: Drawable? = null
    private var gradientButtonBackground: Drawable? = null

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                interactor.initialize()
            } else {
                interactor.close()
            }
        }

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data ?: return@registerForActivityResult
                val packId = data.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val collectionKind =
                    data.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA) as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor.requestFavoritesAdd(collectionKind, packId)
                }
            }
        }

    private var congratulationAudioPlayer: MediaPlayer? = null
    private val congratulationHandler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPronunciationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        PronunciationConfigurator.configure(this)
        configureView()
        checkPermission()
    }

    fun configure(interactor: PronunciationInteractorInput, router: PronunciationRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun checkPermission() {
        requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    private fun configureView() {
        yellowButtonBackground = BackgroundFactory.primaryButton(this, 36f, 2f)
        gradientButtonBackground = BackgroundFactory.gradientButton(this, 36f, 1f)

        player = ExoPlayer.Builder(this).build()
        player?.repeatMode = Player.REPEAT_MODE_ONE
        player?.volume = 0f

        textToSpeech = TextToSpeech(this) { status ->
            if (status != TextToSpeech.ERROR) {
                textToSpeech?.language = Locale.US
            }
        }

        scale = AnimationUtils.loadAnimation(this, R.anim.pulse_animation)

        with(binding) {
            val segmentedProgressNormal = BackgroundFactory.segmentedProgressNormal(this@PronunciationActivity)
            val segmentedProgressCurrent = BackgroundFactory.segmentedProgressCurrent(this@PronunciationActivity)
            segmentedProgressBar.setNormalBackground(segmentedProgressNormal)
            segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent)
            segmentedProgressBar.setPassedBackground(segmentedProgressCurrent)

            closeButton.setOnClickListener { interactor.requestClose() }
            issueButton.setOnClickListener { interactor.reportIssue() }

            phrasePager.offscreenPageLimit = 1
            phrasePager.isUserInputEnabled = false
            phrasePager.setPageTransformer(
                MarginPageTransformer(
                    (16 * Resources.getSystem().displayMetrics.density).toInt(),
                ),
            )
            phrasePager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    interactor.setCurrentPhraseIndex(position)
                }
            })

            bottomButtonsContainer.layoutTransition.enableTransitionType(LayoutTransition.CHANGING)

            nextButton.background = BackgroundFactory.primaryButton(this@PronunciationActivity)
            nextButton.setOnClickListener { interactor.requestNextPhrase() }

            prevButton.background = BackgroundFactory.secondaryButton(this@PronunciationActivity)
            prevButton.setOnClickListener { interactor.requestPrevPhrase() }

            recordButton.background = yellowButtonBackground
            recordButton.setOnClickListener { interactor.toggleRecording() }
            recordButton.setOnTouchListener(object : LongTapAndReleaseListener() {
                override fun onActionStart() {
                    interactor.startRecording()
                }

                override fun onActionEnd() {
                    interactor.stopCurrentRecording()
                }
            })

            replayButtonPlay.setOnClickListener { view ->
                view.performHapticFeedback()
                interactor.playRecordedAudio()
            }
            replayButtonStop.setOnClickListener { view ->
                view.performHapticFeedback()
                interactor.stopRecordedAudio()
            }

            micAnimation.setDbAnimation("DancingDots_Black.json")
            micAnimation.repeatMode = LottieDrawable.RESTART
            micAnimation.repeatCount = LottieDrawable.INFINITE
            micAnimation.addAnimatorListener(object : Animator.AnimatorListener {
                override fun onAnimationStart(animator: Animator) {
                }

                override fun onAnimationEnd(animator: Animator) {
                }

                override fun onAnimationCancel(animator: Animator) {
                }

                override fun onAnimationRepeat(animator: Animator) {
                    if (speechAnimationActive) {
                        micAnimation.setDbAnimation("Amplitude_Black.json")
                    } else {
                        micAnimation.setDbAnimation("DancingDots_Black.json")
                    }
                    micAnimationAmplitude = speechAnimationActive
                    micAnimation.playAnimation()
                }
            })
            micAnimation.playAnimation()

            congratulationAnimation.setDbAnimation("Pronunciation_Congratulations.json")
            congratulationAnimation.doOnLayout { view ->
                view.updateLayoutParams<ConstraintLayout.LayoutParams> {
                    topMargin = (view.measuredHeight * -0.58 + UIHelper.dip2px(this@PronunciationActivity, 118f)).roundToInt()
                }
            }

            regularDifficultyView.setOnClickListener { view ->
                view.performHapticFeedback()
                interactor.requestDifficulty(true)
            }
            advancedDifficultyView.setOnClickListener { view ->
                view.performHapticFeedback()
                interactor.requestDifficulty(false)
            }
            wizardClose.setOnClickListener { interactor.requestDifficultyWizardClose() }
            wizardButton.setOnClickListener { interactor.requestNormalDifficultyWizard() }
            wizardButton.background = BackgroundFactory.listItemNormal(this@PronunciationActivity, 16f, 1f)
            detailsButton.setOnClickListener {
                detailsButton.clearAnimation()
                interactor.requestPronunciationDetails()
            }
        }
    }

    override fun displayTooDifficultWizard(visible: Boolean) {
        binding.tooDifficultWizard.isVisible = visible
    }

    override fun displayDetailsButton(visible: Boolean, active: Boolean) {
        binding.detailsButton.isVisible = visible
        if (active) {
            binding.detailsButton.startAnimation(scale)
        } else {
            binding.detailsButton.clearAnimation()
        }
    }

    override fun displayPronunciationDetails(
        phraseText: String,
        phraseId: Int,
        phraseTranscription: String,
        pronunciationResults: List<Float>,
        sensitivity: Int,
        transcriptionElements: ArrayList<TranscriptionElement>,
    ) {
        router.openPronunciationDetails(
            phraseText,
            phraseId,
            phraseTranscription,
            pronunciationResults,
            sensitivity,
            transcriptionElements,
        )
    }

    override fun stopCongratulation() {
        congratulationHandler.removeCallbacksAndMessages(null)
        congratulationHandler.post {
            binding.congratulationAnimation.visibility = View.INVISIBLE
            binding.congratulationAnimation.cancelAnimation()
        }
        try {
            congratulationAudioPlayer?.stop()
            congratulationAudioPlayer?.release()
        } catch (_: Exception) {
        }
    }

    private fun getViewHolder(position: Int): PronunciationPhrasesAdapter.ViewHolder? {
        val recyclerView = binding.phrasePager[0] as RecyclerView
        return recyclerView.findViewHolderForAdapterPosition(position) as? PronunciationPhrasesAdapter.ViewHolder
    }

    override fun displayRecognitionPhrase(phrase: String, indices: List<WordIndex>) {
        getViewHolder(binding.phrasePager.currentItem)?.setRecognitionPhrase(phrase, indices)
    }

    override fun displayFavoritesAdd(
        phraseId: Int,
        phraseText: String,
        translation: String,
        wordsAddedSource: FavoritesWordsAddedSource,
        packId: Int,
        episodeId: Int,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int,
    ) {
        router.openFavoritesAdd(
            phraseId,
            phraseText,
            translation,
            wordsAddedSource,
            packId,
            episodeId,
            wordsCollectionKind,
            wordsUserPackId,
        )
    }

    override fun displayWordsCollectionSelector() {
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun stopVideo() = stopMouthVideo()

    /**
     * Every phrase has the same mouth clip (video/video_mouth.mp4 of the OBB, played from its extracted file; there
     * are no per-phrase videos). It moves only while the phrase audio plays (speaker / snail button of the card, at
     * the same speed as the audio) and stops with it: the card then shows the closed mouth (poster) again.
     */
    private fun startMouthVideo(speed: Float) {
        val mouthPlayer = player ?: return
        if (isFinishing || isDestroyed) return
        val holder = getViewHolder(binding.phrasePager.currentItem) ?: return
        if (holder.showsResult || !holder.itemView.isAttachedToWindow) return
        val uri = com.lolaspeak.lolaspeak.services.obb.ObbAssets.videoUri(this, MOUTH_VIDEO)
        if (uri == android.net.Uri.EMPTY) return
        holder.videoTexture.visibility = View.VISIBLE
        mouthPlayer.setVideoTextureView(holder.videoTexture)
        mouthPlayer.setMediaItem(MediaItem.fromUri(uri))
        mouthPlayer.setPlaybackSpeed(speed)
        mouthPlayer.prepare()
        mouthPlayer.play()
    }

    private fun pauseMouthVideo() {
        player?.pause()
    }

    /** Stops the decoder, lets go of the TextureView and shows the poster (closed mouth) of every card again. */
    private fun stopMouthVideo() {
        player?.let {
            it.clearVideoSurface()
            it.stop()
        }
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.videoTexture?.visibility = View.INVISIBLE
        }
    }

    override fun onPause() {
        super.onPause()
        // a decoder feeding a TextureView of a screen that is covered by another one (collections, favorites,
        // details...) is what stalled the UI thread in the graphics stack (ANR): never leave it running
        stopMouthVideo()
    }

    override fun displayTapAndSpeakTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.recordButton,
            BalloonAlign.TOP,
            ModalTextTooltip.WRAP_CONTENT,
            ModalTextTooltip.HighlightShape.OVAL,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.screen_pronunciation_tooltips_mic_tooltip,
        ).show()
    }

    override fun displayFirstResultTooltips() {
        lifecycleScope.launch {
            val transcriptionView = getViewHolder(binding.phrasePager.currentItem)?.transcriptionView
            if (transcriptionView != null) {
                ModalTextTooltip(
                    this@PronunciationActivity,
                    this@PronunciationActivity,
                    transcriptionView,
                    BalloonAlign.TOP,
                    ModalTextTooltip.WRAP_CONTENT,
                    ModalTextTooltip.HighlightShape.ROUND_RECT,
                    ModalTextTooltip.AnchorActionType.CLICK,
                    R.string.screen_pronunciation_tooltips_pronunciation_tooltip,
                ).await()
            }
            ModalTextTooltip(
                this@PronunciationActivity,
                this@PronunciationActivity,
                binding.detailsButton,
                BalloonAlign.START,
                200,
                ModalTextTooltip.HighlightShape.OVAL,
                ModalTextTooltip.AnchorActionType.CLICK,
                R.string.screen_pronunciation_tooltips_details_tooltip,
            ).await()
        }
    }

    override fun displaySecondPhraseTooltips(translationsEnabled: Boolean) {
        lifecycleScope.launch {
            delay(300)
            val favoritesButton = getViewHolder(binding.phrasePager.currentItem)?.favoritesButton
            if (favoritesButton != null) {
                ModalTextTooltip(
                    this@PronunciationActivity,
                    this@PronunciationActivity,
                    favoritesButton,
                    BalloonAlign.END,
                    200,
                    ModalTextTooltip.HighlightShape.OVAL,
                    ModalTextTooltip.AnchorActionType.CLICK,
                    R.string.screen_pronunciation_tooltips_favorites_tooltip,
                ).await()
            }
            if (translationsEnabled) {
                val translateButton = getViewHolder(binding.phrasePager.currentItem)?.translateButton
                if (translateButton != null) {
                    ModalTextTooltip(
                        this@PronunciationActivity,
                        this@PronunciationActivity,
                        translateButton,
                        BalloonAlign.START,
                        200,
                        ModalTextTooltip.HighlightShape.OVAL,
                        ModalTextTooltip.AnchorActionType.TOUCH,
                        R.string.screen_pronunciation_tooltips_translation_tooltip,
                    ).await()
                }
            }
        }
    }

    override fun displayReplayButtonTooltip() {
        ModalTextTooltip(
            this,
            this,
            binding.replayButtonPlay,
            BalloonAlign.END,
            200,
            ModalTextTooltip.HighlightShape.OVAL,
            ModalTextTooltip.AnchorActionType.CLICK,
            R.string.screen_pronunciation_tooltips_listen_record_tooltip,
        ).show()
    }

    override fun releaseResources() {
        // Stop the looping mouth video and detach its surface before the screen goes away: closing with a live
        // decoder feeding a TextureView stalled the UI thread in the graphics stack (ANR on the emulator).
        player?.let {
            it.clearVideoSurface()
            it.stop()
            it.release()
        }
        player = null
        for (i in 0 until adapter.itemCount) {
            val holder = getViewHolder(i) ?: continue
            holder.videoTexture.visibility = View.GONE
            holder.releaseResources()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        player?.stop()
        player?.release()
        player = null
        stopCongratulation()
    }

    override fun close() {
        router.close()
    }

    override fun displayPhases(phrases: List<PronunciationPhraseItem>, translationsEnabled: Boolean) {
        adapter = PronunciationPhrasesAdapter(phrases, translationsEnabled)
        adapter.setOnFavoritesClicked { interactor.requestWordsCollectionSelector() }
        adapter.setOnNativeSpeakerNormal {
            interactor.onNativeSpeakerNormal()
            startMouthVideo(1f)
        }
        adapter.setOnNativeSpeakerSlow {
            interactor.onNativeSpeakerSlow()
            startMouthVideo(MOUTH_VIDEO_SLOW_SPEED)
        }
        adapter.setOnNativeSpeakerPaused { pauseMouthVideo() }
        adapter.setOnNativeSpeakerStopped { stopMouthVideo() }
        adapter.setOnTranslationViewed { interactor.onTranslationViewed() }
        adapter.setOnWordClicked { word -> interactor.onWordClicked(word) }
        binding.phrasePager.adapter = adapter
        binding.segmentedProgressBar.initialize(phrases.size)
    }

    override fun stopNativeSpeakerPlayer() {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.stopAudioPlayer()
        }
    }

    override fun displayRecognitionResult(recognitionResult: ProcessedPronunciationResult) {
        getViewHolder(binding.phrasePager.currentItem)?.setTranscriptionResult(recognitionResult)
    }

    override fun displayInitialState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.visibility = View.INVISIBLE
        binding.recordButton.setImageResource(R.drawable.ic_mic)
        binding.recordButton.background = yellowButtonBackground
        binding.recordButtonProgress.visibility = View.INVISIBLE
        setPronunciationCardSoundsEnabled(true)
        binding.nextButton.groupEnabled = false
        binding.prevButton.isEnabled = true
    }

    override fun displayStoppedState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.visibility = View.INVISIBLE
        binding.recordButton.setImageResource(R.drawable.ic_arrow_undo_black)
        binding.recordButton.background = gradientButtonBackground
        binding.recordButtonProgress.visibility = View.INVISIBLE
        setPronunciationCardSoundsEnabled(true)
        binding.nextButton.groupEnabled = true
        binding.prevButton.isEnabled = true
    }

    override fun setPronunciationCardSoundsEnabled(value: Boolean) {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.setPronunciationCardSoundsEnabled(value)
        }
        if (!value) {
            textToSpeech?.stop()
        }
    }

    override fun setActivityResult(pronunciationScore: Int, completedCount: Int) {
        setResult(
            RESULT_OK,
            Intent().apply {
                putExtra(PRONUNCIATION_SCORE_EXTRA, pronunciationScore)
                putExtra(COMPLETED_PHRASES_COUNT_EXTRA, completedCount)
            },
        )
    }

    override fun displayScrollProgress(progress: Int) {
        binding.segmentedProgressBar.setProgress(progress)
    }

    override fun displayNextPhrase() {
        binding.phrasePager.currentItem = binding.phrasePager.currentItem + 1
    }

    override fun displayPrevPhrase() {
        binding.phrasePager.currentItem = binding.phrasePager.currentItem - 1
    }

    override fun displayNextButtonText(isLast: Boolean) {
        binding.nextButtonText.setText(
            if (isLast) {
                R.string.screen_practice_modal_exit_button_close
            } else {
                R.string.screen_practice_guide_control_next
            },
        )
    }

    override fun displayBottomButtons(isFirst: Boolean) {
        val margin = UIHelper.dip2px(this, 10f)
        if (isFirst) {
            binding.nextButton.updateLayoutParams<ConstraintLayout.LayoutParams> {
                startToStart = binding.bottomButtonsContainer.id
                marginStart = 0
            }
            binding.prevButton.alpha = 0f
            binding.prevButton.updateLayoutParams<ConstraintLayout.LayoutParams> {
                endToEnd = binding.bottomButtonsContainer.id
                marginEnd = 0
            }
        } else {
            binding.nextButton.updateLayoutParams<ConstraintLayout.LayoutParams> {
                startToStart = binding.bottomButtonsGuideLine.id
                marginStart = margin
            }
            binding.prevButton.alpha = 1f
            binding.prevButton.updateLayoutParams<ConstraintLayout.LayoutParams> {
                endToEnd = binding.bottomButtonsGuideLine.id
                marginEnd = margin
            }
        }
    }

    override fun textToSpeech(word: String) {
        textToSpeech?.speak(word, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
    }

    override fun displayCongratulation(progressDelta: Int) {
        val delayMs = (progressDelta * PROGRESS_ANIMATION_DURATION) / 100L
        congratulationHandler.postDelayed({
            congratulationAudioPlayer = MediaPlayer.create(this, R.raw.pronunciation_success)
            congratulationAudioPlayer!!.setVolume(0.1f, 0.1f)
            congratulationAudioPlayer!!.start()
        }, delayMs)
        congratulationHandler.postDelayed({
            binding.congratulationAnimation.visibility = View.VISIBLE
            binding.congratulationAnimation.playAnimation()
        }, delayMs + 200)
    }

    override fun displayIssueReportModal(phraseId: Int) {
        router.openIssueReportModal(phraseId)
    }

    override fun displayDifficulty(isBeginnerModel: Boolean) {
        if (isBeginnerModel) {
            binding.regularDifficultyView.setTextColor(getColor(R.color.interface_int02))
            binding.regularDifficultyView.background =
                BackgroundFactory.listItemSelected(this, 16f, 1f)
            binding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int03))
            binding.advancedDifficultyView.background =
                BackgroundFactory.listItemNormal(this, 16f, 1f)
        } else {
            binding.regularDifficultyView.setTextColor(getColor(R.color.interface_int03))
            binding.regularDifficultyView.background =
                BackgroundFactory.listItemNormal(this, 16f, 1f)
            binding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int02))
            binding.advancedDifficultyView.background =
                BackgroundFactory.listItemSelected(this, 16f, 1f)
        }
    }

    override fun displayRecordingState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.startAnimation()
        binding.micAnimation.visibility = View.VISIBLE
        binding.recordButton.setImageResource(R.color.transparent)
        binding.recordButton.background = gradientButtonBackground
        binding.recordButtonProgress.visibility = View.INVISIBLE
        setPronunciationCardSoundsEnabled(false)
        hideResults()
        binding.nextButton.groupEnabled = false
        binding.prevButton.isEnabled = false
    }

    private fun hideResults() {
        hideReplayButtonPlay()
        hideReplayButtonStop()
        getViewHolder(binding.phrasePager.currentItem)?.clearTranscriptionFormatting()
    }

    override fun displayRecognitionState() {
        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.visibility = View.INVISIBLE
        binding.recordButton.setImageResource(R.color.transparent)
        binding.recordButton.background = gradientButtonBackground
        binding.recordButtonProgress.visibility = View.VISIBLE
        clearRecognitionPhraseFormatting()
        binding.nextButton.groupEnabled = false
        binding.prevButton.isEnabled = false
    }

    private fun clearRecognitionPhraseFormatting() {
        for (i in 0 until adapter.itemCount) {
            getViewHolder(i)?.clearRecognitionPhraseFormatting()
        }
    }

    override fun displayScoreResult(score: Int, previousScore: Int) {
        val duration = (abs(score - previousScore) * PROGRESS_ANIMATION_DURATION) / 100
        getViewHolder(binding.phrasePager.currentItem)?.showPronunciationProgress(score, duration)
    }

    override fun displayUserIsSpeaking(value: Boolean) {
        speechAnimationActive = value
        if (value && !micAnimationAmplitude) {
            micAnimationAmplitude = true
            binding.micAnimation.setDbAnimation("Amplitude_Black.json")
            binding.micAnimation.playAnimation()
        }
    }

    override fun displayUserSpeechAmplitude(value: Int) {
        binding.scalingAmplitudeCirclesView.setAmplitude(value)
    }

    override fun displayReplayButtonPlay() {
        binding.replayButtonPlay.visibility = View.VISIBLE
    }

    override fun hideReplayButtonPlay() {
        binding.replayButtonPlay.visibility = View.GONE
    }

    override fun displayReplayButtonStop() {
        binding.replayButtonStop.visibility = View.VISIBLE
    }

    override fun hideReplayButtonStop() {
        binding.replayButtonStop.visibility = View.GONE
    }

    override fun showLoader() {
        binding.loader.visibility = View.VISIBLE
    }

    override fun hideLoader() {
        binding.loader.visibility = View.GONE
    }

    companion object {
        const val PACK_ID_EXTRA = "PACK_ID_EXTRA"
        const val EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA"
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val UNIT_ID_EXTRA = "UNIT_ID_EXTRA"
        const val IS_AI_CONTENT_EXTRA = "IS_AI_CONTENT_EXTRA"
        const val PRONUNCIATION_SCORE_EXTRA = "PRONUNCIATION_SCORE_EXTRA"
        const val COMPLETED_PHRASES_COUNT_EXTRA = "COMPLETED_PHRASES_COUNT_EXTRA"

        private const val PROGRESS_ANIMATION_DURATION = 1500

        /** The looping mouth clip of every phrase (OBB video/video_mouth.mp4). */
        private const val MOUTH_VIDEO = "video_mouth"
        private const val MOUTH_VIDEO_SLOW_SPEED = 0.5f  // like the slow audio of NativeSpeakerPlayer
    }
}
