package com.lolaspeak.lolaspeak.modules.inbox.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.InboxRecyclerHeaderBinding
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxHeaderAdapter
import kotlin.Unit
import kotlin.jvm.functions.Function0
class InboxHeaderAdapter {
    private var xi: ,
    fun getItemCount(): Int {
        return 1
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
    }
    fun InboxHeaderAdapter(onCloseClickListener: Function0<Unit>): public {
        onCloseClickListener = onCloseClickListener
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: InboxRecyclerHeaderBinding = InboxRecyclerHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return RecentHeaderViewHolder(this, inflate)
    }
    fun RecentHeaderViewHolder(inboxHeaderAdapter: InboxHeaderAdapter, binding: InboxRecyclerHeaderBinding): public {
        super(binding.getRoot())
        this$0 = inboxHeaderAdapter
        binding = binding
        binding.closeButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        InboxHeaderAdapter.RecentHeaderViewHolder._init_$lambda$0(InboxHeaderAdapter.this, view)
        })
    }
}
