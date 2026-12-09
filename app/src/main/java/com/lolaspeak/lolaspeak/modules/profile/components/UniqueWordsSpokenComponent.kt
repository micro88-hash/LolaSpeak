package com.lolaspeak.lolaspeak.modules.profile.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.databinding.UniqueWordsSpokenComponentBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.model.progress.WordStatisticData

class UniqueWordsSpokenComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: UniqueWordsSpokenComponentBinding =
        UniqueWordsSpokenComponentBinding.inflate(LayoutInflater.from(context), this, true)

    init {
        background = BackgroundFactory.cardViewNormal(context)
    }

    fun setData(data: WordStatisticData) {
        binding.phrasalVerbsItem.setData(
            data.phrasalVerbs.amount,
            data.phrasalVerbs.totalAmount
        )
        binding.advancedVocabularyItem.setData(
            data.advancedVocabulary.amount,
            data.advancedVocabulary.totalAmount
        )
        binding.slangItem.setData(data.slang.amount, data.slang.totalAmount)
        binding.idiomsItem.setData(data.idioms.amount, data.idioms.totalAmount)
    }
}
