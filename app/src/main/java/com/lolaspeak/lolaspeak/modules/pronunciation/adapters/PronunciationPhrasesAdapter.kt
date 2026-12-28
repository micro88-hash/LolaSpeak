package com.lolaspeak.lolaspeak.modules.pronunciation.adapters

import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView
import com.lolaspeak.lolaspeak.databinding.PronunciationPhraseCardBinding
import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.setText
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import kotlin.math.roundToInt

class PronunciationPhrasesAdapter(
    private val phrases: List<PronunciationPhraseItem>,
    private val translationsEnabled: Boolean,
) : RecyclerView.Adapter<PronunciationPhrasesAdapter.ViewHolder>() {

    private var onFavoritesClicked: (() -> Unit)? = null
    private var onNativeSpeakerNormal: (() -> Unit)? = null
    private var onNativeSpeakerSlow: (() -> Unit)? = null
    private var onNativeSpeakerPaused: (() -> Unit)? = null
    private var onNativeSpeakerStopped: (() -> Unit)? = null
    private var onTranslationViewed: (() -> Unit)? = null
    private var onWordClicked: ((String) -> Unit)? = null

    fun setOnFavoritesClicked(listener: () -> Unit) {
        onFavoritesClicked = listener
    }

    fun setOnNativeSpeakerNormal(listener: () -> Unit) {
        onNativeSpeakerNormal = listener
    }

    fun setOnNativeSpeakerSlow(listener: () -> Unit) {
        onNativeSpeakerSlow = listener
    }

    fun setOnNativeSpeakerPaused(listener: () -> Unit) {
        onNativeSpeakerPaused = listener
    }

    fun setOnNativeSpeakerStopped(listener: () -> Unit) {
        onNativeSpeakerStopped = listener
    }

    fun setOnTranslationViewed(listener: () -> Unit) {
        onTranslationViewed = listener
    }

    fun setOnWordClicked(listener: (String) -> Unit) {
        onWordClicked = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = PronunciationPhraseCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(phrases[position])
    }

    override fun getItemCount(): Int = phrases.size

    override fun onViewRecycled(holder: ViewHolder) {
        super.onViewRecycled(holder)
        holder.releaseResources()
    }

    inner class ViewHolder(
        private val binding: PronunciationPhraseCardBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            itemView.context?.let { context ->
                itemView.background = BackgroundFactory.cardViewNormal(context)
            }
            binding.favoritesButton.setOnClickListener {
                onFavoritesClicked?.invoke()
            }
            binding.phraseText.setWordClickListener { word, _ ->
                onWordClicked?.invoke(word)
            }
            binding.pronunciationPlayer.setNormalPlaybackButtonIcons(
                R.drawable.ic_sound_glassy,
                R.drawable.ic_stop_glassy,
                1f,
            )
            binding.pronunciationPlayer.setSlowPlaybackButtonIcons(
                R.drawable.ic_snail_glassy,
                R.drawable.ic_stop_glassy,
                1f,
            )
            binding.pronunciationPlayer.setOnPlayerStateChanged { state ->
                when (state) {
                    NativeSpeakerPlayer.PlayerState.PLAYING_NORMALLY -> onNativeSpeakerNormal?.invoke()
                    NativeSpeakerPlayer.PlayerState.PLAYING_SLOWLY -> onNativeSpeakerSlow?.invoke()
                    NativeSpeakerPlayer.PlayerState.PAUSED_IN_NORMAL_MODE,
                    NativeSpeakerPlayer.PlayerState.PAUSED_IN_SLOW_MODE -> onNativeSpeakerPaused?.invoke()
                    NativeSpeakerPlayer.PlayerState.STOPPED -> onNativeSpeakerStopped?.invoke()
                }
            }
        }

        fun releaseResources() {
            binding.pronunciationPlayer.releaseResources()
        }

        /** The card shows the score ring instead of the mouth (a phrase that has a result). */
        var showsResult = false
            private set

        fun bind(phrase: PronunciationPhraseItem) {
            val processedResult = phrase.processedResult
            showsResult = processedResult != null
            if (processedResult == null) {
                binding.pronunciationProgress.setDuration(0)
                binding.pronunciationProgress.setProgress(0)
                binding.pronunciationProgress.visibility = View.INVISIBLE
                binding.phraseTranscription.text = phrase.model.transcription.cleaned
                showMouthPoster()
            } else {
                showPronunciationProgress(processedResult.score.roundToInt(), 0)
                binding.phraseTranscription.setPronunciationResult(processedResult)
            }

            val audio = phrase.model.audio
            if (audio.isNullOrEmpty()) {
                binding.pronunciationPlayer.setTtsData(phrase.model.text, "MALE")
            } else {
                binding.pronunciationPlayer.setAudioUrl(phrase.model.audio, phrase.model.text)
            }
            binding.phraseText.text = phrase.model.text
            binding.translateButton.visibility = if (translationsEnabled) View.VISIBLE else View.GONE
            binding.translateButton.setOnTouchListener { view, event ->
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        view.performHapticFeedback()
                        onTranslationViewed?.invoke()
                        binding.phraseText.text = phrase.model.translation
                        binding.phraseText.isEnabled = false
                    }
                    MotionEvent.ACTION_UP -> {
                        view.performHapticFeedback()
                        binding.phraseText.text = phrase.model.text
                        binding.phraseText.isEnabled = true
                    }
                }
                view.onTouchEvent(event)
            }
        }

        val videoTexture: TextureView
            get() = binding.videoTexture

        val transcriptionView: PronunciationTranscriptionView
            get() = binding.phraseTranscription

        val favoritesButton: ImageButton
            get() = binding.favoritesButton

        val translateButton: ImageButton
            get() = binding.translateButton

        fun showPronunciationProgress(progress: Int, duration: Int) {
            showsResult = true
            binding.imageView.visibility = View.INVISIBLE
            binding.videoTexture.visibility = View.INVISIBLE
            binding.pronunciationProgress.visibility = View.VISIBLE
            binding.pronunciationProgress.setDuration(duration)
            binding.pronunciationProgress.setProgress(progress)
        }

        /** The poster of the mouth clip: what is there until the video draws its first frame. */
        private fun showMouthPoster() {
            binding.imageView.visibility = View.VISIBLE
            binding.videoTexture.visibility = View.VISIBLE
            binding.imageView.setImageResource(R.drawable.video_mouth)
        }

        fun stopAudioPlayer() {
            binding.pronunciationPlayer.stop()
        }

        fun setTranscriptionResult(recognitionResult: ProcessedPronunciationResult) {
            binding.phraseTranscription.setPronunciationResult(recognitionResult)
        }

        fun setRecognitionPhrase(phrase: String, indices: List<WordIndex>) {
            binding.phraseText.setText(phrase, indices, R.color.text_label01)
        }

        fun clearRecognitionPhraseFormatting() {
            binding.phraseText.text = binding.phraseText.text.toString()
            binding.phraseText.setTextColor(
                ContextCompat.getColor(itemView.context, R.color.text_label01),
            )
        }

        fun clearTranscriptionFormatting() {
            binding.phraseTranscription.clearFormatting()
        }

        fun setPronunciationCardSoundsEnabled(value: Boolean) {
            binding.pronunciationPlayer.setEnabled(value)
            binding.phraseText.isEnabled = value
        }
    }
}
