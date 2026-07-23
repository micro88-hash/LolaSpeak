package com.lolaspeak.lolaspeak.modules.languages.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.LanguagesDescriptionViewBinding

class LanguagesDescriptionAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var descriptionText: String = ""

    fun setDescription(value: String) {
        descriptionText = value
        notifyItemChanged(0)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = LanguagesDescriptionViewBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        (holder as ViewHolder).bind()
    }

    override fun getItemCount(): Int = 1

    private inner class ViewHolder(
        private val binding: LanguagesDescriptionViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind() {
            binding.descriptionTextView.text = descriptionText
        }
    }
}
