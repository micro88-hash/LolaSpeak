package com.lolaspeak.lolaspeak.modules.grammardetails.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.StringRes
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarDetailsHeaderBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.extensions.setText
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex

class GrammarDetailsHeaderAdapter(
    @StringRes private val titleRes: Int,
    private val originalText: String,
    private val recognizedText: String,
    private val correctedText: String,
    private val incorrectMeaning: Boolean,
    private val mistakeIndices: List<WordIndex>,
    private val improvedIndices: List<WordIndex>,
    private val onCloseClicked: () -> Unit,
    private val onFavoritesClicked: () -> Unit
) : RecyclerView.Adapter<GrammarDetailsHeaderAdapter.HeaderViewHolder>() {

    override fun getItemCount(): Int = 1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeaderViewHolder {
        val binding = GrammarDetailsHeaderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return HeaderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HeaderViewHolder, position: Int) {
        holder.bind()
    }

    inner class HeaderViewHolder(
        private val binding: GrammarDetailsHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.closeButton.setOnClickListener { onCloseClicked() }
            binding.favoritesButton.setOnClickListener { view ->
                view.performHapticFeedback()
                onFavoritesClicked()
            }
            itemView.context?.let { context ->
                binding.favoritesButton.background = BackgroundFactory.secondaryButton(context)
            }
        }

        fun bind() {
            val context = binding.root.context ?: return
            binding.titleLabel.setText(titleRes)

            val hasOriginal = originalText.isNotEmpty()
            binding.favoritesButton.visibility = if (hasOriginal) View.VISIBLE else View.GONE
            binding.originalTextView.visibility = if (hasOriginal) View.VISIBLE else View.GONE
            binding.originalTextView.text = originalText

            if (incorrectMeaning) {
                binding.recognizedTextView.text = recognizedText
                binding.recognizedTextView.setTextColor(
                    ContextCompat.getColor(context, R.color.text_label01)
                )
                binding.correctedTextView.text = correctedText
                binding.correctedTextView.setTextColor(
                    ContextCompat.getColor(context, R.color.warnings_green)
                )
            } else {
                binding.recognizedTextView.setText(
                    recognizedText,
                    mistakeIndices,
                    R.color.warnings_red
                )
                binding.correctedTextView.setText(
                    correctedText,
                    improvedIndices,
                    R.color.warnings_green
                )
            }
        }
    }
}
