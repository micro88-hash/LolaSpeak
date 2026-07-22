package com.lolaspeak.lolaspeak.modules.contentfilter.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.SpeakFilterComponentBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.networking.DownloadImageTask

class ContentFilterComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private val binding: SpeakFilterComponentBinding =
        SpeakFilterComponentBinding.inflate(LayoutInflater.from(context), this, true)

    private var onRemoveButtonClicked: (() -> Unit)? = null
    private var onFilterButtonClicked: ((ContentFilterKind) -> Unit)? = null

    init {
        binding.removeFiltersButton.setOnClickListener { view ->
            view.performHapticFeedback()
            resetFilters()
            onRemoveButtonClicked?.invoke()
        }
        binding.levelButton.setOnClickListener { view ->
            view.performHapticFeedback()
            onFilterButtonClicked?.invoke(ContentFilterKind.LEVEL)
        }
        binding.categoryButton.setOnClickListener { view ->
            view.performHapticFeedback()
            onFilterButtonClicked?.invoke(ContentFilterKind.CATEGORY)
        }
        resetFilters()
    }

    private fun resetFilters() {
        binding.removeFiltersButton.visibility = View.GONE
        binding.levelChevron.visibility = View.VISIBLE
        binding.levelImage.visibility = View.GONE
        binding.levelImage.setImageResource(R.color.transparent)
        binding.levelButton.background = BackgroundFactory.listItemNormal(context, 16f, 1f)
        binding.levelText.setText(R.string.screen_speak_filter_all_levels)
        binding.categoryChevron.visibility = View.VISIBLE
        binding.categoryImage.visibility = View.GONE
        binding.categoryImage.setImageResource(R.color.transparent)
        binding.categoryButton.background = BackgroundFactory.listItemNormal(context, 16f, 1f)
        binding.categoryText.setText(R.string.screen_speak_filter_all_categories)
    }

    fun setFilter(contentFilter: ContentFilter) {
        binding.removeFiltersButton.visibility = View.VISIBLE
        when (contentFilter.kind) {
            ContentFilterKind.LEVEL -> {
                binding.levelChevron.visibility = View.GONE
                binding.levelImage.visibility = View.VISIBLE
                binding.levelImage.setImageResource(contentFilter.imageResId)
                binding.levelButton.background =
                    BackgroundFactory.listItemSelected(context, 16f, 1f)
                binding.levelText.setText(contentFilter.titleResId)
            }
            ContentFilterKind.CATEGORY -> {
                binding.categoryChevron.visibility = View.GONE
                binding.categoryImage.visibility = View.VISIBLE
                DownloadImageTask(binding.categoryImage).execute(contentFilter.imageUrl)
                binding.categoryButton.background =
                    BackgroundFactory.listItemSelected(context, 16f, 1f)
                binding.categoryText.text = contentFilter.titleText
            }
        }
    }

    fun setOnRemoveButtonClickListener(listener: () -> Unit) {
        onRemoveButtonClicked = listener
    }

    fun setOnFilterButtonClickListener(listener: (ContentFilterKind) -> Unit) {
        onFilterButtonClicked = listener
    }

    override fun onInterceptTouchEvent(e: MotionEvent): Boolean {
        parent.requestDisallowInterceptTouchEvent(true)
        return super.onInterceptTouchEvent(e)
    }
}
