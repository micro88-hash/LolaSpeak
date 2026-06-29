package com.lolaspeak.lolaspeak.modules.contentfilter.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ContentFilterItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.contentfilter.adapters.ContentFilterAdapter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class ContentFilterAdapter {
    private var xi: ,
    fun ContentFilterAdapter(itemClickListener: Function1<ContentFilter, Unit>): public {
        super(ContentFilterDiffCallback())
        itemClickListener = itemClickListener
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: ContentFilterItemBinding = ContentFilterItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ContentFilterViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: ContentFilter = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ContentFilterViewHolder) holder).bind(item)
    }
    fun getItemCount(): Int {
        return getCurrentList().size()
    }
    fun ContentFilterViewHolder(contentFilterAdapter: ContentFilterAdapter, binding: ContentFilterItemBinding): public {
        super(binding.getRoot())
        this$0 = contentFilterAdapter
        binding = binding
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(data: ContentFilter): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val dip2px: Int = UIHelper.dip2px(context, 32.0f)
        val dip2px2: Int = UIHelper.dip2px(context, 40.0f)
        val contentFilterItemBinding: ContentFilterItemBinding = binding
        val contentFilterAdapter: ContentFilterAdapter = this$0
        contentFilterItemBinding.getRoot().setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        ContentFilterAdapter.ContentFilterViewHolder.bind$lambda$0$0(ContentFilterAdapter.this, data, view)
        })
        val i: Int = WhenMappings.$EnumSwitchMapping$0[data.getKind().ordinal()]
        if (i == 1) {
        val filterImage: ImageView = contentFilterItemBinding.filterImage
        Intrinsics.checkNotNullExpressionValue(filterImage, "filterImage")
        val imageView: ImageView = filterImage
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.width = dip2px2
        layoutParams.height = dip2px2
        imageView.setLayoutParams(layoutParams)
        contentFilterItemBinding.filterImage.setImageResource(data.getImageResId())
        contentFilterItemBinding.filterText.setText(data.getTitleResId())
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        if (i != 2) {
        throw NoWhenBranchMatchedException()
        val filterImage2: ImageView = contentFilterItemBinding.filterImage
        Intrinsics.checkNotNullExpressionValue(filterImage2, "filterImage")
        val imageView2: ImageView = filterImage2
        val layoutParams2: LayoutParams = imageView2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.width = dip2px
        layoutParams2.height = dip2px
        imageView2.setLayoutParams(layoutParams2)
        val filterImage3: ImageView = contentFilterItemBinding.filterImage
        Intrinsics.checkNotNullExpressionValue(filterImage3, "filterImage")
        DownloadImageTask.execute$default(DownloadImageTask(filterImage3), data.getImageUrl(), null, 2, null)
        contentFilterItemBinding.filterText.setText(data.getTitleText())
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: ContentFilter, newItem: ContentFilter): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
