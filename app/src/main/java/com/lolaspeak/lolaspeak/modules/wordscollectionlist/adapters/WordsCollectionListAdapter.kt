package com.lolaspeak.lolaspeak.modules.wordscollectionlist.adapters

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsCollectionListItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.adapters.WordsCollectionListAdapter
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class WordsCollectionListAdapter {
    private var xi: ,
    fun WordsCollectionListAdapter(onItemClicked: Function1<WordsCollectionListItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WordsCollectionListItemBinding = WordsCollectionListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WordsCollectionListItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ViewHolder) holder).bind(item)
    }
    fun ViewHolder(wordsCollectionListAdapter: WordsCollectionListAdapter, binding: WordsCollectionListItemBinding): public {
        super(binding.getRoot())
        this$0 = wordsCollectionListAdapter
        binding = binding
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        normalBackground = BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null)
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        newItemBackground = BackgroundFactory.highlightedButton$default(backgroundFactory2, context2, 0.0f, 0.0f, 6, null)
    }
    fun bind(item: WordsCollectionListItem): Unit {
        val view: View = itemView
        val wordsCollectionListAdapter: WordsCollectionListAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        WordsCollectionListAdapter.ViewHolder.bind$lambda$0(WordsCollectionListAdapter.this, item, view2)
        })
        if (itemView.getContext() != null) {
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val dip2px: Int = UIHelper.dip2px(context, 16.0f)
        if (getBindingAdapterPosition() % 2 == 0) {
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        val layoutParams: LayoutParams = itemView.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        val marginLayoutParams2: MarginLayoutParams = marginLayoutParams
        marginLayoutParams2.setMarginStart(dip2px)
        marginLayoutParams2.setMarginEnd(0)
        itemView.setLayoutParams(marginLayoutParams)
        } else {
        val itemView2: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView")
        val layoutParams2: LayoutParams = itemView2.getLayoutParams()
        if (layoutParams2 == null) {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val marginLayoutParams3: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        val marginLayoutParams4: MarginLayoutParams = marginLayoutParams3
        marginLayoutParams4.setMarginEnd(dip2px)
        marginLayoutParams4.setMarginStart(0)
        itemView2.setLayoutParams(marginLayoutParams3)
        val wordsCollectionListItemBinding: WordsCollectionListItemBinding = binding
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getType().ordinal()]
        if (i == 1) {
        wordsCollectionListItemBinding.backgroundView.setBackground(newItemBackground)
        wordsCollectionListItemBinding.iconView.setImageResource(R.drawable.ic_plus_gradient_24)
        wordsCollectionListItemBinding.emojiView.setText("")
        wordsCollectionListItemBinding.nameView.setText(R.string.words_collections_selector_add_new)
        return
        if (i == 2) {
        wordsCollectionListItemBinding.backgroundView.setBackground(normalBackground)
        wordsCollectionListItemBinding.iconView.setImageResource(R.drawable.ic_favorites_gradient_24)
        wordsCollectionListItemBinding.emojiView.setText("")
        wordsCollectionListItemBinding.nameView.setText(R.string.screen_favorites_title)
        return
        if (i != 3) {
        throw NoWhenBranchMatchedException()
        wordsCollectionListItemBinding.backgroundView.setBackground(normalBackground)
        wordsCollectionListItemBinding.iconView.setImageResource(R.color.transparent)
        wordsCollectionListItemBinding.emojiView.setText(item.getEmoji())
        wordsCollectionListItemBinding.nameView.setText(item.getTitle())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WordsCollectionListItem, newItem: WordsCollectionListItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
