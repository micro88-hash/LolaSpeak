package com.lolaspeak.lolaspeak.modules.recent.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.RecentRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.modules.recent.adapters.RecentHeaderAdapter
import kotlin.Unit
import kotlin.jvm.functions.Function0
class RecentHeaderAdapter {
    private var xi: ,
    fun getItemCount(): Int {
        return 1
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
    }
    fun RecentHeaderAdapter(onCloseClickListener: Function0<Unit>): public {
        onCloseClickListener = onCloseClickListener
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: RecentRecyclerHeaderBinding = RecentRecyclerHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return RecentHeaderViewHolder(this, inflate)
    }
    fun RecentHeaderViewHolder(recentHeaderAdapter: RecentHeaderAdapter, binding: RecentRecyclerHeaderBinding): public {
        super(binding.getRoot())
        this$0 = recentHeaderAdapter
        binding.closeButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        RecentHeaderAdapter.RecentHeaderViewHolder._init_$lambda$0(RecentHeaderAdapter.this, view)
        })
    }
}
