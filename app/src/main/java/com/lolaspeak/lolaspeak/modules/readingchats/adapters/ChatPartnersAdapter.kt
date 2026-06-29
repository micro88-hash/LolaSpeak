package com.lolaspeak.lolaspeak.modules.readingchats.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.ChatPartnerItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPartnersAdapter
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class ChatPartnersAdapter {
    private var xi: ,
    fun ChatPartnersAdapter(): public {
        this(null, 1, 0 == true ? 1 : 0)
    }
    fun ChatPartnersAdapter(onItemClicked: Function1<ChatPartnerItem, Unit>): public {
        super(ChatPartnerDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: ChatPartnerItemBinding = ChatPartnerItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: ChatPartnerItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ViewHolder) holder).bind(item)
    }
    fun ViewHolder(chatPartnersAdapter: ChatPartnersAdapter, binding: ChatPartnerItemBinding): public {
        super(binding.getRoot())
        this$0 = chatPartnersAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = binding.bottomLine
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(backgroundFactory.segmentedProgressCurrent(context, 3.0f, 1.0f))
    }
    fun bind(item: ChatPartnerItem): Unit {
        val view: View = itemView
        val chatPartnersAdapter: ChatPartnersAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        ChatPartnersAdapter.ViewHolder.bind$lambda$0(ChatPartnersAdapter.this, item, view2)
        })
        val chatPartnerItemBinding: ChatPartnerItemBinding = binding
        if (item.getSelected()) {
        chatPartnerItemBinding.partnerLogoGradient.setVisibility(0)
        chatPartnerItemBinding.bottomLine.setVisibility(0)
        } else {
        chatPartnerItemBinding.partnerLogoGradient.setVisibility(4)
        chatPartnerItemBinding.bottomLine.setVisibility(8)
        val logoView: ImageView = chatPartnerItemBinding.logoView
        Intrinsics.checkNotNullExpressionValue(logoView, "logoView")
        DownloadImageTask.execute$default(DownloadImageTask(logoView), item.getCover(), false, null, 4, null)
        chatPartnerItemBinding.partnerNameView.setText(item.getName())
        chatPartnerItemBinding.partnerDescriptionView.setText(item.getDescription())
        chatPartnerItemBinding.progressView.setVisibility(item.getStarted() ? 0 : 8)
        chatPartnerItemBinding.progressView.setDashCount(item.getChats().size())
        chatPartnerItemBinding.progressView.setProgress(item.getCompletedChatsCount())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: ChatPartnerItem, newItem: ChatPartnerItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
