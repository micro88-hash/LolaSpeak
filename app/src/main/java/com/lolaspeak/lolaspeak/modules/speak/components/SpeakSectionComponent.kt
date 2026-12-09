package com.lolaspeak.lolaspeak.modules.speak.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.SpeakSectionComponentBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.speak.adapters.SpeakListItemAdapter
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType

class SpeakSectionComponent @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: SpeakSectionComponentBinding =
        SpeakSectionComponentBinding.inflate(LayoutInflater.from(context), this, true)

    private val speakListItemAdapter: SpeakListItemAdapter
    private var onAllClickListener: (() -> Unit)? = null
    private var onItemClickListener: ((SpeakListItem) -> Unit)? = null
    private var speakPracticeType: SpeakPracticeType = SpeakPracticeType.FREE_SPEAKING
    private var speakListItems: List<SpeakListItem> = emptyList()

    init {
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.SpeakSectionComponent, defStyleAttr, 0)
        val typeIndex = typedArray.getInt(R.styleable.SpeakSectionComponent_speakPracticeType, -1)
        speakPracticeType = if (typeIndex >= 0) {
            SpeakPracticeType.values()[typeIndex]
        } else {
            SpeakPracticeType.FREE_SPEAKING
        }
        typedArray.recycle()
        binding.iconImage.setImageResource(speakPracticeType.iconRes)
        binding.titleLabel.setText(speakPracticeType.titleRes)
        binding.allButton.background = BackgroundFactory.secondaryButton(context, 16f, 1f)
        binding.allButton.setOnClickListener {
            binding.allButton.performHapticFeedback()
            onAllClickListener?.invoke()
        }
        binding.itemsRecyclerView.itemAnimator = null
        binding.itemsRecyclerView.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.itemsRecyclerView.addItemDecoration(
            RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 16f), false)
        )
        speakListItemAdapter = SpeakListItemAdapter { item ->
            binding.itemsRecyclerView.performHapticFeedback()
            onItemClickListener?.invoke(item)
        }
        binding.itemsRecyclerView.adapter = speakListItemAdapter
    }

    fun setItems(items: List<SpeakListItem>) {
        if (speakListItems == items) return
        speakListItems = items
        speakListItemAdapter.submitList(items) {
            binding.itemsRecyclerView.post {
                binding.itemsRecyclerView.smoothScrollToPosition(0)
            }
        }
    }

    fun setOnAllClickListener(listener: () -> Unit) {
        onAllClickListener = listener
    }

    fun setOnItemClickListener(listener: (SpeakListItem) -> Unit) {
        onItemClickListener = listener
    }
}
