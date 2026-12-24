package com.lolaspeak.lolaspeak.modules.wordspractice.adapters

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.graphics.PorterDuff
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.airbnb.lottie.LottieDrawable
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPairsAudioOptionBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordspractice.model.SingleChoiceOption

class SingleChoiceAudioAdapter(
    private val allowTwoLinesText: Boolean,
    private val onOptionSelected: (Int) -> Unit,
) : ListAdapter<SingleChoiceOption, RecyclerView.ViewHolder>(SingleChoiceOptionDiffCallBack()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = WordsPairsAudioOptionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false,
        )
        return SingleChoiceOptionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as SingleChoiceOptionViewHolder).bind(getItem(position))
    }

    inner class SingleChoiceOptionViewHolder(
        private val binding: WordsPairsAudioOptionBinding,
    ) : RecyclerView.ViewHolder(binding.root) {

        private val normalBackground: Drawable
        private val selectedBackground: Drawable
        private val correctBackground: Drawable
        private val incorrectBackground: Drawable
        private val waveImageList = listOf(
            R.drawable.audio_wave_short_1,
            R.drawable.audio_wave_short_2,
            R.drawable.audio_wave_short_3,
            R.drawable.audio_wave_short_4,
            R.drawable.audio_wave_short_5,
        )
        private var currentState = SingleChoiceOption.State.NORMAL

        init {
            val context = itemView.context
            normalBackground = BackgroundFactory.listItemNormal(context)
            selectedBackground = BackgroundFactory.listItemSelected(context)
            correctBackground = BackgroundFactory.listItemCorrect(context)
            incorrectBackground = BackgroundFactory.listItemIncorrect(context)
            binding.waveAnimation.setDbAnimation("audio_wave_medium.json")
            binding.waveAnimation.repeatMode = LottieDrawable.RESTART
            binding.waveAnimation.repeatCount = -1
        }

        fun bind(item: SingleChoiceOption) {
            itemView.setOnClickListener { onOptionClick(item.id) }
            binding.optionText.maxLines =
                if (allowTwoLinesText && item.word.contains(' ')) 2 else 1
            binding.optionText.text = item.word
            binding.waveImage.setImageResource(waveImageList[item.position % waveImageList.size])
            bindOptionState(item.state)
        }

        private fun onOptionClick(id: Int) {
            if (currentState == SingleChoiceOption.State.NORMAL ||
                currentState == SingleChoiceOption.State.SELECTED
            ) {
                itemView.performHapticFeedback()
                onOptionSelected(id)
            }
        }

        fun bindOptionState(state: SingleChoiceOption.State) {
            currentState = state
            val context = itemView.context ?: return

            when (state) {
                SingleChoiceOption.State.NORMAL -> {
                    itemView.background = normalBackground
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 1f
                    binding.waveImage.setColorFilter(
                        ContextCompat.getColor(context, R.color.text_label03),
                        PorterDuff.Mode.SRC_IN,
                    )
                }
                SingleChoiceOption.State.SELECTED_PLAYING -> {
                    itemView.background = selectedBackground
                    binding.waveAnimation.postDelayed({
                        binding.waveAnimation.alpha = 1f
                        binding.waveAnimation.progress = 0f
                        binding.waveAnimation.playAnimation()
                        binding.waveImage.alpha = 0f
                    }, 100L)
                }
                SingleChoiceOption.State.SELECTED -> {
                    itemView.background = selectedBackground
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 1f
                    binding.waveImage.setColorFilter(
                        ContextCompat.getColor(context, R.color.text_label03),
                        PorterDuff.Mode.SRC_IN,
                    )
                }
                SingleChoiceOption.State.SELECTED_CORRECT_WAVE -> {
                    itemView.background = correctBackground
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 1f
                    binding.waveImage.setColorFilter(
                        ContextCompat.getColor(context, R.color.warnings_green),
                        PorterDuff.Mode.SRC_IN,
                    )
                }
                SingleChoiceOption.State.SELECTED_CORRECT_TEXT -> {
                    itemView.background = correctBackground
                    binding.optionText.alpha = 1f
                    binding.optionText.setTextColor(context.getColor(R.color.warnings_green))
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 0f
                }
                SingleChoiceOption.State.SELECTED_INCORRECT -> {
                    itemView.background = incorrectBackground
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 1f
                    binding.waveImage.setColorFilter(
                        ContextCompat.getColor(context, R.color.warnings_red),
                        PorterDuff.Mode.SRC_IN,
                    )
                }
                SingleChoiceOption.State.CORRECT -> {
                    itemView.background = correctBackground
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 0f
                }
                SingleChoiceOption.State.DISABLED_TEXT -> {
                    itemView.background = normalBackground
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 0f
                }
                SingleChoiceOption.State.DISABLED_WAVE -> {
                    itemView.background = normalBackground
                    binding.waveAnimation.alpha = 0f
                    binding.waveAnimation.pauseAnimation()
                    binding.waveImage.alpha = 1f
                    binding.waveImage.setColorFilter(
                        ContextCompat.getColor(context, R.color.text_label03),
                        PorterDuff.Mode.SRC_IN,
                    )
                }
            }
        }
    }

    private class SingleChoiceOptionDiffCallBack : DiffUtil.ItemCallback<SingleChoiceOption>() {
        override fun areItemsTheSame(
            oldItem: SingleChoiceOption,
            newItem: SingleChoiceOption,
        ): Boolean = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: SingleChoiceOption,
            newItem: SingleChoiceOption,
        ): Boolean = oldItem == newItem
    }
}
