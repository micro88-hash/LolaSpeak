package com.lolaspeak.lolaspeak.modules.favoritesadd.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FavoritesAddItemCardBinding
import com.lolaspeak.lolaspeak.modules.favoritesadd.adapters.FavoritesAddWordsAdapter
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
class FavoritesAddWordsAdapter {
    private var xi: ,
    private val onPlayClicked: Function0<Unit>
    private val onStopClicked: Function0<Unit>
    private val showTranslation: Boolean
    fun FavoritesAddWordsAdapter(items: List<SentenceToWordsItem>, z: Boolean, onPlayClicked: Function0<Unit>, onStopClicked: Function0<Unit>): public {
        items = items
        showTranslation = z
        onPlayClicked = onPlayClicked
        onStopClicked = onStopClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: FavoritesAddItemCardBinding = FavoritesAddItemCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        holder.bind(items.get(position))
    }
    fun getItemCount(): Int {
        return items.size()
    }
    fun ViewHolder(favoritesAddWordsAdapter: FavoritesAddWordsAdapter, binding: FavoritesAddItemCardBinding): public {
        super(binding.getRoot())
        this$0 = favoritesAddWordsAdapter
        binding = binding
        binding.bookmarkAnimation.setAnimation("AnimationBookmark.json")
    }
    fun bind(item: SentenceToWordsItem): Unit {
        String str
        val favoritesAddItemCardBinding: FavoritesAddItemCardBinding = binding
        val favoritesAddWordsAdapter: FavoritesAddWordsAdapter = this$0
        if (item.getLemmaBase().length() > 0) {
        favoritesAddItemCardBinding.wordTextView.setText(item.getLemmaBase())
        favoritesAddItemCardBinding.clarificationTextView.setVisibility(0)
        val textView: TextView = favoritesAddItemCardBinding.clarificationTextView
        val word: String = item.getWord()
        if (item.getLemmaType().length() > 0) {
        str = " - " + item.getLemmaType()
        } else {
        str = ""
        textView.setText("(" + word + str + ")")
        } else {
        favoritesAddItemCardBinding.wordTextView.setText(item.getWord())
        favoritesAddItemCardBinding.clarificationTextView.setVisibility(8)
        favoritesAddItemCardBinding.buttonPlay.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FavoritesAddWordsAdapter.ViewHolder.bind$lambda$0$0(FavoritesAddWordsAdapter.this, view)
        })
        favoritesAddItemCardBinding.buttonStop.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        FavoritesAddWordsAdapter.ViewHolder.bind$lambda$0$1(FavoritesAddWordsAdapter.this, view)
        })
        if (favoritesAddWordsAdapter.showTranslation) {
        favoritesAddItemCardBinding.translationTextView.setText(item.getTranslation())
        } else {
        favoritesAddItemCardBinding.translationTextView.setText(item.getDescription())
        showPlayButton()
        setViewState(item.isAdded())
    }
    fun showPlayButton(): Unit {
        binding.buttonPlay.setVisibility(0)
        binding.buttonStop.setVisibility(8)
    }
    fun showStopButton(): Unit {
        binding.buttonStop.setVisibility(0)
        binding.buttonPlay.setVisibility(8)
    }
    fun setViewState(isAdded: Boolean): Unit {
        val favoritesAddItemCardBinding: FavoritesAddItemCardBinding = binding
        if (isAdded) {
        itemView.setBackgroundResource(R.drawable.bg_card_yellow_border)
        favoritesAddItemCardBinding.bookmarkAnimation.setVisibility(0)
        favoritesAddItemCardBinding.bookmarkAnimation.playAnimation()
        } else {
        itemView.setBackgroundResource(R.drawable.bg_pronunciation_card)
        favoritesAddItemCardBinding.bookmarkAnimation.setVisibility(8)
        favoritesAddItemCardBinding.bookmarkAnimation.cancelAnimation()
    }
}
