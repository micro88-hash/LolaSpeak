package com.lolaspeak.lolaspeak.modules.profile.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.databinding.UniqueWordsSpokenComponentBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.networking.model.progress.WordStatisticData
import io.sentry.Session
class UniqueWordsSpokenComponent : FrameLayout {
    private var xi: ,
    fun UniqueWordsSpokenComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun UniqueWordsSpokenComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun UniqueWordsSpokenComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: UniqueWordsSpokenComponentBinding = UniqueWordsSpokenComponentBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
    }
    fun setData(data: WordStatisticData): Unit {
        binding.phrasalVerbsItem.setData(data.getPhrasalVerbs().getAmount(), data.getPhrasalVerbs().getTotalAmount())
        binding.advancedVocabularyItem.setData(data.getAdvancedVocabulary().getAmount(), data.getAdvancedVocabulary().getTotalAmount())
        binding.slangItem.setData(data.getSlang().getAmount(), data.getSlang().getTotalAmount())
        binding.idiomsItem.setData(data.getIdioms().getAmount(), data.getIdioms().getTotalAmount())
    }
}
