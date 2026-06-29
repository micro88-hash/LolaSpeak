package com.lolaspeak.lolaspeak.modules.unitcompleted.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SectionCompletedComponentBinding
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.SectionData
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import io.sentry.Session
class SectionCompletedComponent : ConstraintLayout {
    private var xi: ,
    fun SectionCompletedComponent(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun SectionCompletedComponent(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun SectionCompletedComponent(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: SectionCompletedComponentBinding = SectionCompletedComponentBinding.inflate(LayoutInflater.from(context), this)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
    }
    fun setData(sectionData: SectionData): Unit {
        val sectionCompletedComponentBinding: SectionCompletedComponentBinding = binding
        val sectionImageView: ImageView = sectionCompletedComponentBinding.sectionImageView
        Intrinsics.checkNotNullExpressionValue(sectionImageView, "sectionImageView")
        DownloadImageTask.execute$default(DownloadImageTask(sectionImageView), sectionData.getSectionImage(), null, 2, null)
        sectionCompletedComponentBinding.sectionNameView.setText(sectionData.getSectionName())
        sectionCompletedComponentBinding.sectionNameView.setTextColor(getContext().getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(sectionData.getSectionNumber())))
        sectionCompletedComponentBinding.lessonsCountView.setText(getResources().getQuantityString(R.plurals.common_plural_lessons, sectionData.getSectionLessons(), Integer.valueOf(sectionData.getSectionLessons())))
        sectionCompletedComponentBinding.sectionDataContainer.setBackgroundResource(JourneySectionResourcesHelper.INSTANCE.getSectionBackgroundResource(sectionData.getSectionNumber()))
        sectionCompletedComponentBinding.sectionGlowView.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionCompletedGlowResource(sectionData.getSectionNumber()))
        sectionCompletedComponentBinding.sectionCompletedView.setBackgroundTintList(ContextCompat.getColorStateList(getContext(), JourneySectionResourcesHelper.INSTANCE.getColorResource(sectionData.getSectionNumber())))
    }
}
