package com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView
import com.lolaspeak.lolaspeak.databinding.GiftPurchaseListItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters.GiftPurchaseListItemAdapter
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase
import kotlin.Unit
import kotlin.jvm.functions.Function1
class GiftPurchaseListItemAdapter {
    private var k: ,
    fun GiftPurchaseListItemAdapter(onShareClicked: Function1<GiftPurchase, Unit>): public {
        super(ItemDiffCallBack())
        onShareClicked = onShareClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: GiftPurchaseListItemBinding = GiftPurchaseListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GiftPurchaseItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: GiftPurchase = getItem(position)
        Intrinsics.checkNotNull(item)
        ((GiftPurchaseItemViewHolder) holder).bind(item)
    }
    fun GiftPurchaseItemViewHolder(giftPurchaseListItemAdapter: GiftPurchaseListItemAdapter, binding: GiftPurchaseListItemBinding): public {
        super(binding.getRoot())
        this$0 = giftPurchaseListItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val constraintLayout: ConstraintLayout = binding.shareButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        constraintLayout.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        val bitmapShaderTextView: BitmapShaderTextView = binding.shareText
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        bitmapShaderTextView.setBackground(backgroundFactory2.normalTextInput(context2, 12.0f, 1.0f))
    }
    fun bind(item: GiftPurchase): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val giftPurchaseListItemBinding: GiftPurchaseListItemBinding = binding
        val giftPurchaseListItemAdapter: GiftPurchaseListItemAdapter = this$0
        giftPurchaseListItemBinding.topLineView.setVisibility(getBindingAdapterPosition() == 0 ? 0 : 8)
        giftPurchaseListItemBinding.periodText.setText(context.getResources().getQuantityString(R.plurals.common_plural_months, item.getTotalMonths(), Integer.valueOf(item.getTotalMonths())))
        if (item.getActivated()) {
        giftPurchaseListItemBinding.activatedText.setText(R.string.screen_purchased_gifts_activated)
        giftPurchaseListItemBinding.activatedText.setTextColor(ContextCompat.getColor(context, R.color.text_label03))
        } else {
        giftPurchaseListItemBinding.activatedText.setText(R.string.screen_purchased_gifts_not_activated)
        giftPurchaseListItemBinding.activatedText.setTextColor(ContextCompat.getColor(context, R.color.warnings_green))
        giftPurchaseListItemBinding.shareButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftPurchaseListItemAdapter.GiftPurchaseItemViewHolder.bind$lambda$0$0(GiftPurchaseListItemAdapter.this, item, view)
        })
        giftPurchaseListItemBinding.shareButton.setVisibility(item.getActivated() ? 8 : 0)
        giftPurchaseListItemBinding.activationCodeText.setText(item.getCode())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: GiftPurchase, newItem: GiftPurchase): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
