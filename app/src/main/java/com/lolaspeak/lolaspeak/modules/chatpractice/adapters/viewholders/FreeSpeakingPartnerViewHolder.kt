package com.lolaspeak.lolaspeak.modules.chatpractice.adapters.viewholders

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import androidx.constraintlayout.widget.ConstraintLayout
import com.airbnb.lottie.LottieDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.ChatFreeSpeakingPartnerMessageBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.chatpractice.adapters.ChatMessageAdapter
import com.lolaspeak.lolaspeak.modules.chatpractice.model.ChatMessageItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FreeSpeakingPartnerViewHolder(
    private val binding: ChatFreeSpeakingPartnerMessageBinding,
    private val adapter: ChatMessageAdapter,
) : ChatMessageAdapter.ChatItemViewHolder(binding.root),
    ChatMessageAdapter.TranslatableChatItemViewHolder,
    ChatMessageAdapter.EnabledStateChatItemViewHolder,
    ChatMessageAdapter.StopPlayingChatItemViewHolder,
    ChatMessageAdapter.ShowAudioOnlyChatItemViewHolder,
    ChatMessageAdapter.TextToSpeechItemViewHolder {

    private val mainHandler = Handler(Looper.getMainLooper())
    private var item: ChatMessageItem? = null
    private var isTextToSpeechPlaying = false
    private var translationButtonHold = false

    init {
        if (itemView.context != null) {
            binding.textMessageContainer.background =
                BackgroundFactory.chatPartnerMessage(itemView.context)
        }
        binding.playMediaButton.setOnClickListener {
            binding.playMediaButton.performHapticFeedback()
            toggleTextToSpeech()
        }
        binding.playMediaAnimation.apply {
            setDbAnimation("PlayBack_wave.json")
            repeatMode = LottieDrawable.RESTART
            repeatCount = LottieDrawable.INFINITE
        }
        binding.favoritesButton.setOnClickListener {
            binding.favoritesButton.performHapticFeedback()
            if (adapter.interactionsEnabled) {
                adapter.onFavoritesClicked(bindingAdapterPosition)
            }
        }
        binding.translateButton.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    if (adapter.interactionsEnabled) {
                        binding.translateButton.performHapticFeedback()
                        translationButtonHold = true
                        val translation = item?.translation
                        if (translation.isNullOrEmpty()) {
                            adapter.onTranslationRequested(bindingAdapterPosition)
                            binding.translateAnimation.apply {
                                setDbAnimation("translation_downloading.json")
                                repeatMode = LottieDrawable.RESTART
                                repeatCount = LottieDrawable.INFINITE
                                playAnimation()
                            }
                        } else {
                            binding.messageTextView.visibility = View.GONE
                            binding.messageWaveContainer.visibility = View.GONE
                            binding.translationTextView.visibility = View.VISIBLE
                        }
                    }
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    binding.translateButton.performHapticFeedback()
                    translationButtonHold = false
                    updateShowAudioOnlyState()
                    binding.translationTextView.visibility = View.GONE
                }
            }
            view.onTouchEvent(event)
        }
        binding.messageWaveImage.setImageResource(
            listOf(
                R.drawable.audio_wave_long_1,
                R.drawable.audio_wave_long_2,
                R.drawable.audio_wave_long_3,
                R.drawable.audio_wave_long_4,
                R.drawable.audio_wave_long_5,
            ).random(),
        )
        binding.messageWaveAnimation.apply {
            setDbAnimation("audio_wave_long.json")
            repeatMode = LottieDrawable.RESTART
            repeatCount = LottieDrawable.INFINITE
            clipToCompositionBounds = false
        }
        binding.messageWaveContainer.setOnClickListener {
            binding.messageWaveContainer.performHapticFeedback()
            toggleTextToSpeech()
        }
    }

    override fun onTranslationReady() {
        binding.translateAnimation.cancelAnimation()
        binding.translateAnimation.setDbAnimation("translation_downloaded_animation.json")
        binding.translateAnimation.repeatCount = 0
        binding.translateAnimation.playAnimation()
        val translation = item?.translation
        if (translation.isNullOrEmpty()) return
        binding.translationTextView.text = translation
        if (translationButtonHold) {
            binding.messageTextView.visibility = View.GONE
            binding.messageWaveContainer.visibility = View.GONE
            binding.translationTextView.visibility = View.VISIBLE
        }
    }

    override fun bind(item: ChatMessageItem) {
        this.item = item
        binding.messageTextView.text = item.text
        binding.translationTextView.text = item.translation
        binding.favoritesButton.visibility =
            if (item.showFavorites) View.VISIBLE else View.GONE
        binding.translateButton.visibility =
            if (item.translationsEnabled) View.VISIBLE else View.GONE
        binding.translateAnimation.cancelAnimation()
        binding.translateAnimation.visibility = View.VISIBLE
        binding.translateAnimation.repeatCount = 0
        binding.translateAnimation.setDbAnimation(
            if (item.translation.isNotEmpty()) {
                "translation_downloaded_static.json"
            } else {
                "translation_initial_static.json"
            },
        )
        setEnabledState(adapter.isEnabled)
        val partnerImage = item.freeSpeakingPartnerImage
        if (partnerImage.isEmpty()) {
            binding.partnerImageContainer.visibility = View.GONE
        } else {
            binding.partnerImageContainer.visibility = View.VISIBLE
            DownloadImageTask(binding.partnerImage).execute(partnerImage)
        }
        if (partnerImage.isEmpty() || !item.translationsEnabled) {
            val partnerParams =
                binding.partnerImageContainer.layoutParams as ConstraintLayout.LayoutParams
            partnerParams.width = 0
            binding.partnerImageContainer.layoutParams = partnerParams
            val playParams =
                binding.playMediaButton.layoutParams as ConstraintLayout.LayoutParams
            playParams.width = 0
            binding.playMediaButton.layoutParams = playParams
            val favoritesParams =
                binding.favoritesButton.layoutParams as ConstraintLayout.LayoutParams
            favoritesParams.width = 0
            binding.favoritesButton.layoutParams = favoritesParams
            val translateParams =
                binding.translateButton.layoutParams as ConstraintLayout.LayoutParams
            translateParams.width = 0
            binding.translateButton.layoutParams = translateParams
        } else {
            val partnerParams =
                binding.partnerImageContainer.layoutParams as ConstraintLayout.LayoutParams
            partnerParams.width = adapter.dp64
            binding.partnerImageContainer.layoutParams = partnerParams
            val playParams =
                binding.playMediaButton.layoutParams as ConstraintLayout.LayoutParams
            playParams.width = adapter.dp64
            binding.playMediaButton.layoutParams = playParams
            val favoritesParams =
                binding.favoritesButton.layoutParams as ConstraintLayout.LayoutParams
            favoritesParams.width = adapter.dp64
            binding.favoritesButton.layoutParams = favoritesParams
            val translateParams =
                binding.translateButton.layoutParams as ConstraintLayout.LayoutParams
            translateParams.width = adapter.dp64
            binding.translateButton.layoutParams = translateParams
        }
        if (item.autoplay) {
            mainHandler.postDelayed({
                adapter.onMessagePlaybackCompleted(bindingAdapterPosition)
                playTextToSpeech()
            }, 500L)
        }
    }

    override fun stopPlaying(excludingIndex: Int) {
        if (excludingIndex != bindingAdapterPosition) {
            stopTextToSpeech()
        }
    }

    override fun onTtsCompleted() {
        if (isTextToSpeechPlaying) {
            isTextToSpeechPlaying = false
            updateMediaButtonState()
            adapter.onFreeSpeakingPartnerAudioCompleted()
        }
    }

    override fun setEnabledState(enabled: Boolean) {
        val currentItem = item ?: return
        if (currentItem.autoplay) return
        binding.playMediaButton.alpha = if (enabled) 1f else 0.5f
        binding.favoritesButton.alpha = if (enabled) 1f else 0.5f
        binding.translateButton.alpha = if (enabled) 0.8f else 0.5f
    }

    private fun toggleTextToSpeech() {
        if (isTextToSpeechPlaying) {
            stopTextToSpeech()
            adapter.onFreeSpeakingPartnerAudioCompleted()
        } else {
            playTextToSpeech()
        }
    }

    private fun playTextToSpeech() {
        val currentItem = item ?: return
        if (!adapter.interactionsEnabled) return
        adapter.onAudioPlay(bindingAdapterPosition)
        isTextToSpeechPlaying = true
        updateMediaButtonState()
        adapter.onTtsPlayRequested(currentItem.text)
    }

    private fun stopTextToSpeech() {
        if (!isTextToSpeechPlaying) return
        isTextToSpeechPlaying = false
        updateMediaButtonState()
        adapter.onTtsStopRequested()
    }

    private fun updateMediaButtonState() {
        mainHandler.post {
            if (isTextToSpeechPlaying) {
                binding.playMediaImage.setImageResource(R.drawable.ic_sound_no_wave_glassy)
                binding.playMediaAnimation.visibility = View.VISIBLE
                binding.playMediaAnimation.playAnimation()
                binding.messageWaveImage.visibility = View.GONE
                binding.messageWaveAnimation.visibility = View.VISIBLE
                binding.messageWaveAnimation.playAnimation()
            } else {
                binding.playMediaImage.setImageResource(R.drawable.ic_sound_glassy)
                binding.playMediaAnimation.visibility = View.GONE
                binding.playMediaAnimation.pauseAnimation()
                binding.playMediaAnimation.progress = 0f
                binding.messageWaveImage.visibility = View.VISIBLE
                binding.messageWaveAnimation.visibility = View.INVISIBLE
                binding.messageWaveAnimation.pauseAnimation()
                binding.messageWaveAnimation.progress = 0f
            }
        }
    }

    override fun updateShowAudioOnlyState() {
        val currentItem = item
        if (currentItem != null && currentItem.showAudioOnly) {
            binding.messageTextView.visibility = View.GONE
            binding.messageWaveContainer.visibility = View.VISIBLE
        } else {
            binding.messageTextView.visibility = View.VISIBLE
            binding.messageWaveContainer.visibility = View.GONE
        }
    }
}
