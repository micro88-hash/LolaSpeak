package com.lolaspeak.lolaspeak.modules.languages.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.LanguagesDescriptionViewBinding
class LanguagesDescriptionAdapter {
    private var xi: ,
    fun getItemCount(): Int {
        return 1
    }
    fun setDescription(value: String): Unit {
        descriptionText = value
        notifyItemChanged(0)
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: LanguagesDescriptionViewBinding = LanguagesDescriptionViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        ((ViewHolder) holder).bind()
    }
    fun ViewHolder(languagesDescriptionAdapter: LanguagesDescriptionAdapter, binding: LanguagesDescriptionViewBinding): public {
        super(binding.getRoot())
        this$0 = languagesDescriptionAdapter
        binding = binding
    }
    fun bind(): Unit {
        binding.descriptionTextView.setText(this$0.descriptionText)
    }
}
