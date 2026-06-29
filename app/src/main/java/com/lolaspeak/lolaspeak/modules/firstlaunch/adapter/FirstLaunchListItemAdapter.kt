package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemMatchParentBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemWrapContentBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class FirstLaunchListItemAdapter : ListAdapter<FirstLaunchListItem, ViewHolder> {
    private var xi: ,
    private val ITEM_TYPE_WRAP_CONTENT: Int
    private val itemsMatchParentWidth: Boolean
    private val multiselect: Boolean
    private var onItemSelected: Unit>
    fun FirstLaunchListItemAdapter(z: Boolean, z2: Boolean, onItemSelected: Function1<FirstLaunchListItem, Unit>): public {
        super(ItemDiffCallBack())
        itemsMatchParentWidth = z
        multiselect = z2
        onItemSelected = onItemSelected
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        if (viewType == 0) {
        val inflate: FirstLaunchListItemMatchParentBinding = FirstLaunchListItemMatchParentBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return MatchParentViewHolder(this, inflate)
        val inflate2: FirstLaunchListItemWrapContentBinding = FirstLaunchListItemWrapContentBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return WrapContentViewHolder(this, inflate2)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: FirstLaunchListItem = getItem(position)
        Intrinsics.checkNotNull(item)
        holder.bind(item)
    }
    fun getItemViewType(position: Int): Int {
        return !itemsMatchParentWidth ? 1 : 0
    }
    fun ViewHolder(itemView: View): public {
        super(itemView)
    }
    fun WrapContentViewHolder(r3: FirstLaunchListItemAdapter, r4: FirstLaunchListItemMatchParentBinding): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r4.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        val r3: ImageView = r4.itemIcon
        val r0: String = "itemIcon"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        r2.itemIcon = r3
        val r3: ImageView = r4.itemStateIcon
        val r0: String = "itemStateIcon"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        r2.itemStateIcon = r3
        val r3: TextView = r4.itemLabel
        val r4: String = "itemLabel"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        r2.setItemLabel(r3)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter.WrapContentViewHolder.<init>(com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter, com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemMatchParentBinding):void")
    }
    fun WrapContentViewHolder(r3: FirstLaunchListItemAdapter, r4: FirstLaunchListItemWrapContentBinding): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
        val r0: ConstraintLayout = r4.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        val r3: ImageView = r4.itemIcon
        val r0: String = "itemIcon"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        r2.itemIcon = r3
        val r3: ImageView = r4.itemStateIcon
        val r0: String = "itemStateIcon"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        r2.itemStateIcon = r3
        val r3: TextView = r4.itemLabel
        val r4: String = "itemLabel"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
        r2.setItemLabel(r3)
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter.WrapContentViewHolder.<init>(com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter, com.lolaspeak.lolaspeak.databinding.FirstLaunchListItemWrapContentBinding):void")
    }
    fun bind(item: FirstLaunchListItem): Unit {
        val view: View = itemView
        val firstLaunchListItemAdapter: FirstLaunchListItemAdapter = FirstLaunchListItemAdapter.this
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        FirstLaunchListItemAdapter.WrapContentViewHolder.bind$lambda$0(FirstLaunchListItemAdapter.WrapContentViewHolder.this, firstLaunchListItemAdapter, item, view2)
        })
        val imageView: ImageView = itemIcon
        val imageView2: ImageView = null
        if (imageView == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemIcon")
        imageView = null
        imageView.setVisibility(item.getShowIcon() ? 0 : 8)
        if (item.getIconResource() != 0) {
        val imageView3: ImageView = itemIcon
        if (imageView3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemIcon")
        imageView3 = null
        imageView3.setImageResource(item.getIconResource())
        } else if (item.getIconUrl().length() > 0) {
        val imageView4: ImageView = itemIcon
        if (imageView4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemIcon")
        imageView4 = null
        DownloadImageTask.execute$default(DownloadImageTask(imageView4), item.getIconUrl(), false, null, 4, null)
        } else {
        val imageView5: ImageView = itemIcon
        if (imageView5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemIcon")
        imageView5 = null
        imageView5.setImageResource(R.color.transparent)
        if (item.getLabelResource() != 0) {
        getItemLabel().setText(item.getLabelResource())
        } else {
        getItemLabel().setText(item.getLabel())
        if (item.getSelected()) {
        itemView.setBackground(selectedBackground)
        } else {
        itemView.setBackground(normalBackground)
        val imageView6: ImageView = itemStateIcon
        if (imageView6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon")
        imageView6 = null
        imageView6.setVisibility(item.getShowCheckBox() ? 0 : 8)
        if (item.getSelected()) {
        if (FirstLaunchListItemAdapter.multiselect) {
        val imageView7: ImageView = itemStateIcon
        if (imageView7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon")
        } else {
        imageView2 = imageView7
        imageView2.setImageResource(R.drawable.list_icon_multiselect_selected_32)
        return
        val imageView8: ImageView = itemStateIcon
        if (imageView8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon")
        } else {
        imageView2 = imageView8
        imageView2.setImageResource(R.drawable.list_icon_selected_32)
        return
        if (FirstLaunchListItemAdapter.multiselect) {
        val imageView9: ImageView = itemStateIcon
        if (imageView9 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon")
        } else {
        imageView2 = imageView9
        imageView2.setImageResource(R.drawable.list_icon_multiselect_unselected_32)
        return
        val imageView10: ImageView = itemStateIcon
        if (imageView10 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("itemStateIcon")
        } else {
        imageView2 = imageView10
        imageView2.setImageResource(R.color.transparent)
    }
    fun MatchParentViewHolder(firstLaunchListItemAdapter: FirstLaunchListItemAdapter, binding: FirstLaunchListItemMatchParentBinding): public {
        super(firstLaunchListItemAdapter, binding)
        this$0 = firstLaunchListItemAdapter
        val itemLabelCentered: TextView = binding.itemLabelCentered
        Intrinsics.checkNotNullExpressionValue(itemLabelCentered, "itemLabelCentered")
        itemLabelCentered = itemLabelCentered
    }
    fun bind(item: FirstLaunchListItem): Unit {
        TextView itemLabel
        super.bind(item)
        if (item.getCenterText()) {
        getItemLabel().setText("")
        itemLabel = itemLabelCentered
        } else {
        itemLabelCentered.setText("")
        itemLabel = getItemLabel()
        if (item.getLabelResource() != 0) {
        itemLabel.setText(item.getLabelResource())
        } else {
        itemLabel.setText(item.getLabel())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: FirstLaunchListItem, newItem: FirstLaunchListItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
