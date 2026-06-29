package com.lolaspeak.lolaspeak.modules.wordstolearn.adapters

import android.content.Context
import android.graphics.Paint
import android.text.TextPaint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.WordToLearnItemCardBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import java.util.Iterator
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.text.StringsKt
class WordsToLearnItemAdapter {
    private var xi: ,
    private val onStopClicked: Function0<Unit>
    fun WordsToLearnItemAdapter(onPlayClicked: Function0<Unit>, onStopClicked: Function0<Unit>): public {
        super(WordsToLearnDiffCallBack())
        onPlayClicked = onPlayClicked
        onStopClicked = onStopClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordsToLearnItemViewHolder {
        val inflate: WordToLearnItemCardBinding = WordToLearnItemCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return WordsToLearnItemViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val item: WordsToLearnItem = getItem(position)
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)")
        ((WordsToLearnItemViewHolder) holder).bind(item)
    }
    fun WordsToLearnItemViewHolder(wordsToLearnItemAdapter: WordsToLearnItemAdapter, binding: WordToLearnItemCardBinding): public {
        super(binding.getRoot())
        this$0 = wordsToLearnItemAdapter
        binding = binding
        val root: ConstraintLayout = binding.getRoot()
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        root.setBackground(BackgroundFactory.cardViewNormal$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(item: WordsToLearnItem): Unit {
        int i
        val wordToLearnItemCardBinding: WordToLearnItemCardBinding = binding
        val wordsToLearnItemAdapter: WordsToLearnItemAdapter = this$0
        wordToLearnItemCardBinding.wordTextView.setText(item.getWord())
        wordToLearnItemCardBinding.translationTextView.setText(item.getTranslation())
        wordToLearnItemCardBinding.translationImageView.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnItemAdapter.WordsToLearnItemViewHolder.bind$lambda$0$0(WordToLearnItemCardBinding.this, view)
        })
        wordToLearnItemCardBinding.translationTextView.setVisibility(8)
        wordToLearnItemCardBinding.translationImageView.setVisibility(0)
        if (itemView.getContext() != null) {
        val length: Int = item.getTranslation().length()
        if (length <= 3) {
        wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_3)
        } else if (length <= 5) {
        wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_5)
        } else if (length <= 7) {
        wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_7)
        } else if (length <= 9) {
        wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_9)
        } else if (length <= 12) {
        wordToLearnItemCardBinding.translationImageView.setImageResource(R.drawable.words_mask_12)
        } else {
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val dip2px: Float = UIHelper.dip2px(context, 295.0f)
        val translation: String = item.getTranslation()
        val paint: TextPaint = wordToLearnItemCardBinding.translationTextView.getPaint()
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)")
        val countTextLines: Int = countTextLines(translation, paint, dip2px)
        val imageView: ImageView = wordToLearnItemCardBinding.translationImageView
        if (countTextLines == 1) {
        i = R.drawable.words_mask_full_1
        } else if (countTextLines == 2) {
        i = R.drawable.words_mask_full_2
        } else if (countTextLines == 3) {
        i = R.drawable.words_mask_full_3
        } else if (countTextLines == 4) {
        i = R.drawable.words_mask_full_4
        } else {
        i = R.drawable.words_mask_full_5
        imageView.setImageResource(i)
        wordToLearnItemCardBinding.wordButtonPlay.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnItemAdapter.WordsToLearnItemViewHolder.bind$lambda$0$1(WordsToLearnItemAdapter.this, view)
        })
        wordToLearnItemCardBinding.wordButtonStop.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnItemAdapter.WordsToLearnItemViewHolder.bind$lambda$0$2(WordsToLearnItemAdapter.this, view)
        })
    }
    private var translationImageView: ImageView
    fun countTextLines(text: String, paint: Paint, lineWidth: Float): Int {
        val str: String = text
        if (str.length() == 0) {
        return 0
        val i: Int = 1
        val it: Iterator = split$default((CharSequence) str, String[]{" "}, false, 0, 6, (Object) null).iterator()
        val f: Float = 0.0f
        while (it.hasNext()) {
        val measureText: Float = paint.measureText((String) it.next())
        if (f + measureText > lineWidth) {
        i++
        f = paint.measureText(" ") + measureText
        } else {
        f += measureText + paint.measureText(" ")
        return i
    }
    fun showPlayButton(): Unit {
        binding.wordButtonPlay.setVisibility(0)
        binding.wordButtonStop.setVisibility(8)
    }
    fun showStopButton(): Unit {
        binding.wordButtonStop.setVisibility(0)
        binding.wordButtonPlay.setVisibility(8)
    }
    fun getTranslationImageView(): ImageView {
        val translationImageView: ImageView = binding.translationImageView
        Intrinsics.checkNotNullExpressionValue(translationImageView, "translationImageView")
        return translationImageView
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: WordsToLearnItem, newItem: WordsToLearnItem): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
