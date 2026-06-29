package com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingTopicHeaderBinding
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryHeaderAdapter
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function0
class FreeSpeakingCategoryHeaderAdapter {
    private var xi: ,
    private var isMyItems: Boolean
    private val onCloseClickListener: Function0<Unit>
    private var titleText: String
    fun getItemCount(): Int {
        return 1
    }
    fun FreeSpeakingCategoryHeaderAdapter(onCloseClickListener: Function0<Unit>): public {
        onCloseClickListener = onCloseClickListener
        imageUrl = ""
        titleText = ""
    }
    fun setData(image: String, text: String): Unit {
        imageUrl = image
        titleText = text
        isMyItems = false
        notifyItemChanged(0)
    }
    fun setIsMyItems(): Unit {
        imageUrl = ""
        titleText = ""
        isMyItems = true
        notifyItemChanged(0)
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FreeSpeakingTopicHeaderBinding = FreeSpeakingTopicHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        ((ViewHolder) holder).bind()
    }
    fun ViewHolder(freeSpeakingCategoryHeaderAdapter: FreeSpeakingCategoryHeaderAdapter, binding: FreeSpeakingTopicHeaderBinding): public {
        super(binding.getRoot())
        this$0 = freeSpeakingCategoryHeaderAdapter
        binding = binding
        binding.closeButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingCategoryHeaderAdapter.ViewHolder._init_$lambda$0(FreeSpeakingCategoryHeaderAdapter.this, view)
        })
    }
    fun bind(): Unit {
        val freeSpeakingTopicHeaderBinding: FreeSpeakingTopicHeaderBinding = binding
        val freeSpeakingCategoryHeaderAdapter: FreeSpeakingCategoryHeaderAdapter = this$0
        if (!freeSpeakingCategoryHeaderAdapter.isMyItems) {
        if (freeSpeakingCategoryHeaderAdapter.imageUrl.length() > 0) {
        freeSpeakingTopicHeaderBinding.iconImage.setVisibility(0)
        val iconImage: ImageView = freeSpeakingTopicHeaderBinding.iconImage
        Intrinsics.checkNotNullExpressionValue(iconImage, "iconImage")
        DownloadImageTask.execute$default(DownloadImageTask(iconImage), freeSpeakingCategoryHeaderAdapter.imageUrl, null, 2, null)
        } else {
        freeSpeakingTopicHeaderBinding.iconImage.setVisibility(8)
        freeSpeakingTopicHeaderBinding.titleLabel.setText(freeSpeakingCategoryHeaderAdapter.titleText)
        return
        freeSpeakingTopicHeaderBinding.iconImage.setVisibility(0)
        freeSpeakingTopicHeaderBinding.iconImage.setImageResource(R.drawable.my_topics_free_speaking_logo)
        freeSpeakingTopicHeaderBinding.titleLabel.setText(R.string.chats_list_my_topics)
    }
}
