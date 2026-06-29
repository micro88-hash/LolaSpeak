package com.lolaspeak.lolaspeak.modules.appiconselector.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.AppIconSelectorItemBinding
import com.lolaspeak.lolaspeak.modules.appiconselector.adapters.AppIconItemAdapter
import com.lolaspeak.lolaspeak.modules.appiconselector.model.AppIconItem
import kotlin.Unit
import kotlin.jvm.functions.Function1
class AppIconItemAdapter {
    private var k: ,
    fun AppIconItemAdapter(onIconSelected: Function1<Integer, Unit>): public {
        super(AppIconDiffCallBack())
        onIconSelected = onIconSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: AppIconSelectorItemBinding = AppIconSelectorItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return AppIconViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: AppIconItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((AppIconViewHolder) holder).bind(item)
    }
    fun AppIconViewHolder(appIconItemAdapter: AppIconItemAdapter, binding: AppIconSelectorItemBinding): public {
        super(binding.getRoot())
        this$0 = appIconItemAdapter
        binding = binding
    }
    fun bind(item: AppIconItem): Unit {
        val root: LinearLayout = binding.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        val linearLayout: LinearLayout = root
        val appIconItemAdapter: AppIconItemAdapter = this$0
        val layoutParams: LayoutParams = linearLayout.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = appIconItemAdapter.getCurrentList().size() > 2 ? -2 : -1
        linearLayout.setLayoutParams(layoutParams)
        val root2: LinearLayout = binding.getRoot()
        val appIconItemAdapter2: AppIconItemAdapter = this$0
        root2.setOnClickListener(View.OnClickListener() {                     override // android.view.View.OnClickListener
        void onClick(View view) {
        AppIconItemAdapter.AppIconViewHolder.bind$lambda$1(AppIconItemAdapter.this, item, view)
        })
        binding.iconImage.setImageResource(item.getAppIcon().getIconResource())
        if (item.isSelected()) {
        binding.iconButtonBorder.setBackgroundResource(R.drawable.list_item_gradient_border_square_112)
        return
        } else {
        binding.iconButtonBorder.setBackgroundResource(R.color.transparent)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: AppIconItem, newItem: AppIconItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
