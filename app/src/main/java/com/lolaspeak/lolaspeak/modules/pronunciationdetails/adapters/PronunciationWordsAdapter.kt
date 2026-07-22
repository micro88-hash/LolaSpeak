package com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters

import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PronunciationWordCardBinding
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem

class PronunciationWordsAdapter(
    private val items: List<PronunciationDetailsItem>,
    private val onPlayClicked: () -> Unit,
    private val onStopClicked: () -> Unit,
    private val onAddClicked: () -> Unit
) : RecyclerView.Adapter<PronunciationWordsAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = PronunciationWordCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int {
        return items.size
    }

    inner class ViewHolder(
        private val binding: PronunciationWordCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: PronunciationDetailsItem) {
            binding.wordTextView.text = item.word
            binding.transcriptionTextView.text = item.transcription
            applyRecognitionResults(item)
            binding.wordButtonPlay.setOnClickListener { onPlayClicked() }
            binding.wordButtonStop.setOnClickListener { onStopClicked() }
            binding.favoritesButton.visibility =
                if (item.availableInFavorites) View.VISIBLE else View.INVISIBLE
            binding.favoritesButton.setOnClickListener { onAddClicked() }
        }

        private fun applyRecognitionResults(item: PronunciationDetailsItem) {
            val context = itemView.context ?: return
            val green = ContextCompat.getColor(context, R.color.warnings_green)
            val yellow = ContextCompat.getColor(context, R.color.warnings_yellow)
            val red = ContextCompat.getColor(context, R.color.warnings_red)
            val none = ContextCompat.getColor(context, R.color.text_label04)
            val spannable = SpannableString(item.transcription)
            for (element in item.transcriptionElements) {
                val color = when (element.recognitionState) {
                    TranscriptionElementItem.RecognitionState.CORRECT -> green
                    TranscriptionElementItem.RecognitionState.ERROR -> yellow
                    TranscriptionElementItem.RecognitionState.INCORRECT -> red
                    TranscriptionElementItem.RecognitionState.NONE -> none
                }
                try {
                    spannable.setSpan(
                        ForegroundColorSpan(color),
                        element.startIndex - item.transcriptionStartIndex,
                        element.endIndex - item.transcriptionStartIndex,
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            binding.transcriptionTextView.setText(spannable, TextView.BufferType.SPANNABLE)
        }

        fun showPlayButton() {
            binding.wordButtonPlay.visibility = View.VISIBLE
            binding.wordButtonStop.visibility = View.GONE
        }

        fun showStopButton() {
            binding.wordButtonStop.visibility = View.VISIBLE
            binding.wordButtonPlay.visibility = View.GONE
        }
    }
}
