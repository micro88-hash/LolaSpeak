package com.lolaspeak.lolaspeak.modules.practice.services

import android.graphics.Color
import android.view.View
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ActivityPracticeBinding
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState

class UIService(
    private val binding: ActivityPracticeBinding,
) : UIServiceInput {

    private var titleState = TitleState.HIDDEN
    private var translationState = TitleState.HIDDEN
    private var currentPracticeMode = PracticeMode.READ_SPEAK
    private var currentPracticeState = PracticeState.PLAYING
    private var nonePauseMode = false
    private val shuffleWidth = 0
    private val ANIMATION_DURATION = 300

    init {
        applyModifiers()
    }

    override fun setState(practiceState: PracticeState) {
        if (currentPracticeState == practiceState) {
            return
        }
        currentPracticeState = practiceState
        applyModifiers()
    }

    override fun setMode(practiceMode: PracticeMode) {
        if (currentPracticeMode == practiceMode) {
            return
        }
        currentPracticeMode = practiceMode
        applyModifiers()
    }

    override fun setNonePauseMode(nonePauseMode: Boolean) {
        if (this.nonePauseMode == nonePauseMode) {
            return
        }
        this.nonePauseMode = nonePauseMode
        applyModifiers()
    }

    override fun setSubtitlesState(titleState: TitleState, translationState: TitleState) {
        if (this.titleState == titleState && this.translationState == translationState) {
            return
        }
        this.titleState = titleState
        this.translationState = translationState
        applyModifiers()
    }

    private fun applyModifiers() {
        updateMic()
        updateTitles()
        updateFavoritesButton()
        updateAudioPlayInTitle()
        updateAudioWaveContainer()
        updateRecognitionProgressView()
        setRewindForwardState()
        updateModeLabel()
        updatePLayButton()
    }

    private fun updatePLayButton() {
        if (currentPracticeState == PracticeState.PAUSED) {
            binding.playButton.visibility = View.VISIBLE
        } else {
            binding.playButton.visibility = View.GONE
        }
    }

    private fun updateModeLabel() {
        if (!nonePauseMode) {
            binding.modeLabel.text = binding.modeLabel.context.resources
                .getString(currentPracticeMode.getStringResource())
                .replace("\n", "")
        } else {
            binding.modeLabel.visibility = View.GONE
        }
    }

    private fun updateRecognitionProgressView() {
        if (currentPracticeState == PracticeState.RECOGNITION) {
            binding.recognitionProgressContainer.visibility = View.VISIBLE
            binding.micAnimationContainer.visibility = View.VISIBLE
        } else {
            binding.recognitionProgressContainer.visibility = View.INVISIBLE
            binding.micAnimationContainer.visibility = View.INVISIBLE
        }
    }

    private fun updateAudioWaveContainer() {
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION &&
            currentPracticeMode == PracticeMode.LISTEN_SPEAK
        ) {
            binding.audioWaveContainer.visibility = View.VISIBLE
        } else {
            binding.audioWaveContainer.visibility = View.GONE
        }
    }

    private fun updateAudioPlayInTitle() {
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION &&
            !nonePauseMode &&
            currentPracticeMode != PracticeMode.LISTEN_SPEAK
        ) {
            binding.playAudioButton.visibility = View.VISIBLE
            binding.playAudioButton.isEnabled = true
            binding.subtitleView.isEnabled = true
        } else {
            binding.playAudioButton.visibility = View.INVISIBLE
            binding.playAudioButton.isEnabled = false
            binding.subtitleView.isEnabled = false
        }
    }

    private fun updateTitles() {
        if (titleState == TitleState.HIDDEN ||
            (currentPracticeMode == PracticeMode.LISTEN_SPEAK &&
                currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION)
        ) {
            binding.subtitleContainer.visibility = View.GONE
        } else {
            binding.subtitleContainer.visibility = View.VISIBLE
            if (titleState == TitleState.USER) {
                binding.subtitleContainer.setBackgroundResource(R.drawable.subtitles_background_white)
                binding.subtitleView.setTextColor(Color.parseColor("#121212"))
            } else {
                binding.subtitleContainer.setBackgroundResource(R.drawable.subtitles_background_black)
                binding.subtitleView.setTextColor(Color.parseColor("#808080"))
            }
        }
        if (translationState == TitleState.HIDDEN) {
            binding.subtitleTranslation.visibility = View.GONE
        } else {
            binding.subtitleTranslation.visibility = View.VISIBLE
        }
    }

    private fun updateMic() {
        if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
            binding.micButton.visibility = View.VISIBLE
            binding.micButton.isEnabled = true
        } else {
            binding.micButton.visibility = View.GONE
            binding.micButton.isEnabled = false
        }
    }

    private fun updateFavoritesButton() {
        if (titleState == TitleState.USER) {
            if (currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION) {
                binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_black_24)
                binding.favoritesButton.isEnabled = true
            } else {
                binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_gray_24)
                binding.favoritesButton.isEnabled = false
            }
        } else {
            binding.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_white_24)
            binding.favoritesButton.isEnabled = true
        }
    }

    private fun setRewindForwardState() {
        if (currentPracticeState == PracticeState.RECOGNITION ||
            currentPracticeState == PracticeState.WAITING_FOR_RECOGNITION
        ) {
            binding.rewindForward.isEnabled = false
        } else {
            binding.rewindForward.isEnabled = true
        }
    }
}
