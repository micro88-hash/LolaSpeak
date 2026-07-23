package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.TextView
import androidx.annotation.StringRes
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexWrap
import com.google.android.flexbox.FlexboxLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryListBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchSummaryListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper

class FirstLaunchSummaryViewHolder(
    private val binding: FirstLaunchSummaryViewBinding,
) : FirstLaunchPageAdapter.FirstLaunchPageViewHolder(binding.root) {

    private val strugglesListAdapter = FirstLaunchSummaryListItemAdapter(itemsMatchParentWidth = true)
    private val whysListAdapter = FirstLaunchSummaryListItemAdapter(itemsMatchParentWidth = true)
    private val topicsListAdapter = FirstLaunchSummaryListItemAdapter(itemsMatchParentWidth = false)
    private val howsListAdapter = FirstLaunchSummaryListItemAdapter(itemsMatchParentWidth = true)

    init {
        setupList(
            binding.strugglesContainer,
            strugglesListAdapter,
            R.string.onboarding_summary_struggles_header,
            matchParent = true,
        )
        setupList(
            binding.whysContainer,
            whysListAdapter,
            R.string.onboarding_summary_reasons_header,
            matchParent = true,
        )
        setupList(
            binding.topicsContainer,
            topicsListAdapter,
            R.string.onboarding_summary_topics_header,
            matchParent = false,
        )
        setupList(
            binding.howsContainer,
            howsListAdapter,
            R.string.onboarding_summary_sources_header,
            matchParent = true,
        )
    }

    fun setSummaryData(
        name: String,
        englishLevel: EnglishLevel,
        practiceGoal: PracticeGoal,
        currentLanguage: String,
        currentLanguageName: String,
        struggleItems: List<FirstLaunchSummaryListItem>,
        whysItems: List<FirstLaunchSummaryListItem>,
        topicItems: List<FirstLaunchSummaryListItem>,
        howsItems: List<FirstLaunchSummaryListItem>,
    ) {
        val context = itemView.context ?: return
        if (name.isEmpty()) {
            binding.headerView.setTitleText(context.getString(R.string.onboarding_summary_header))
        } else {
            binding.headerView.setTitleText(
                context.getString(R.string.onboarding_summary_header_with_name, name),
            )
        }
        binding.englishLevelItem.itemIcon.setImageResource(englishLevel.imageResource)
        binding.englishLevelItem.itemLabel.setText(englishLevel.titleResource)
        binding.practiceGoalItem.itemIcon.setImageResource(practiceGoal.iconResource)
        binding.practiceGoalItem.itemLabel.text = practiceGoal.getTitle(context)
        binding.languageItemIcon.setImageResource(UserLanguageHelper.getIconResource(currentLanguage))
        val languageDescription = context.getString(
            R.string.onboarding_summary_language_description,
            currentLanguageName,
        )
        val spannable = SpannableString(languageDescription)
        val start = languageDescription.indexOf(currentLanguageName)
        spannable.setSpan(
            ForegroundColorSpan(ContextCompat.getColor(context, R.color.text_label01)),
            start,
            start + currentLanguageName.length,
            SpannableString.SPAN_EXCLUSIVE_EXCLUSIVE,
        )
        binding.languageItemLabel.setText(spannable, TextView.BufferType.SPANNABLE)
        if (struggleItems.isEmpty()) {
            binding.strugglesContainer.root.visibility = View.GONE
        } else {
            binding.strugglesContainer.root.visibility = View.VISIBLE
            strugglesListAdapter.submitList(struggleItems)
        }
        if (whysItems.isEmpty()) {
            binding.whysContainer.root.visibility = View.GONE
        } else {
            binding.whysContainer.root.visibility = View.VISIBLE
            whysListAdapter.submitList(whysItems)
        }
        if (topicItems.isEmpty()) {
            binding.topicsContainer.root.visibility = View.GONE
        } else {
            binding.topicsContainer.root.visibility = View.VISIBLE
            topicsListAdapter.submitList(topicItems)
        }
        if (howsItems.isEmpty()) {
            binding.howsContainer.root.visibility = View.GONE
        } else {
            binding.howsContainer.root.visibility = View.VISIBLE
            howsListAdapter.submitList(howsItems)
        }
    }

    private fun setupList(
        container: FirstLaunchSummaryListBinding,
        adapter: FirstLaunchSummaryListItemAdapter,
        @StringRes labelRes: Int,
        matchParent: Boolean,
    ) {
        container.listLabel.setText(labelRes)
        container.listView.apply {
            layoutManager = if (matchParent) {
                LinearLayoutManager(context, RecyclerView.VERTICAL, false)
            } else {
                FlexboxLayoutManager(context).apply {
                    flexDirection = FlexDirection.ROW
                    flexWrap = FlexWrap.WRAP
                }
            }
            isNestedScrollingEnabled = false
            this.adapter = adapter
        }
    }
}
