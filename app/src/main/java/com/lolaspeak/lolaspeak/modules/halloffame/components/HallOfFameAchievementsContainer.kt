package com.lolaspeak.lolaspeak.modules.halloffame.components

import android.content.Context
import android.content.res.TypedArray
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.HallOfFameAchievementsContainerBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import io.sentry.Session
import kotlin.Unit
import kotlin.jvm.functions.Function0
class HallOfFameAchievementsContainer : FrameLayout {
    private var xi: ,
    private var headerClickListener: Function0<Unit>
    fun HallOfFameAchievementsContainer(context: Context): public {
        this(context, null, 0, 6, null)
    }
    fun HallOfFameAchievementsContainer(context: Context, attributeSet: AttributeSet): public {
        this(context, attributeSet, 0, 4, null)
    }
    fun HallOfFameAchievementsContainer(context: Context, attributeSet: AttributeSet, i: Int): public {
        super(context, attributeSet, i)
        val inflate: HallOfFameAchievementsContainerBinding = HallOfFameAchievementsContainerBinding.inflate(LayoutInflater.from(context), this, true)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        inflate.headerContainer.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        HallOfFameAchievementsContainer._init_$lambda$0(HallOfFameAchievementsContainer.this, view)
        })
        val HallOfFameAchievementsContainer: Array<Int> = R.styleable.HallOfFameAchievementsContainer
        Intrinsics.checkNotNullExpressionValue(HallOfFameAchievementsContainer, "HallOfFameAchievementsContainer")
        val obtainStyledAttributes: TypedArray = context.obtainStyledAttributes(attributeSet, HallOfFameAchievementsContainer, i, 0)
        inflate.headerTextView.setText(obtainStyledAttributes.getString(R.styleable.HallOfFameAchievementsContainer_headerText))
        inflate.descriptionTextView.setText(obtainStyledAttributes.getString(R.styleable.HallOfFameAchievementsContainer_descriptionText))
        obtainStyledAttributes.recycle()
    }
    private var function0: Function0<Unit>
    fun getHeaderText(): CharSequence {
        val text: CharSequence = binding.headerTextView.getText()
        val text: return == null ? "" : text
    }
    fun setHeaderText(value: CharSequence): Unit {
        binding.headerTextView.setText(value)
    }
    fun getDescriptionText(): CharSequence {
        val text: CharSequence = binding.descriptionTextView.getText()
        val text: return == null ? "" : text
    }
    fun setDescriptionText(value: CharSequence): Unit {
        binding.descriptionTextView.setText(value)
    }
    fun setOnHeaderClickListener(listener: Function0<Unit>): Unit {
        headerClickListener = listener
    }
    fun addView(child: View, index: Int, params: LayoutParams): Unit {
        val hallOfFameAchievementsContainerBinding: HallOfFameAchievementsContainerBinding = binding
        if (hallOfFameAchievementsContainerBinding == null) {
        super.addView(child, index, params)
        } else {
        hallOfFameAchievementsContainerBinding.contentContainer.addView(child, index, params)
    }
}
