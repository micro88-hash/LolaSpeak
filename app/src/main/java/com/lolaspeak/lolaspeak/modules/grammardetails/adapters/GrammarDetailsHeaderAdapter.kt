package com.lolaspeak.lolaspeak.modules.grammardetails.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.GrammarDetailsHeaderBinding
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsHeaderAdapter
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
class GrammarDetailsHeaderAdapter {
    private var xi: ,
    private val improvedIndices: List<WordIndex>
    private val incorrectMeaning: Boolean
    private val mistakeIndices: List<WordIndex>
    private val onCloseClicked: Function0<Unit>
    private val onFavoritesClicked: Function0<Unit>
    private val originalText: String
    private val recognizedText: String
    private val titleRes: Int
    fun getItemCount(): Int {
        return 1
    }
    fun GrammarDetailsHeaderAdapter(i: Int, originalText: String, recognizedText: String, correctedText: String, z: Boolean, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, onCloseClicked: Function0<Unit>, onFavoritesClicked: Function0<Unit>): public {
        titleRes = i
        originalText = originalText
        recognizedText = recognizedText
        correctedText = correctedText
        incorrectMeaning = z
        mistakeIndices = mistakeIndices
        improvedIndices = improvedIndices
        onCloseClicked = onCloseClicked
        onFavoritesClicked = onFavoritesClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeaderViewHolder {
        val inflate: GrammarDetailsHeaderBinding = GrammarDetailsHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return HeaderViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: HeaderViewHolder, position: Int): Unit {
        holder.bind()
    }
    fun HeaderViewHolder(grammarDetailsHeaderAdapter: GrammarDetailsHeaderAdapter, binding: GrammarDetailsHeaderBinding): public {
        super(binding.getRoot())
        this$0 = grammarDetailsHeaderAdapter
        binding = binding
        binding.closeButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarDetailsHeaderAdapter.HeaderViewHolder._init_$lambda$0(GrammarDetailsHeaderAdapter.this, view)
        })
        binding.favoritesButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarDetailsHeaderAdapter.HeaderViewHolder._init_$lambda$1(GrammarDetailsHeaderAdapter.this, view)
        })
        if (itemView.getContext() != null) {
        val textView: TextView = binding.favoritesButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        textView.setBackground(BackgroundFactory.secondaryButton$default(backgroundFactory, context, 0.0f, 0.0f, 6, null))
    }
    fun bind(): Unit {
        val context: Context = binding.getRoot().getContext()
        if (context == null) {
        return
        binding.titleLabel.setText(this$0.titleRes)
        val favoritesButton: TextView = binding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        favoritesButton.setVisibility(this$0.originalText.length() > 0 ? 0 : 8)
        val originalTextView: TextView = binding.originalTextView
        Intrinsics.checkNotNullExpressionValue(originalTextView, "originalTextView")
        originalTextView.setVisibility(this$0.originalText.length() > 0 ? 0 : 8)
        binding.originalTextView.setText(this$0.originalText)
        if (this$0.incorrectMeaning) {
        binding.recognizedTextView.setText(this$0.recognizedText)
        binding.recognizedTextView.setTextColor(ContextCompat.getColor(context, R.color.text_label01))
        binding.correctedTextView.setText(this$0.correctedText)
        binding.correctedTextView.setTextColor(ContextCompat.getColor(context, R.color.warnings_green))
        return
        val recognizedTextView: TextView = binding.recognizedTextView
        Intrinsics.checkNotNullExpressionValue(recognizedTextView, "recognizedTextView")
        TextViewExtKt.setText(recognizedTextView, this$0.recognizedText, this$0.mistakeIndices, R.color.warnings_red)
        val correctedTextView: TextView = binding.correctedTextView
        Intrinsics.checkNotNullExpressionValue(correctedTextView, "correctedTextView")
        TextViewExtKt.setText(correctedTextView, this$0.correctedText, this$0.improvedIndices, R.color.warnings_green)
    }
}
