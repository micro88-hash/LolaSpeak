package com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingTopicHeaderBinding
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class FreeSpeakingCategoryHeaderAdapter(
    private val onCloseClickListener: () -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var imageUrl: String = ""
    private var titleText: String = ""
    private var isMyItems: Boolean = false

    fun setData(image: String, text: String) {
        imageUrl = image
        titleText = text
        isMyItems = false
        notifyItemChanged(0)
    }

    fun setIsMyItems() {
        imageUrl = ""
        titleText = ""
        isMyItems = true
        notifyItemChanged(0)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val binding = FreeSpeakingTopicHeaderBinding.inflate(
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
        private val binding: FreeSpeakingTopicHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.closeButton.setOnClickListener {
                onCloseClickListener()
            }
        }

        fun bind() {
            if (isMyItems) {
                binding.iconImage.visibility = View.VISIBLE
                binding.iconImage.setImageResource(R.drawable.my_topics_free_speaking_logo)
                binding.titleLabel.setText(R.string.chats_list_my_topics)
                return
            }
            if (imageUrl.isNotEmpty()) {
                binding.iconImage.visibility = View.VISIBLE
                DownloadImageTask(binding.iconImage).execute(imageUrl)
            } else {
                binding.iconImage.visibility = View.GONE
            }
            binding.titleLabel.text = titleText
        }
    }
}
