package com.lolaspeak.lolaspeak.modules.estimatedresults.adapter

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.EstimatedResultItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.estimatedresults.adapter.EstimatedResultItemAdapter
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem
class EstimatedResultItemAdapter {
    private var xi: ,
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: EstimatedResultItemBinding = EstimatedResultItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return EstimatedResultItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: EstimatedResultItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((EstimatedResultItemViewHolder) holder).bind(item)
    }
    fun EstimatedResultItemViewHolder(estimatedResultItemAdapter: EstimatedResultItemAdapter, binding: EstimatedResultItemBinding): public {
        super(binding.getRoot())
        this$0 = estimatedResultItemAdapter
        binding = binding
        val root: ConstraintLayout = binding.getRoot()
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        root.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: EstimatedResultItem): Unit {
        item = item
        val context: Context = binding.getRoot().getContext()
        if (context == null) {
        return
        val estimatedResultItemBinding: EstimatedResultItemBinding = binding
        estimatedResultItemBinding.periodText.setText(context.getString(item.getPeriodRes(), Integer.valueOf(item.getPeriodValue())))
        if (item.getResultValue() != 0) {
        estimatedResultItemBinding.resultDescriptionLastText.setVisibility(8)
        estimatedResultItemBinding.resultValueText.setVisibility(0)
        estimatedResultItemBinding.resultDescriptionText.setVisibility(0)
        estimatedResultItemBinding.resultValueText.setText(String.valueOf(item.getResultValue()))
        estimatedResultItemBinding.resultDescriptionText.setText(context.getResources().getQuantityString(item.getResultDescription(), item.getResultValue()))
        } else {
        estimatedResultItemBinding.resultDescriptionLastText.setVisibility(0)
        estimatedResultItemBinding.resultValueText.setVisibility(8)
        estimatedResultItemBinding.resultDescriptionText.setVisibility(8)
        estimatedResultItemBinding.coverImage.setImageResource(item.getCoverImage())
        estimatedResultItemBinding.learnToText.setText(item.getLearnToText())
    }
    fun playAnimation(): Unit {
        if (animationPlayed) {
        return
        animationPlayed = true
        val estimatedResultItemBinding: EstimatedResultItemBinding = binding
        estimatedResultItemBinding.resultDescriptionText.animate().alpha(1.0f).setDuration(200L).withLayer().start()
        estimatedResultItemBinding.resultValueText.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).withLayer().withEndAction(Runnable() {                 override // java.lang.Runnable
        void run() {
        EstimatedResultItemAdapter.EstimatedResultItemViewHolder.playAnimation$lambda$0$0(EstimatedResultItemAdapter.EstimatedResultItemViewHolder.this, estimatedResultItemBinding)
        }).start()
        estimatedResultItemBinding.resultDescriptionLastText.animate().alpha(1.0f).setDuration(200L).withLayer().withEndAction(Runnable() {                 override // java.lang.Runnable
        void run() {
        EstimatedResultItemAdapter.EstimatedResultItemViewHolder.playAnimation$lambda$0$1(EstimatedResultItemBinding.this, this)
        }).start()
    }
    private var textView: TextView
    private var estimatedResultItem: EstimatedResultItem
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        EstimatedResultItemAdapter.EstimatedResultItemViewHolder.playAnimation$lambda$0$1$0(EstimatedResultItemAdapter.EstimatedResultItemViewHolder.this, estimatedResultItemBinding)
    }
    private var textView: TextView
    private var estimatedResultItem: EstimatedResultItem
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: EstimatedResultItem, newItem: EstimatedResultItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
