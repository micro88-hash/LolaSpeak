package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.animation.Animator
import android.graphics.drawable.Drawable
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.view.MotionEvent
import android.view.View
import com.airbnb.lottie.LottieDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer
import com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding
import com.lolaspeak.lolaspeak.extensions.clearFormatting
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.setText
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.io.IOException

class SpeakItemViewHolder(
    private val binding: WordsSpeakPracticeItemBinding,
    private val parentAdapter: WordsPracticeItemsAdapter,
) : WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder(binding.root) {

    private var speechAnimationActive = false
    private var micAnimationAmplitude = false
    private var currentState = State.INITIAL
    private var recordedAudioPath = ""
    private var recognizedText = ""
    private var recognizedIndices: List<WordIndex> = emptyList()
    private var userMediaPlayer: MediaPlayer? = null
    private var isUserAudioPlaying = false
    private var yellowButtonBackground: Drawable? = null
    private var gradientButtonBackground: Drawable? = null

    init {
        binding.recordButton.setOnClickListener {
            when (currentState) {
                State.INITIAL -> {
                    applyRecognitionState()
                    parentAdapter.onRecognitionStart.invoke()
                }
                State.RECOGNITION -> {
                    applyProcessingState()
                    parentAdapter.onRecognitionStop.invoke()
                }
                State.PROCESSING -> Unit
                State.READY -> {
                    if (!isCorrect) {
                        applyRecognitionState()
                        parentAdapter.onRecognitionStart.invoke()
                    }
                }
            }
        }

        binding.recordButton.setOnTouchListener(object : LongTapAndReleaseListener() {
            override fun onActionStart() {
                if (currentState == State.INITIAL ||
                    (currentState == State.READY && !isCorrect)
                ) {
                    applyRecognitionState()
                    parentAdapter.onRecognitionStart.invoke()
                }
            }

            override fun onActionEnd() {
                if (currentState == State.RECOGNITION) {
                    applyProcessingState()
                    parentAdapter.onRecognitionStop.invoke()
                }
            }
        })

        binding.micAnimation.apply {
            setDbAnimation("DancingDots_Black.json")
            repeatMode = LottieDrawable.RESTART
            repeatCount = LottieDrawable.INFINITE
            addAnimatorListener(
                object : Animator.AnimatorListener {
                    override fun onAnimationStart(animation: Animator) = Unit
                    override fun onAnimationEnd(animation: Animator) = Unit
                    override fun onAnimationCancel(animation: Animator) = Unit
                    override fun onAnimationRepeat(animation: Animator) {
                        if (speechAnimationActive) {
                            binding.micAnimation.setDbAnimation("Amplitude_Black.json")
                        } else {
                            binding.micAnimation.setDbAnimation("DancingDots_Black.json")
                        }
                        micAnimationAmplitude = speechAnimationActive
                        binding.micAnimation.playAnimation()
                    }
                },
            )
        }

        binding.userAudioButton.setOnClickListener { toggleUserAudio() }

        binding.translateButton.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    binding.translateButton.performHapticFeedback()
                    showTranslation()
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    binding.translateButton.performHapticFeedback()
                    hideTranslation()
                }
            }
            view.onTouchEvent(event)
        }

        itemView.context?.let { context ->
            binding.cantSpeakButton.background = BackgroundFactory.secondaryButton(context)
            yellowButtonBackground = BackgroundFactory.primaryButton(context, 36f, 2f)
            gradientButtonBackground = BackgroundFactory.gradientButton(context, 36f, 1f)
        }

        binding.cantSpeakButton.setOnClickListener {
            binding.cantSpeakButton.performHapticFeedback()
            parentAdapter.onCantSpeak.invoke()
        }

        binding.nativeSpeakerPlayer.setNormalPlaybackButtonIcons(
            R.drawable.ic_sound_glassy,
            R.drawable.ic_stop_glassy,
            1f,
        )
        binding.nativeSpeakerPlayer.setSlowPlaybackButtonIcons(
            R.drawable.ic_snail_glassy,
            R.drawable.ic_stop_glassy,
            1f,
        )
    }

    private val isCorrect: Boolean
        get() {
            val item = item
            val sourceText = when (item?.kind) {
                WordsPracticeItemKind.TRANSLATE_SPEAK -> item.data.word
                else -> item?.data?.sentence
            }.orEmpty()
            val expectedWordCount = sourceText.trim().split(' ').size
            return recognizedIndices.size == expectedWordCount
        }

    override fun bind(item: WordsPracticeItem) {
        this.item = item
        recordedAudioPath = ""
        recognizedText = ""

        val task = item.data.task
        if (task.isNullOrEmpty()) {
            binding.taskDescriptionTextView.setText(item.kind.descriptionRes)
        } else {
            binding.taskDescriptionTextView.text = task
        }

        item.data.audio?.let { binding.nativeSpeakerPlayer.setAudioUrl(it, item.data.sentence ?: item.data.word) }
        binding.nativeSpeakerPlayer.setOnPlayerStateChanged { state ->
            if (state == NativeSpeakerPlayer.PlayerState.PLAYING_NORMALLY ||
                state == NativeSpeakerPlayer.PlayerState.PLAYING_SLOWLY
            ) {
                stopUserAudio()
            }
        }

        if (item.kind == WordsPracticeItemKind.READ_SPEAK) {
            binding.nativeSpeakerPlayer.visibility = View.VISIBLE
            binding.answerTextView.visibility = View.VISIBLE
            binding.wordTextView.visibility = View.GONE
            binding.wordBottomLine.visibility = View.GONE
            binding.answerTextView.text = item.data.sentence
            binding.answerTextView.textAlignment = View.TEXT_ALIGNMENT_CENTER
            binding.translationTextView.text = item.data.translation
        } else {
            binding.nativeSpeakerPlayer.visibility = View.INVISIBLE
            binding.answerTextView.visibility = View.GONE
            binding.wordTextView.visibility = View.VISIBLE
            binding.wordBottomLine.visibility = View.VISIBLE
            binding.wordTextView.text = item.data.translation
            binding.answerTextView.text = ""
            binding.answerTextView.textAlignment = View.TEXT_ALIGNMENT_TEXT_START
            binding.translationTextView.text = ""
        }

        binding.translateButton.visibility = if (item.translationsEnabled) View.VISIBLE else View.GONE
        binding.translationTextView.visibility = View.GONE
        binding.recordButton.background = yellowButtonBackground
        applyInitialState()
    }

    private fun applyInitialState() {
        if (currentState == State.INITIAL) {
            return
        }
        currentState = State.INITIAL
        recordedAudioPath = ""
        recognizedText = ""

        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.visibility = View.VISIBLE
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.pauseAnimation()
        binding.micAnimation.progress = 0f
        binding.micAnimation.visibility = View.INVISIBLE
        binding.recordButtonProgress.visibility = View.GONE
        binding.recordButton.visibility = View.VISIBLE
        binding.recordButton.setImageResource(R.drawable.ic_mic)
        binding.recordButton.background = yellowButtonBackground
        binding.tapToSpeakText.visibility = View.VISIBLE
        binding.answerTextView.clearFormatting(R.color.text_label01)
        binding.resultTextView.visibility = View.GONE
        binding.nativeSpeakerPlayer.setEnabled(true)
        stopAudio()
        setUserAudioButtonState(visible = false, isPlaying = false)
        binding.cantSpeakButton.visibility = View.VISIBLE

        if (item?.kind == WordsPracticeItemKind.TRANSLATE_SPEAK) {
            binding.nativeSpeakerPlayer.visibility = View.INVISIBLE
            binding.answerTextView.visibility = View.GONE
        }

        if (item?.translationsEnabled == true) {
            binding.translateButton.visibility = View.VISIBLE
        }
    }

    private fun applyRecognitionState() {
        if (currentState == State.RECOGNITION) {
            return
        }
        currentState = State.RECOGNITION

        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.visibility = View.VISIBLE
        binding.scalingAmplitudeCirclesView.startAnimation()
        binding.micAnimation.playAnimation()
        binding.micAnimation.visibility = View.VISIBLE
        binding.recordButtonProgress.visibility = View.GONE
        binding.recordButton.visibility = View.VISIBLE
        binding.recordButton.setImageResource(R.color.transparent)
        binding.recordButton.background = gradientButtonBackground
        binding.tapToSpeakText.visibility = View.GONE
        binding.answerTextView.clearFormatting(R.color.text_label04)
        binding.nativeSpeakerPlayer.setEnabled(false)
        binding.translateButton.visibility = View.GONE
        stopAudio()
        setUserAudioButtonState(visible = false, isPlaying = false)
        binding.cantSpeakButton.visibility = View.GONE

        if (item?.kind == WordsPracticeItemKind.TRANSLATE_SPEAK) {
            binding.nativeSpeakerPlayer.visibility = View.INVISIBLE
            binding.answerTextView.visibility = View.GONE
        }
    }

    private fun applyProcessingState(userInvoked: Boolean = true) {
        if (currentState == State.PROCESSING) {
            return
        }
        currentState = State.PROCESSING

        if (userInvoked) {
            binding.recordButton.performHapticFeedback()
        }

        binding.scalingAmplitudeCirclesView.visibility = View.VISIBLE
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.pauseAnimation()
        binding.micAnimation.progress = 0f
        binding.micAnimation.visibility = View.INVISIBLE
        binding.recordButtonProgress.visibility = View.VISIBLE
        binding.recordButton.visibility = View.VISIBLE
        binding.recordButton.setImageResource(R.color.transparent)
        binding.recordButton.background = gradientButtonBackground
        binding.tapToSpeakText.visibility = View.GONE
        binding.nativeSpeakerPlayer.setEnabled(false)
        binding.translateButton.visibility = View.GONE
        setUserAudioButtonState(visible = false, isPlaying = false)
        binding.cantSpeakButton.visibility = View.GONE
    }

    private fun applyReadyState() {
        if (currentState == State.READY) {
            return
        }
        currentState = State.READY

        binding.recordButton.performHapticFeedback()
        binding.scalingAmplitudeCirclesView.visibility = View.VISIBLE
        binding.scalingAmplitudeCirclesView.stopAnimation()
        binding.micAnimation.pauseAnimation()
        binding.micAnimation.progress = 0f
        binding.micAnimation.visibility = View.INVISIBLE
        binding.recordButtonProgress.visibility = View.GONE
        binding.recordButton.visibility = View.VISIBLE
        binding.recordButton.setImageResource(R.drawable.ic_arrow_undo_black)
        binding.recordButton.background = gradientButtonBackground
        binding.tapToSpeakText.visibility = View.GONE
        binding.nativeSpeakerPlayer.setEnabled(true)
        setUserAudioButtonState(visible = true, isPlaying = false)
        binding.cantSpeakButton.visibility = View.GONE

        val item = item
        binding.translateButton.visibility = if (
            item?.translationsEnabled == true &&
            (item.kind == WordsPracticeItemKind.READ_SPEAK || !isCorrect)
        ) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }

    fun onRecognitionResult(textSource: String, hypothesis: String, indices: List<WordIndex>) {
        recognizedText = hypothesis
        recognizedIndices = indices
        if (item?.kind == WordsPracticeItemKind.READ_SPEAK && currentState == State.RECOGNITION) {
            binding.answerTextView.setText(textSource, indices, R.color.text_label01)
        }
    }

    fun onRecordingFinished(filepath: String) {
        recordedAudioPath = filepath
    }

    fun onFinalResult() {
        val item = item
        when (item?.kind) {
            WordsPracticeItemKind.READ_SPEAK -> {
                binding.answerTextView.setText(
                    item.data.sentence.orEmpty(),
                    recognizedIndices,
                    R.color.warnings_green,
                )
                applyReadyState()
                parentAdapter.onCheck.invoke()
            }
            WordsPracticeItemKind.TRANSLATE_SPEAK -> {
                if (recognizedText.isNotEmpty()) {
                    binding.nativeSpeakerPlayer.visibility = View.VISIBLE
                    binding.answerTextView.visibility = View.VISIBLE
                    binding.answerTextView.setText(
                        item.data.word.orEmpty(),
                        recognizedIndices,
                        R.color.warnings_green,
                    )
                    applyReadyState()
                    parentAdapter.onCheck.invoke()
                } else {
                    applyProcessingState(userInvoked = false)
                    parentAdapter.onExtraRecognitionNeeded.invoke(recordedAudioPath)
                }
            }
            else -> Unit
        }
    }

    fun onExtraRecognitionComplete(text: String) {
        recognizedText = text
        binding.nativeSpeakerPlayer.visibility = View.VISIBLE
        binding.answerTextView.visibility = View.VISIBLE
        binding.answerTextView.clearFormatting(R.color.warnings_red)
        binding.answerTextView.text = recognizedText
        applyReadyState()
        parentAdapter.onCheck.invoke()
    }

    fun onRecognitionError() {
        applyInitialState()
    }

    fun onUserIsSpeaking(value: Boolean) {
        speechAnimationActive = value
        if (!value || micAnimationAmplitude) {
            return
        }
        micAnimationAmplitude = true
        binding.micAnimation.setDbAnimation("Amplitude_Black.json")
        binding.micAnimation.playAnimation()
    }

    fun onUserSpeechAmplitude(value: Int) {
        binding.scalingAmplitudeCirclesView.setAmplitude(value)
    }

    fun showProcessingState() {
        applyProcessingState(userInvoked = false)
    }

    override fun check(): WordsPracticeItemResult {
        if (itemView.context != null) {
            if (isCorrect) {
                binding.resultTextView.visibility = View.VISIBLE
                binding.recordButton.visibility = View.GONE
                binding.recordButtonProgress.visibility = View.GONE
                binding.translateButton.visibility = View.GONE
                binding.micAnimation.visibility = View.INVISIBLE
                binding.scalingAmplitudeCirclesView.visibility = View.INVISIBLE
                setUserAudioButtonState(visible = false, isPlaying = false)
            } else {
                binding.resultTextView.visibility = View.GONE
            }
        }

        val item = item
        return WordsPracticeItemResult(
            isCorrect = isCorrect,
            itemId = item?.id ?: 0,
            wordId = item?.data?.correctId ?: 0,
        )
    }

    private fun showTranslation() {
        if (item?.kind == WordsPracticeItemKind.READ_SPEAK) {
            binding.answerTextView.visibility = View.GONE
            binding.translationTextView.visibility = View.VISIBLE
            return
        }
        binding.wordTextView.text = item?.data?.word
    }

    private fun hideTranslation() {
        if (item?.kind == WordsPracticeItemKind.READ_SPEAK) {
            binding.answerTextView.visibility = View.VISIBLE
            binding.translationTextView.visibility = View.GONE
            return
        }
        binding.wordTextView.text = item?.data?.translation
    }

    override fun releaseResources() {
        binding.nativeSpeakerPlayer.releaseResources()
    }

    override fun stopAudio() {
        stopNativeAudio()
        stopUserAudio()
    }

    private fun stopNativeAudio() {
        binding.nativeSpeakerPlayer.stop()
    }

    private fun toggleUserAudio() {
        if (isUserAudioPlaying) {
            stopUserAudio()
        } else {
            stopNativeAudio()
            playUserAudio()
        }
    }

    private fun playUserAudio() {
        if (recordedAudioPath.isEmpty()) {
            return
        }

        isUserAudioPlaying = true
        setUserAudioButtonState(visible = true, isPlaying = true)

        userMediaPlayer = MediaPlayer().apply {
            setOnCompletionListener {
                isUserAudioPlaying = false
                setUserAudioButtonState(visible = true, isPlaying = false)
            }
            setOnErrorListener { _, _, _ ->
                isUserAudioPlaying = false
                setUserAudioButtonState(visible = true, isPlaying = false)
                false
            }
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build(),
            )
            try {
                setDataSource(recordedAudioPath)
                setOnPreparedListener { it.start() }
                prepareAsync()
            } catch (_: IOException) {
            }
        }
    }

    private fun stopUserAudio() {
        isUserAudioPlaying = false
        setUserAudioButtonState(
            visible = currentState == State.READY && !isCorrect,
            isPlaying = false,
        )

        try {
            userMediaPlayer?.let { player ->
                if (player.isPlaying) {
                    player.stop()
                }
                player.reset()
            }
        } catch (_: Exception) {
        } finally {
            userMediaPlayer?.release()
            userMediaPlayer = null
        }
    }

    private fun setUserAudioButtonState(visible: Boolean, isPlaying: Boolean) {
        binding.userAudioButton.visibility = if (visible) View.VISIBLE else View.GONE
        binding.userAudioButton.setImageResource(
            if (isPlaying) R.drawable.ic_stop_glassy else R.drawable.ic_record_voice_over_glassy,
        )
    }

    private enum class State {
        INITIAL,
        RECOGNITION,
        PROCESSING,
        READY
    }

}
