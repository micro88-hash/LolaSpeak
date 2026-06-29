package com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters

import android.content.Context
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PronunciationWordCardBinding
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationWordsAdapter
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
class PronunciationWordsAdapter {
    private var xi: ,
    private val onAddClicked: Function0<Unit>
    private val onPlayClicked: Function0<Unit>
    private val onStopClicked: Function0<Unit>
    fun PronunciationWordsAdapter(items: List<PronunciationDetailsItem>, onPlayClicked: Function0<Unit>, onStopClicked: Function0<Unit>, onAddClicked: Function0<Unit>): public {
        items = items
        onPlayClicked = onPlayClicked
        onStopClicked = onStopClicked
        onAddClicked = onAddClicked
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: PronunciationWordCardBinding = PronunciationWordCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        holder.bind(items.get(position))
    }
    fun getItemCount(): Int {
        return items.size()
    }
    fun ViewHolder(pronunciationWordsAdapter: PronunciationWordsAdapter, binding: PronunciationWordCardBinding): public {
        super(binding.getRoot())
        this$0 = pronunciationWordsAdapter
        binding = binding
    }
    fun bind(item: PronunciationDetailsItem): Unit {
        val pronunciationWordCardBinding: PronunciationWordCardBinding = binding
        val pronunciationWordsAdapter: PronunciationWordsAdapter = this$0
        pronunciationWordCardBinding.wordTextView.setText(item.getWord())
        pronunciationWordCardBinding.transcriptionTextView.setText(item.getTranscription())
        applyRecognitionResults(item)
        pronunciationWordCardBinding.wordButtonPlay.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        PronunciationWordsAdapter.ViewHolder.bind$lambda$0$0(PronunciationWordsAdapter.this, view)
        })
        pronunciationWordCardBinding.wordButtonStop.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        PronunciationWordsAdapter.ViewHolder.bind$lambda$0$1(PronunciationWordsAdapter.this, view)
        })
        pronunciationWordCardBinding.favoritesButton.setVisibility(item.getAvailableInFavorites() ? 0 : 4)
        pronunciationWordCardBinding.favoritesButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        PronunciationWordsAdapter.ViewHolder.bind$lambda$0$2(PronunciationWordsAdapter.this, view)
        })
    }
    fun applyRecognitionResults(item: PronunciationDetailsItem): Unit {
        int i
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val color: Int = ContextCompat.getColor(context, R.color.warnings_green)
        val color2: Int = ContextCompat.getColor(context, R.color.warnings_yellow)
        val color3: Int = ContextCompat.getColor(context, R.color.warnings_red)
        val color4: Int = ContextCompat.getColor(context, R.color.text_label04)
        val spannableString: SpannableString = SpannableString(item.getTranscription())
        for (TranscriptionElementItem transcriptionElementItem : item.getTranscriptionElements()) {
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[transcriptionElementItem.getRecognitionState().ordinal()]
        if (i2 == 1) {
        i = color
        } else if (i2 == 2) {
        i = color2
        } else if (i2 == 3) {
        i = color3
        } else {
        if (i2 != 4) {
        throw NoWhenBranchMatchedException()
        i = color4
        try {
        spannableString.setSpan(ForegroundColorSpan(i), transcriptionElementItem.getStartIndex() - item.getTranscriptionStartIndex(), transcriptionElementItem.getEndIndex() - item.getTranscriptionStartIndex(), 33)
        } catch (Exception e) {
        e.printStackTrace()
        binding.transcriptionTextView.setText(spannableString, TextView.BufferType.SPANNABLE)
    }
    fun showPlayButton(): Unit {
        binding.wordButtonPlay.setVisibility(0)
        binding.wordButtonStop.setVisibility(8)
    }
    fun showStopButton(): Unit {
        binding.wordButtonStop.setVisibility(0)
        binding.wordButtonPlay.setVisibility(8)
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
