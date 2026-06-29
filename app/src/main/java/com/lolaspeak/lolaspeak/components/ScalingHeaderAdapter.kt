package com.lolaspeak.lolaspeak.components

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.ScalingHeaderView
import com.lolaspeak.lolaspeak.databinding.ScalingRecyclerHeaderBigBinding
import com.lolaspeak.lolaspeak.databinding.ScalingRecyclerHeaderSmallBinding
import kotlin.NoWhenBranchMatchedException
class ScalingHeaderAdapter {
    private var xi: ,
    private val textStyle: TextStyle
    private var titleText: String
    fun ListHeaderViewHolder(scalingHeaderAdapter: ScalingHeaderAdapter, scalingHeaderView: ScalingHeaderView): public {
        super(scalingHeaderView)
        this$0 = scalingHeaderAdapter
        scalingHeaderView = scalingHeaderView
        scalingHeaderAdapter.headerView = scalingHeaderView
    }
    fun bind(): Unit {
        scalingHeaderView.setTitleText(this$0.titleText)
    }
}
