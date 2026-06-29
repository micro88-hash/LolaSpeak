package com.lolaspeak.lolaspeak.modules.grammardetails.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.GrammarCorrectionItemBinding
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem
class GrammarCorrectionAdapter {
    private var xi: ,
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GrammarCorrectionViewHolder {
        val inflate: GrammarCorrectionItemBinding = GrammarCorrectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return GrammarCorrectionViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: GrammarCorrectionViewHolder, position: Int): Unit {
        val item: Correction = getItem(position)
        Intrinsics.checkNotNull(item)
        holder.bind(item)
    }
    fun GrammarCorrectionViewHolder(grammarCorrectionAdapter: GrammarCorrectionAdapter, binding: GrammarCorrectionItemBinding): public {
        super(binding.getRoot())
        this$0 = grammarCorrectionAdapter
        binding = binding
    }
    fun bind(item: Correction): Unit {
        binding.correctTextView.setText(item.getCorrect())
        binding.wrongTextView.setText(item.getWrong())
    }
    private var d2: ,
    private var k: ,
    fun areContentsTheSame(oldItem: Correction, newItem: Correction): Boolean {
        return Intrinsics.areEqual(oldItem, newItem)
    }
}
