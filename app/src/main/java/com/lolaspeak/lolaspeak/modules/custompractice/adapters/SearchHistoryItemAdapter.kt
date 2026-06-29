package com.lolaspeak.lolaspeak.modules.custompractice.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView
import com.lolaspeak.lolaspeak.databinding.SearchHistoryItemViewBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchHistoryItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class SearchHistoryItemAdapter {
    private var xi: ,
    fun SearchHistoryItemAdapter(onItemClicked: Function1<SearchHistoryItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: SearchHistoryItemViewBinding = SearchHistoryItemViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SearchHistoryItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: SearchHistoryItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((SearchHistoryItemViewHolder) holder).bind(item)
    }
    fun SearchHistoryItemViewHolder(searchHistoryItemAdapter: SearchHistoryItemAdapter, binding: SearchHistoryItemViewBinding): public {
        super(binding.getRoot())
        this$0 = searchHistoryItemAdapter
        binding = binding
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: SearchHistoryItem): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val dip2px: Int = UIHelper.dip2px(context, 80.0f)
        val dip2px2: Int = UIHelper.dip2px(context, 120.0f)
        val view: View = itemView
        val searchHistoryItemAdapter: SearchHistoryItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        SearchHistoryItemAdapter.SearchHistoryItemViewHolder.bind$lambda$0(SearchHistoryItemAdapter.this, item, view2)
        })
        val searchHistoryItemViewBinding: SearchHistoryItemViewBinding = binding
        if (item.getType() == AiContentType.AI_CHAT) {
        val generatedAiContentLogo: ImageView = searchHistoryItemViewBinding.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo, "generatedAiContentLogo")
        val imageView: ImageView = generatedAiContentLogo
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = dip2px2
        layoutParams.width = dip2px2
        imageView.setLayoutParams(layoutParams)
        val generatedAiContentLogo2: ImageView = searchHistoryItemViewBinding.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo2, "generatedAiContentLogo")
        DownloadImageTask.execute$default(DownloadImageTask(generatedAiContentLogo2), item.getImage(), null, 2, null)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        } else {
        val generatedAiContentLogo3: ImageView = searchHistoryItemViewBinding.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo3, "generatedAiContentLogo")
        val imageView2: ImageView = generatedAiContentLogo3
        val layoutParams2: LayoutParams = imageView2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = dip2px
        layoutParams2.width = dip2px
        imageView2.setLayoutParams(layoutParams2)
        searchHistoryItemViewBinding.generatedAiContentLogo.setImageResource(item.getType().getCoverImage())
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        searchHistoryItemViewBinding.generatedAiContentTypeIcon.setImageResource(item.getType().getInactiveIcon())
        searchHistoryItemViewBinding.generatedAiContentTypeText.setText(item.getType().getTitleRes())
        searchHistoryItemViewBinding.generatedAiContentTitle.setText(item.getTitle())
        searchHistoryItemViewBinding.generatedAiContentProgress.setDashCount(item.getTotal())
        if (item.getAvailable()) {
        val generatedAiContentLockIcon: View = searchHistoryItemViewBinding.generatedAiContentLockIcon
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLockIcon, "generatedAiContentLockIcon")
        generatedAiContentLockIcon.setVisibility(8)
        if (item.getStarted()) {
        val generatedAiContentProgress: DashedCircularProgressView = searchHistoryItemViewBinding.generatedAiContentProgress
        Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress, "generatedAiContentProgress")
        generatedAiContentProgress.setVisibility(0)
        val generatedAiContentGoalsStar: ImageView = searchHistoryItemViewBinding.generatedAiContentGoalsStar
        Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar, "generatedAiContentGoalsStar")
        generatedAiContentGoalsStar.setVisibility(0)
        searchHistoryItemViewBinding.generatedAiContentProgress.setProgress(item.getCompleted())
        searchHistoryItemViewBinding.generatedAiContentGoalsStar.setImageResource(item.getCompleted() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label03_70)
        return
        val generatedAiContentProgress2: DashedCircularProgressView = searchHistoryItemViewBinding.generatedAiContentProgress
        Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress2, "generatedAiContentProgress")
        generatedAiContentProgress2.setVisibility(8)
        val generatedAiContentGoalsStar2: ImageView = searchHistoryItemViewBinding.generatedAiContentGoalsStar
        Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar2, "generatedAiContentGoalsStar")
        generatedAiContentGoalsStar2.setVisibility(8)
        return
        val generatedAiContentLockIcon2: View = searchHistoryItemViewBinding.generatedAiContentLockIcon
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLockIcon2, "generatedAiContentLockIcon")
        generatedAiContentLockIcon2.setVisibility(0)
        val generatedAiContentProgress3: DashedCircularProgressView = searchHistoryItemViewBinding.generatedAiContentProgress
        Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress3, "generatedAiContentProgress")
        generatedAiContentProgress3.setVisibility(8)
        val generatedAiContentGoalsStar3: ImageView = searchHistoryItemViewBinding.generatedAiContentGoalsStar
        Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar3, "generatedAiContentGoalsStar")
        generatedAiContentGoalsStar3.setVisibility(8)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: SearchHistoryItem, newItem: SearchHistoryItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
