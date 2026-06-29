package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingSelectedTopicItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingSelectedTopicItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingSelectedTopicItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FreeSpeakingSelectedTopicItemAdapter {
    private var k: ,
    fun FreeSpeakingSelectedTopicItemAdapter(onClick: Function1<Integer, Unit>): public {
        super(FreeSpeakingTopicDiffCallBack())
        onClick = onClick
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FreeSpeakingSelectedTopicItemBinding = FreeSpeakingSelectedTopicItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return FreeSpeakingSelectedTopicViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FreeSpeakingSelectedTopicItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((FreeSpeakingSelectedTopicViewHolder) holder).bind(item)
    }
    fun FreeSpeakingSelectedTopicViewHolder(freeSpeakingSelectedTopicItemAdapter: FreeSpeakingSelectedTopicItemAdapter, binding: FreeSpeakingSelectedTopicItemBinding): public {
        super(binding.getRoot())
        this$0 = freeSpeakingSelectedTopicItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: FreeSpeakingSelectedTopicItem): Unit {
        val view: View = itemView
        val freeSpeakingSelectedTopicItemAdapter: FreeSpeakingSelectedTopicItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        FreeSpeakingSelectedTopicItemAdapter.FreeSpeakingSelectedTopicViewHolder.bind$lambda$0(FreeSpeakingSelectedTopicItemAdapter.this, this, view2)
        })
        val freeSpeakingSelectedTopicItemBinding: FreeSpeakingSelectedTopicItemBinding = binding
        val freeSpeakingTopicImage: ImageView = freeSpeakingSelectedTopicItemBinding.freeSpeakingTopicImage
        Intrinsics.checkNotNullExpressionValue(freeSpeakingTopicImage, "freeSpeakingTopicImage")
        DownloadImageTask.execute$default(DownloadImageTask(freeSpeakingTopicImage), item.getImage(), null, 2, null)
        val freeSpeakingCategoryImage: ImageView = freeSpeakingSelectedTopicItemBinding.freeSpeakingCategoryImage
        Intrinsics.checkNotNullExpressionValue(freeSpeakingCategoryImage, "freeSpeakingCategoryImage")
        DownloadImageTask.execute$default(DownloadImageTask(freeSpeakingCategoryImage), item.getCategorySmallImage(), null, 2, null)
        freeSpeakingSelectedTopicItemBinding.freeSpeakingTopicDescription.setText(item.getDescription())
        freeSpeakingSelectedTopicItemBinding.freeSpeakingCategoryName.setText(item.getCategoryName())
        if (item.getAvailable()) {
        freeSpeakingSelectedTopicItemBinding.lockIcon.setVisibility(8)
        freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setVisibility(0)
        freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsStar.setVisibility(0)
        freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setDashCount(item.getGoalsCount())
        freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setProgress(item.getGoalsPassed())
        freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsStar.setImageResource(item.getGoalsPassed() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label02)
        return
        freeSpeakingSelectedTopicItemBinding.lockIcon.setVisibility(0)
        freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsProgress.setVisibility(8)
        freeSpeakingSelectedTopicItemBinding.freeSpeakingGoalsStar.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FreeSpeakingSelectedTopicItem, newItem: FreeSpeakingSelectedTopicItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
