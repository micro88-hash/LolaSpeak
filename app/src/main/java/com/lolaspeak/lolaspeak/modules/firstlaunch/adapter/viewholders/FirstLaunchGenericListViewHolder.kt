package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.components.ScalingHeaderAdapter
import com.lolaspeak.lolaspeak.components.ScalingHeaderView
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGenericListViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
class FirstLaunchGenericListViewHolder(
    binding: FirstLaunchGenericListViewBinding,
    private val parentAdapter: FirstLaunchPageAdapter,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private val recyclerView: RecyclerView = binding.firstLaunchStepRecycler
    private var viewAdapter: FirstLaunchListItemAdapter? = null
    private var scalingHeaderAdapter: ScalingHeaderAdapter? = null
    private var currentOffset = 0

    init {
        recyclerView.layoutManager = FlexboxLayoutManager(itemView.context).apply {
            flexDirection = com.google.android.flexbox.FlexDirection.ROW
        }
        recyclerView.addOnScrollListener(
            object : RecyclerView.OnScrollListener() {
                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    super.onScrolled(recyclerView, dx, dy)
                    currentOffset += dy
                    scalingHeaderAdapter?.onScrolled(currentOffset)
                }
            },
        )
    }

    override fun bind(item: FirstLaunchPageItem) {
        super.bind(item)
        val context = itemView.context ?: return
        currentOffset = 0
        val headerAdapter = ScalingHeaderAdapter(ScalingHeaderView.TextStyle.SMALL).also {
            scalingHeaderAdapter = it
            it.setTitleText(item.type.getHeader(context))
        }
        val listAdapter = FirstLaunchListItemAdapter(
            item.itemsMatchParentWidth,
            item.multiselect,
        ) { listItem -> onItemSelected(item, listItem) }.also {
            viewAdapter = it
        }
        recyclerView.adapter = ConcatAdapter(headerAdapter, listAdapter)
        listAdapter.submitList(item.items)
    }

    private fun onItemSelected(page: FirstLaunchPageItem, listItem: FirstLaunchListItem) {
        val updated = page.items.map { item ->
            when {
                page.multiselect && item == listItem -> item.copy(selected = !item.selected)
                page.multiselect -> item
                item == listItem -> item.copy(selected = true)
                else -> item.copy(selected = false)
            }
        }
        page.items = updated
        viewAdapter?.submitList(page.items)
        val selected = page.items.filter { it.selected }
        parentAdapter.onItemsSelected(page.type, selected)
    }
}
