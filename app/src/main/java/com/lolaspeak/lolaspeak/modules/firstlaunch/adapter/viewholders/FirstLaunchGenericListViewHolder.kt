package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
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

    private val density = itemView.resources.displayMetrics.density
    private val gridSpacing = ColumnSpacing((6 * density).toInt(), (12 * density).toInt())
    private val listPaddingHorizontal = recyclerView.paddingLeft

    init {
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
        configureLayout(item.itemsMatchParentWidth, context)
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

    /**
     * Full-width items (levels, hows, ...) are a plain list. The chips (topics) are two equal columns, so the icons
     * and the words line up in every row.
     */
    private fun configureLayout(itemsMatchParentWidth: Boolean, context: android.content.Context) {
        recyclerView.removeItemDecoration(gridSpacing)
        if (itemsMatchParentWidth) {
            recyclerView.layoutManager = FlexboxLayoutManager(context).apply {
                flexDirection = com.google.android.flexbox.FlexDirection.ROW
            }
            recyclerView.setPadding(listPaddingHorizontal, recyclerView.paddingTop, listPaddingHorizontal, recyclerView.paddingBottom)
            return
        }
        recyclerView.layoutManager = GridLayoutManager(context, 2).apply {
            spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                override fun getSpanSize(position: Int) = if (position == 0) 2 else 1  // the header row
            }
        }
        recyclerView.addItemDecoration(gridSpacing)
        val padding = (20 * density).toInt()
        recyclerView.setPadding(padding, recyclerView.paddingTop, padding, recyclerView.paddingBottom)
    }

    /** [half] = half the gap between the two columns, [rowGap] below each row; the header (span 2) is left alone. */
    private class ColumnSpacing(private val half: Int, private val rowGap: Int) : RecyclerView.ItemDecoration() {
        override fun getItemOffsets(outRect: android.graphics.Rect, view: android.view.View, parent: RecyclerView, state: RecyclerView.State) {
            val params = view.layoutParams as? GridLayoutManager.LayoutParams ?: return
            if (params.spanSize == 2) return
            outRect.left = if (params.spanIndex == 0) 0 else half
            outRect.right = if (params.spanIndex == 0) half else 0
            outRect.bottom = rowGap
        }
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
