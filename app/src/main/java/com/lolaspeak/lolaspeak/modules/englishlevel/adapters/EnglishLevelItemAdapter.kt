package com.lolaspeak.lolaspeak.modules.englishlevel.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.EnglishLevelItemBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.englishlevel.adapters.EnglishLevelItemAdapter
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
class EnglishLevelItemAdapter : ListAdapter<EnglishLevelItem, ViewHolder> {
    private var xi: ,
    fun EnglishLevelItemAdapter(onItemSelected: Function1<EnglishLevelItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: EnglishLevelItemBinding = EnglishLevelItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: EnglishLevelItem = getItem(position)
        Intrinsics.checkNotNull(item)
        holder.bind(item)
    }
    fun ViewHolder(englishLevelItemAdapter: EnglishLevelItemAdapter, binding: EnglishLevelItemBinding): public {
        super(binding.getRoot())
        this$0 = englishLevelItemAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = BackgroundFactory.listItemNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        selectedBackground = BackgroundFactory.listItemSelected$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
    }
    fun bind(item: EnglishLevelItem): Unit {
        val view: View = itemView
        val englishLevelItemAdapter: EnglishLevelItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        EnglishLevelItemAdapter.ViewHolder.bind$lambda$0(EnglishLevelItemAdapter.ViewHolder.this, englishLevelItemAdapter, item, view2)
        })
        val englishLevelItemBinding: EnglishLevelItemBinding = binding
        englishLevelItemBinding.itemIcon.setImageResource(item.getEnglishLevel().getImageResource())
        englishLevelItemBinding.itemTitleLabel.setText(item.getEnglishLevel().getTitleResource())
        englishLevelItemBinding.itemSubtitleLabel.setText(item.getEnglishLevel().getSubtitleResource())
        if (item.getSelected()) {
        itemView.setBackground(selectedBackground)
        } else {
        itemView.setBackground(normalBackground)
        if (item.getSelected()) {
        englishLevelItemBinding.itemStateIcon.setImageResource(R.drawable.list_icon_selected_32)
        } else {
        englishLevelItemBinding.itemStateIcon.setImageResource(R.color.transparent)
    }
    private var itemView: View
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: EnglishLevelItem, newItem: EnglishLevelItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
