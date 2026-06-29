package com.lolaspeak.lolaspeak.modules.words.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordsPackViewBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsPackAdapter
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class WordsPackAdapter {
    private var xi: ,
    fun WordsPackAdapter(onPackClicked: Function1<WordsPack, Unit>): public {
        super(ItemDiffCallBack())
        onPackClicked = onPackClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: WordsPackViewBinding = WordsPackViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WordsPackViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WordsPack = getItem(position)
        Intrinsics.checkNotNull(item)
        ((WordsPackViewHolder) holder).bind(item)
    }
    fun WordsPackViewHolder(wordsPackAdapter: WordsPackAdapter, binding: WordsPackViewBinding): public {
        super(binding.getRoot())
        this$0 = wordsPackAdapter
        binding = binding
        if (itemView.getContext() != null) {
        val view: View = itemView
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        view.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
        val view2: View = binding.progressBackgroundView
        val backgroundFactory2: BackgroundFactory = BackgroundFactory.INSTANCE
        val context2: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)")
        view2.setBackground(backgroundFactory2.normalTextInput(context2, 6.0f, 1.0f))
    }
    fun bind(item: WordsPack): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val view: View = itemView
        val wordsPackAdapter: WordsPackAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        WordsPackAdapter.WordsPackViewHolder.bind$lambda$0(WordsPackAdapter.this, item, view2)
        })
        val wordsPackViewBinding: WordsPackViewBinding = binding
        val i: Int = WhenMappings.$EnumSwitchMapping$0[item.getWordsCollectionKind().ordinal()]
        if (i == 1) {
        wordsPackViewBinding.iconView.setImageResource(R.drawable.ic_favorites_gradient_24)
        wordsPackViewBinding.emojiView.setText("")
        } else if (i == 2) {
        wordsPackViewBinding.iconView.setImageResource(R.color.transparent)
        wordsPackViewBinding.emojiView.setText(item.getEmoji())
        } else {
        val iconView: ImageView = wordsPackViewBinding.iconView
        Intrinsics.checkNotNullExpressionValue(iconView, "iconView")
        DownloadImageTask.execute$default(DownloadImageTask(iconView), item.getCover(), null, 2, null)
        wordsPackViewBinding.emojiView.setText("")
        if (item.getWordsCollectionKind() == WordsCollectionKind.FAVORITES) {
        wordsPackViewBinding.titleText.setText(R.string.screen_favorites_title)
        } else {
        wordsPackViewBinding.titleText.setText(item.getTitle())
        wordsPackViewBinding.englishLevelText.setText(item.getEnglishLevel())
        if (item.isAvailable()) {
        wordsPackViewBinding.lockIcon.setVisibility(8)
        wordsPackViewBinding.englishLevelText.setVisibility(0)
        } else {
        wordsPackViewBinding.lockIcon.setVisibility(0)
        wordsPackViewBinding.englishLevelText.setVisibility(8)
        val roundToInt: Int = item.getWordsTotal() > 0 ? MathKt.roundToInt((item.getWordsCompleted() / item.getWordsTotal()) * 10000) : 0
        wordsPackViewBinding.inProgressImage.setImageLevel((item.getWordsTotal() > 0 ? MathKt.roundToInt((item.getWordsInProgress() / item.getWordsTotal()) * 10000) : 0) + roundToInt)
        wordsPackViewBinding.completedImage.setImageLevel(roundToInt)
        if (item.getWordsCollectionKind() == WordsCollectionKind.FAVORITES || item.getWordsCollectionKind() == WordsCollectionKind.USER_PACKS) {
        val dip2px: Int = UIHelper.dip2px(context, 16.0f)
        val progressBackgroundView: View = wordsPackViewBinding.progressBackgroundView
        Intrinsics.checkNotNullExpressionValue(progressBackgroundView, "progressBackgroundView")
        val layoutParams: LayoutParams = progressBackgroundView.getLayoutParams()
        if (layoutParams != null) {
        val marginLayoutParams: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams
        marginLayoutParams.setMarginStart(dip2px)
        progressBackgroundView.setLayoutParams(marginLayoutParams)
        wordsPackViewBinding.slash.setVisibility(0)
        wordsPackViewBinding.wordsCountCurrent.setVisibility(0)
        wordsPackViewBinding.wordsCountCurrent.setText(String.valueOf(item.getWordsCompleted()))
        wordsPackViewBinding.wordsCountTotal.setVisibility(0)
        wordsPackViewBinding.wordsCountTotal.setText(String.valueOf(item.getWordsTotal()))
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
        val dip2px2: Int = UIHelper.dip2px(context, 52.0f)
        val progressBackgroundView2: View = wordsPackViewBinding.progressBackgroundView
        Intrinsics.checkNotNullExpressionValue(progressBackgroundView2, "progressBackgroundView")
        val layoutParams2: LayoutParams = progressBackgroundView2.getLayoutParams()
        if (layoutParams2 != null) {
        val marginLayoutParams2: MarginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2
        marginLayoutParams2.setMarginStart(dip2px2)
        progressBackgroundView2.setLayoutParams(marginLayoutParams2)
        if (item.getWordsCompleted() >= item.getWordsTotal()) {
        wordsPackViewBinding.slash.setVisibility(8)
        wordsPackViewBinding.wordsCountTotal.setVisibility(8)
        wordsPackViewBinding.wordsCountCurrent.setVisibility(0)
        wordsPackViewBinding.wordsCountCurrent.setText(String.valueOf(item.getWordsTotal()))
        return
        if (item.isAvailable()) {
        wordsPackViewBinding.slash.setVisibility(0)
        wordsPackViewBinding.wordsCountCurrent.setVisibility(0)
        wordsPackViewBinding.wordsCountCurrent.setText(String.valueOf(item.getWordsCompleted()))
        wordsPackViewBinding.wordsCountTotal.setVisibility(0)
        wordsPackViewBinding.wordsCountTotal.setText(String.valueOf(item.getWordsTotal()))
        return
        wordsPackViewBinding.slash.setVisibility(8)
        wordsPackViewBinding.wordsCountCurrent.setVisibility(8)
        wordsPackViewBinding.wordsCountTotal.setVisibility(0)
        wordsPackViewBinding.wordsCountTotal.setText(String.valueOf(item.getWordsTotal()))
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams")
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WordsPack, newItem: WordsPack): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
