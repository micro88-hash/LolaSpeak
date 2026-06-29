package com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.PronunciationSymbolItemBinding
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationSymbolsAdapter
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import java.util.ArrayList
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function1
class PronunciationSymbolsAdapter {
    private var k: ,
    private var onItemClicked: Unit>
    fun PronunciationSymbolsAdapter(onItemClicked: Function1<Integer, Unit>): public {
        onItemClicked = onItemClicked
        data = ArrayList<>()
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: PronunciationSymbolItemBinding = PronunciationSymbolItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return SymbolViewHolder(this, inflate)
    }
    fun getItemCount(): Int {
        return data.size()
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        val transcriptionElementItem: TranscriptionElementItem = data.get(position)
        Intrinsics.checkNotNullExpressionValue(transcriptionElementItem, "get(...)")
        ((SymbolViewHolder) holder).bind(transcriptionElementItem)
    }
    fun setData(data: ArrayList<TranscriptionElementItem>): Unit {
        data.clear()
        data.addAll(data)
        notifyDataSetChanged()
    }
    fun SymbolViewHolder(pronunciationSymbolsAdapter: PronunciationSymbolsAdapter, binding: PronunciationSymbolItemBinding): public {
        super(binding.getRoot())
        this$0 = pronunciationSymbolsAdapter
        binding = binding
    }
    fun bind(transcriptionElementItem: TranscriptionElementItem): Unit {
        int i
        val view: View = itemView
        val pronunciationSymbolsAdapter: PronunciationSymbolsAdapter = this$0
        view.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view2) {
        PronunciationSymbolsAdapter.SymbolViewHolder.bind$lambda$0(PronunciationSymbolsAdapter.this, this, view2)
        })
        binding.symbolTextView.setText(transcriptionElementItem.getSymb())
        val textView: TextView = binding.symbolTextView
        val context: Context = itemView.getContext()
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[transcriptionElementItem.getRecognitionState().ordinal()]
        if (i2 == 1) {
        i = R.color.warnings_green
        } else if (i2 == 2) {
        i = R.color.warnings_yellow
        } else if (i2 == 3) {
        i = R.color.warnings_red
        } else {
        if (i2 != 4) {
        throw NoWhenBranchMatchedException()
        i = R.color.text_label04
        textView.setTextColor(ContextCompat.getColor(context, i))
    }
    private var iArr: Array<Int>
    private var iArr: Array<Int>
}
