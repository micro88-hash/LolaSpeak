package com.lolaspeak.lolaspeak.modules.journeysettings.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.CompoundButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.JourneySettingsListItemBinding
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journeysettings.adapters.JourneySettingsItemAdapter
import com.lolaspeak.lolaspeak.modules.journeysettings.model.JourneySettingsItem
import kotlin.Unit
import kotlin.jvm.functions.Function2
class JourneySettingsItemAdapter {
    private var xi: ,
    fun JourneySettingsItemAdapter(onItemChanged: Function2<JourneySettingsItem, Boolean, Unit>): public {
        super(ItemDiffCallBack())
        onItemChanged = onItemChanged
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: JourneySettingsListItemBinding = JourneySettingsListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return JourneySettingsItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: JourneySettingsItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((JourneySettingsItemViewHolder) holder).bind(item)
    }
    fun JourneySettingsItemViewHolder(journeySettingsItemAdapter: JourneySettingsItemAdapter, binding: JourneySettingsListItemBinding): public {
        super(binding.getRoot())
        this$0 = journeySettingsItemAdapter
        binding = binding
    }
    fun bind(item: JourneySettingsItem): Unit {
        int titleTextRes
        val journeySettingsListItemBinding: JourneySettingsListItemBinding = binding
        val journeySettingsItemAdapter: JourneySettingsItemAdapter = this$0
        journeySettingsListItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8)
        journeySettingsListItemBinding.typeSwitch.setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener() {                 override // android.widget.CompoundButton.OnCheckedChangeListener
        void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        JourneySettingsItemAdapter.JourneySettingsItemViewHolder.bind$lambda$0$0(JourneySettingsItem.this, journeySettingsItemAdapter, compoundButton, z)
        })
        journeySettingsListItemBinding.typeSwitch.setChecked(!item.getDisabled())
        val textView: TextView = journeySettingsListItemBinding.typeTextView
        if (item.getItemType() == JourneyItemType.WORDS) {
        titleTextRes = R.string.content_kind_settings_words
        } else {
        titleTextRes = item.getItemType().getTitleTextRes()
        textView.setText(titleTextRes)
        journeySettingsListItemBinding.typeTextView.setCompoundDrawablesRelativeWithIntrinsicBounds(item.getItemType().getIcon24Res(), 0, 0, 0)
        if (itemView.getContext() != null) {
        journeySettingsListItemBinding.typeTextView.setTextColor(itemView.getContext().getColor(item.getItemType().getTitleColorRes()))
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: JourneySettingsItem, newItem: JourneySettingsItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
