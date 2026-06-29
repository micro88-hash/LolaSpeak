package com.lolaspeak.lolaspeak.modules.journey.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneyNextSectionItemBinding
import com.lolaspeak.lolaspeak.extensions.ImageViewExtKt
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyNextSectionAdapter
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class JourneyNextSectionAdapter {
    private var k: ,
    private val onViewAllClicked: Function0<Unit>
    fun JourneyNextSectionAdapter(onItemClicked: Function1<JourneyNextSectionItem, Unit>, onViewAllClicked: Function0<Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
        onViewAllClicked = onViewAllClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: JourneyNextSectionItemBinding = JourneyNextSectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: JourneyNextSectionItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ViewHolder) holder).bind(item)
    }
    fun ViewHolder(journeyNextSectionAdapter: JourneyNextSectionAdapter, binding: JourneyNextSectionItemBinding): public {
        super(binding.getRoot())
        this$0 = journeyNextSectionAdapter
        binding = binding
    }
    fun bind(item: JourneyNextSectionItem): Unit {
        val journeyNextSectionItemBinding: JourneyNextSectionItemBinding = binding
        val journeyNextSectionAdapter: JourneyNextSectionAdapter = this$0
        journeyNextSectionItemBinding.sectionDataContainer.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneyNextSectionAdapter.ViewHolder.bind$lambda$0$0(JourneyNextSectionAdapter.this, item, view)
        })
        journeyNextSectionItemBinding.viewAllButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneyNextSectionAdapter.ViewHolder.bind$lambda$0$1(JourneyNextSectionAdapter.this, view)
        })
        val sectionImageView: ImageView = journeyNextSectionItemBinding.sectionImageView
        Intrinsics.checkNotNullExpressionValue(sectionImageView, "sectionImageView")
        DownloadImageTask.execute$default(DownloadImageTask(sectionImageView), item.getImage(), null, 2, null)
        journeyNextSectionItemBinding.sectionNameView.setText(item.getName())
        journeyNextSectionItemBinding.lessonsCountView.setText(itemView.getResources().getQuantityString(R.plurals.common_plural_lessons, item.getTotalLessons(), Integer.valueOf(item.getTotalLessons())))
        journeyNextSectionItemBinding.sectionDescriptionView.setText(item.getDescription())
        journeyNextSectionItemBinding.viewAllButton.setVisibility(item.getShowViewAllButton() ? 0 : 8)
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        if (item.getAvailable()) {
        journeyNextSectionItemBinding.sectionDataContainer.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(item.getPosition()))
        journeyNextSectionItemBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(item.getPosition()))
        val sectionImageView2: ImageView = journeyNextSectionItemBinding.sectionImageView
        Intrinsics.checkNotNullExpressionValue(sectionImageView2, "sectionImageView")
        ImageViewExtKt.grayScale(sectionImageView2, false)
        journeyNextSectionItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label01))
        journeyNextSectionItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label01))
        return
        journeyNextSectionItemBinding.sectionDataContainer.setBackgroundResource(R.drawable.bg_section_background_locked)
        journeyNextSectionItemBinding.sectionGlowView.setImageResource(R.color.transparent)
        val sectionImageView3: ImageView = journeyNextSectionItemBinding.sectionImageView
        Intrinsics.checkNotNullExpressionValue(sectionImageView3, "sectionImageView")
        ImageViewExtKt.grayScale(sectionImageView3, true)
        journeyNextSectionItemBinding.sectionNameView.setTextColor(context.getColor(R.color.text_label03))
        journeyNextSectionItemBinding.lessonsCountView.setTextColor(context.getColor(R.color.text_label03))
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: JourneyNextSectionItem, newItem: JourneyNextSectionItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
