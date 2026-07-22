package com.lolaspeak.lolaspeak.modules.halloffame.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.HallOfFameAchievementsContainerBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory

class HallOfFameAchievementsContainer @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private lateinit var binding: HallOfFameAchievementsContainerBinding
    private var headerClickListener: (() -> Unit)? = null

    init {
        binding = HallOfFameAchievementsContainerBinding.inflate(
            LayoutInflater.from(context),
            this,
            true
        )
        background = BackgroundFactory.cardViewNormal(context)
        binding.headerContainer.setOnClickListener {
            headerClickListener?.invoke()
        }
        val typedArray = context.obtainStyledAttributes(
            attrs,
            R.styleable.HallOfFameAchievementsContainer,
            defStyleAttr,
            0
        )
        binding.headerTextView.text =
            typedArray.getString(R.styleable.HallOfFameAchievementsContainer_headerText)
        binding.descriptionTextView.text =
            typedArray.getString(R.styleable.HallOfFameAchievementsContainer_descriptionText)
        typedArray.recycle()
    }

    var headerText: CharSequence
        get() = binding.headerTextView.text ?: ""
        set(value) {
            binding.headerTextView.text = value
        }

    var descriptionText: CharSequence
        get() = binding.descriptionTextView.text ?: ""
        set(value) {
            binding.descriptionTextView.text = value
        }

    fun setOnHeaderClickListener(listener: () -> Unit) {
        headerClickListener = listener
    }

    override fun addView(child: View?, index: Int, params: ViewGroup.LayoutParams?) {
        if (!::binding.isInitialized) {
            super.addView(child, index, params)
            return
        }
        binding.contentContainer.addView(child, index, params)
    }
}
