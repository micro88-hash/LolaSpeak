package com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.JourneySectionsListItemBinding
import com.lolaspeak.lolaspeak.extensions.ImageViewExtKt
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.modules.journeysectionslist.adapters.JourneySectionsListItemAdapter
import com.lolaspeak.lolaspeak.modules.journeysectionslist.model.JourneySectionsListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class JourneySectionsListItemAdapter {
    private var k: ,
    fun JourneySectionsListItemAdapter(onItemClicked: Function1<JourneySectionsListItem, Unit>): public {
        super(WordsItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: JourneySectionsListItemBinding = JourneySectionsListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return JourneySectionsListItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: JourneySectionsListItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((JourneySectionsListItemViewHolder) holder).bind(item)
    }
    fun JourneySectionsListItemViewHolder(journeySectionsListItemAdapter: JourneySectionsListItemAdapter, binding: JourneySectionsListItemBinding): public {
        super(binding.getRoot())
        this$0 = journeySectionsListItemAdapter
        binding = binding
    }
    fun bind(item: JourneySectionsListItem): Unit {
        val journeySectionsListItemBinding: JourneySectionsListItemBinding = binding
        val journeySectionsListItemAdapter: JourneySectionsListItemAdapter = this$0
        journeySectionsListItemBinding.sectionDataContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneySectionsListItemAdapter.JourneySectionsListItemViewHolder.bind$lambda$0$0(JourneySectionsListItemAdapter.this, item, view)
        })
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val sectionImageView: ImageView = journeySectionsListItemBinding.sectionImageView
        Intrinsics.checkNotNullExpressionValue(sectionImageView, "sectionImageView")
        DownloadImageTask.execute$default(DownloadImageTask(sectionImageView), item.getImage(), null, 2, null)
        journeySectionsListItemBinding.sectionListLineView.setVisibility(getBindingAdapterPosition() == 0 ? 8 : 0)
        journeySectionsListItemBinding.sectionNameView.setText(item.getName())
        journeySectionsListItemBinding.lessonsCountView.setText(itemView.getResources().getQuantityString(R.plurals.common_plural_lessons, item.getTotalLessons(), Integer.valueOf(item.getTotalLessons())))
        journeySectionsListItemBinding.sectionDescriptionView.setText(item.getDescription())
        if (item.getState() == JourneySectionsListItem.State.LOCKED) {
        journeySectionsListItemBinding.sectionListLineView.setImageResource(R.drawable.journey_unit_line_locked)
        journeySectionsListItemBinding.sectionDataContainer.setBackgroundResource(R.drawable.bg_section_background_locked)
        journeySectionsListItemBinding.sectionGlowView.setImageResource(R.color.transparent)
        val sectionImageView2: ImageView = journeySectionsListItemBinding.sectionImageView
        Intrinsics.checkNotNullExpressionValue(sectionImageView2, "sectionImageView")
        ImageViewExtKt.grayScale(sectionImageView2, true)
        journeySectionsListItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label03))
        journeySectionsListItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label03))
        } else {
        journeySectionsListItemBinding.sectionListLineView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getTopLineResource(item.getPosition()))
        journeySectionsListItemBinding.sectionDataContainer.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(item.getPosition()))
        journeySectionsListItemBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(item.getPosition()))
        val sectionImageView3: ImageView = journeySectionsListItemBinding.sectionImageView
        Intrinsics.checkNotNullExpressionValue(sectionImageView3, "sectionImageView")
        ImageViewExtKt.grayScale(sectionImageView3, false)
        journeySectionsListItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label01))
        journeySectionsListItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label01))
        if (item.getState() == JourneySectionsListItem.State.COMPLETED) {
        journeySectionsListItemBinding.sectionCompletedView.setVisibility(0)
        journeySectionsListItemBinding.sectionCompletedView.setBackgroundTintList(ContextCompat.getColorStateList(context, JourneySectionResourcesHelper.INSTANCE.getColorResource(item.getPosition())))
        } else {
        journeySectionsListItemBinding.sectionCompletedView.setVisibility(8)
        if (item.getState() == JourneySectionsListItem.State.CURRENT) {
        journeySectionsListItemBinding.sectionProgressView.setVisibility(0)
        val completedLessons: Float = (item.getCompletedLessons() / item.getTotalLessons()) * 100
        if (Float.isNaN(completedLessons)) {
        completedLessons = 0.0f
        val sectionProgressView: GradientProgress = journeySectionsListItemBinding.sectionProgressView
        Intrinsics.checkNotNullExpressionValue(sectionProgressView, "sectionProgressView")
        GradientProgress.setProgress$default(sectionProgressView, completedLessons, 0L, null, 4, null)
        return
        journeySectionsListItemBinding.sectionProgressView.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: JourneySectionsListItem, newItem: JourneySectionsListItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
