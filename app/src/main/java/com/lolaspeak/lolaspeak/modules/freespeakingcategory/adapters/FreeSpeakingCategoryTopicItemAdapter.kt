package com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingCategoryTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.adapters.FreeSpeakingCategoryTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FreeSpeakingCategoryTopicItemAdapter {
    private var xi: ,
    fun FreeSpeakingCategoryTopicItemAdapter(onItemClicked: Function1<FreeSpeakingCategoryTopicItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FreeSpeakingCategoryTopicItemBinding = FreeSpeakingCategoryTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FreeSpeakingCategoryTopicItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ViewHolder) holder).bind(item)
    }
    fun ViewHolder(freeSpeakingCategoryTopicItemAdapter: FreeSpeakingCategoryTopicItemAdapter, binding: FreeSpeakingCategoryTopicItemBinding): public {
        super(binding.getRoot())
        this$0 = freeSpeakingCategoryTopicItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: FreeSpeakingCategoryTopicItem): Unit {
        val view: View = itemView
        val freeSpeakingCategoryTopicItemAdapter: FreeSpeakingCategoryTopicItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        FreeSpeakingCategoryTopicItemAdapter.ViewHolder.bind$lambda$0(FreeSpeakingCategoryTopicItemAdapter.this, item, view2)
        })
        val freeSpeakingCategoryTopicItemBinding: FreeSpeakingCategoryTopicItemBinding = binding
        val topicImage: ShapeableImageView = freeSpeakingCategoryTopicItemBinding.topicImage
        Intrinsics.checkNotNullExpressionValue(topicImage, "topicImage")
        DownloadImageTask.execute$default(DownloadImageTask(topicImage), item.getImage(), null, 2, null)
        freeSpeakingCategoryTopicItemBinding.topicDescription.setText(item.getDescription())
        if (item.getAvailable()) {
        freeSpeakingCategoryTopicItemBinding.lockIcon.setVisibility(8)
        freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setVisibility(0)
        freeSpeakingCategoryTopicItemBinding.topicGoalsStar.setVisibility(0)
        freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setDashCount(item.getTotalTopics())
        freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setProgress(item.getCompletedTopics())
        freeSpeakingCategoryTopicItemBinding.topicGoalsStar.setImageResource(item.getCompletedTopics() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label02)
        return
        freeSpeakingCategoryTopicItemBinding.lockIcon.setVisibility(0)
        freeSpeakingCategoryTopicItemBinding.topicGoalsProgress.setVisibility(8)
        freeSpeakingCategoryTopicItemBinding.topicGoalsStar.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FreeSpeakingCategoryTopicItem, newItem: FreeSpeakingCategoryTopicItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
