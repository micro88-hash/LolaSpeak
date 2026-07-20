package com.lolaspeak.lolaspeak.modules.unitcompleted.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SectionCompletedComponentBinding
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.SectionData
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class SectionCompletedComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : ConstraintLayout(context, attrs, defStyleAttr) {

    private val binding: SectionCompletedComponentBinding =
        SectionCompletedComponentBinding.inflate(LayoutInflater.from(context), this)

    fun setData(sectionData: SectionData) {
        DownloadImageTask(binding.sectionImageView).execute(sectionData.sectionImage, null)
        binding.sectionNameView.text = sectionData.sectionName
        binding.sectionNameView.setTextColor(
            context.getColor(JourneySectionResourcesHelper.getColorResource(sectionData.sectionNumber)),
        )
        binding.lessonsCountView.text = resources.getQuantityString(
            R.plurals.common_plural_lessons,
            sectionData.sectionLessons,
            sectionData.sectionLessons,
        )
        binding.sectionDataContainer.setBackgroundResource(
            JourneySectionResourcesHelper.getSectionBackgroundResource(sectionData.sectionNumber),
        )
        binding.sectionGlowView.setImageResource(
            JourneySectionResourcesHelper.getSectionCompletedGlowResource(sectionData.sectionNumber),
        )
        binding.sectionCompletedView.backgroundTintList = ContextCompat.getColorStateList(
            context,
            JourneySectionResourcesHelper.getColorResource(sectionData.sectionNumber),
        )
    }
}
