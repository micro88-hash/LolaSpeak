package com.lolaspeak.lolaspeak.modules.freespeaking.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingCategoryItemBinding
import com.lolaspeak.lolaspeak.databinding.FreeSpeakingMyTopicsItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.freespeaking.adapters.FreeSpeakingCategoryItemAdapter
import com.lolaspeak.lolaspeak.modules.freespeaking.model.FreeSpeakingCategoryItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FreeSpeakingCategoryItemAdapter {
    private var xi: ,
    private val ITEM_TYPE_CATEGORY: Int
    private val ITEM_TYPE_MY_TOPICS: Int
    private var onItemClicked: Unit>
    fun FreeSpeakingCategoryItemAdapter(onItemClicked: Function1<FreeSpeakingCategoryItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 0) {
        val inflate: FreeSpeakingMyTopicsItemBinding = FreeSpeakingMyTopicsItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return FreeSpeakingMyTopicsItemViewHolder(this, inflate)
        val inflate2: FreeSpeakingCategoryItemBinding = FreeSpeakingCategoryItemBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return FreeSpeakingCategoryItemViewHolder(this, inflate2)
    }
    fun getItemViewType(position: Int): Int {
        return !getCurrentList().get(position).isMyTopicsItem() ? 1 : 0
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FreeSpeakingCategoryItem = getItem(position)
        if (holder instanceof FreeSpeakingMyTopicsItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((FreeSpeakingMyTopicsItemViewHolder) holder).bind(item)
        } else if (holder instanceof FreeSpeakingCategoryItemViewHolder) {
        Intrinsics.checkNotNull(item)
        ((FreeSpeakingCategoryItemViewHolder) holder).bind(item)
    }
    fun FreeSpeakingMyTopicsItemViewHolder(freeSpeakingCategoryItemAdapter: FreeSpeakingCategoryItemAdapter, binding: FreeSpeakingMyTopicsItemBinding): public {
        super(binding.getRoot())
        this$0 = freeSpeakingCategoryItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.highlightedButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun FreeSpeakingCategoryItemViewHolder(freeSpeakingCategoryItemAdapter: FreeSpeakingCategoryItemAdapter, binding: FreeSpeakingCategoryItemBinding): public {
        super(binding.getRoot())
        this$0 = freeSpeakingCategoryItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        val view2: View = binding.progressBackgroundView
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        view2.setBackground(backgroundFactory2.normalTextInput(context2, 6.0f, 1.0f))
    }
    fun alignItemAccordingToPosition(itemView: View, position: Int): Unit {
        if (itemView.getContext() != null) {
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val dip2px: Int = UIHelper.dip2px(context, 24.0f)
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        val dip2px2: Int = UIHelper.dip2px(context2, 8.0f)
        if (position % 2 == 0) {
        val layoutParams: LayoutParams = itemView.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        val marginLayoutParams2: MarginLayoutParams = marginLayoutParams
        marginLayoutParams2.setMarginStart(dip2px)
        marginLayoutParams2.setMarginEnd(dip2px2)
        itemView.setLayoutParams(marginLayoutParams)
        return
        val layoutParams2: LayoutParams = itemView.getLayoutParams()
        if (layoutParams2 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams3: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        val marginLayoutParams4: MarginLayoutParams = marginLayoutParams3
        marginLayoutParams4.setMarginEnd(dip2px)
        marginLayoutParams4.setMarginStart(dip2px2)
        itemView.setLayoutParams(marginLayoutParams3)
    }
}
