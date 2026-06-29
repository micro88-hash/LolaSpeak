package com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lolaspeak.lolaspeak.components.GradientProgress
import com.lolaspeak.lolaspeak.databinding.SpeakPhrasePackListItemBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters.PhrasePackListItemAdapter
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
class PhrasePackListItemAdapter {
    private var xi: ,
    fun PhrasePackListItemAdapter(onItemClicked: Function1<PhrasePackListItem, Unit>): public {
        super(ItemDiffCallBack())
        onItemClicked = onItemClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: SpeakPhrasePackListItemBinding = SpeakPhrasePackListItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: PhrasePackListItem = getItem(position)
        Intrinsics.checkNotNull(item)
        ((ViewHolder) holder).bind(item)
    }
    fun ViewHolder(phrasePackListItemAdapter: PhrasePackListItemAdapter, binding: SpeakPhrasePackListItemBinding): public {
        super(binding.getRoot())
        this$0 = phrasePackListItemAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = binding.progressBackgroundView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(backgroundFactory.normalTextInput(context, 3.0f, 1.0f))
    }
    fun bind(item: PhrasePackListItem): Unit {
        val view: View = itemView
        val phrasePackListItemAdapter: PhrasePackListItemAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        PhrasePackListItemAdapter.ViewHolder.bind$lambda$0(PhrasePackListItemAdapter.this, item, view2)
        })
        if (itemView.getContext() != null) {
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val dip2px: Int = UIHelper.dip2px(context, 8.0f)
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
        val speakPhrasePackListItemBinding: SpeakPhrasePackListItemBinding = binding
        val coverImage: ShapeableImageView = speakPhrasePackListItemBinding.coverImage
        Intrinsics.checkNotNullExpressionValue(coverImage, "coverImage")
        DownloadImageTask.execute$default(DownloadImageTask(coverImage), item.getCover(), null, 2, null)
        speakPhrasePackListItemBinding.titleLabel.setText(item.getTitle())
        speakPhrasePackListItemBinding.completedIcon.setVisibility(item.getCompleted() ? 0 : 8)
        speakPhrasePackListItemBinding.lockedIcon.setVisibility(item.getAvailable() ? 8 : 0)
        val completedPhrasesCount: Float = (item.getCompletedPhrasesCount() / item.getPhrasesCount()) * 100
        if (Float.isNaN(completedPhrasesCount)) {
        completedPhrasesCount = 0.0f
        val progressBar: GradientProgress = speakPhrasePackListItemBinding.progressBar
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar")
        GradientProgress.setProgress$default(progressBar, completedPhrasesCount, 0L, null, 4, null)
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: PhrasePackListItem, newItem: PhrasePackListItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
