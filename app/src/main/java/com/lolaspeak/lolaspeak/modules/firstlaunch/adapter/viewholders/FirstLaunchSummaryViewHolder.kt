package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.ScalingHeaderView
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchSummaryListItemAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import com.lolaspeak.lolaspeak.modules.languages.helpers.UserLanguageHelper
import java.util.List
import kotlin.text.StringsKt
class FirstLaunchSummaryViewHolder {
    private var xi: ,
    private val howsListAdapter: FirstLaunchSummaryListItemAdapter
    private val strugglesListAdapter: FirstLaunchSummaryListItemAdapter
    private val topicsListAdapter: FirstLaunchSummaryListItemAdapter
    private val whysListAdapter: FirstLaunchSummaryListItemAdapter
    fun FirstLaunchSummaryViewHolder(r14: FirstLaunchSummaryViewBinding): public {
        /*
        Method dump skipped, instructions count: 458
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding):void")
    }
    fun setSummaryData(name: String, englishLevel: EnglishLevel, practiceGoal: PracticeGoal, currentLanguage: String, currentLanguageName: String, struggleItems: List<FirstLaunchSummaryListItem>, whysItems: List<FirstLaunchSummaryListItem>, topicItems: List<FirstLaunchSummaryListItem>, howsItems: List<FirstLaunchSummaryListItem>): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        val firstLaunchSummaryViewBinding: FirstLaunchSummaryViewBinding = binding
        if (name.length() == 0) {
        val scalingHeaderView: ScalingHeaderView = firstLaunchSummaryViewBinding.headerView
        val string: String = context.getString(R.string.onboarding_summary_header)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        scalingHeaderView.setTitleText(string)
        } else {
        val string2: String = context.getString(R.string.onboarding_summary_header_with_name, name)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        firstLaunchSummaryViewBinding.headerView.setTitleText(string2)
        firstLaunchSummaryViewBinding.englishLevelItem.itemIcon.setImageResource(englishLevel.getImageResource())
        firstLaunchSummaryViewBinding.englishLevelItem.itemLabel.setText(englishLevel.getTitleResource())
        firstLaunchSummaryViewBinding.practiceGoalItem.itemIcon.setImageResource(practiceGoal.getIconResource())
        firstLaunchSummaryViewBinding.practiceGoalItem.itemLabel.setText(practiceGoal.getTitle(context))
        firstLaunchSummaryViewBinding.languageItemIcon.setImageResource(UserLanguageHelper.INSTANCE.getIconResource(currentLanguage))
        val string3: String = context.getString(R.string.onboarding_summary_language_description, currentLanguageName)
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)")
        val spannableString: SpannableString = SpannableString(string3)
        val spannableString2: SpannableString = spannableString
        int indexOf$default = indexOf$default((CharSequence) spannableString2, currentLanguageName, 0, false, 6, (Object) null)
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(context, R.color.text_label01)), indexOf$default, currentLanguageName.length() + indexOf$default, 33)
        firstLaunchSummaryViewBinding.languageItemLabel.setText(spannableString2, TextView.BufferType.SPANNABLE)
        if (struggleItems.isEmpty()) {
        firstLaunchSummaryViewBinding.strugglesContainer.getRoot().setVisibility(8)
        } else {
        firstLaunchSummaryViewBinding.strugglesContainer.getRoot().setVisibility(0)
        strugglesListAdapter.submitList(struggleItems)
        if (whysItems.isEmpty()) {
        firstLaunchSummaryViewBinding.whysContainer.getRoot().setVisibility(8)
        } else {
        firstLaunchSummaryViewBinding.whysContainer.getRoot().setVisibility(0)
        whysListAdapter.submitList(whysItems)
        if (topicItems.isEmpty()) {
        firstLaunchSummaryViewBinding.topicsContainer.getRoot().setVisibility(8)
        } else {
        firstLaunchSummaryViewBinding.topicsContainer.getRoot().setVisibility(0)
        topicsListAdapter.submitList(topicItems)
        if (howsItems.isEmpty()) {
        firstLaunchSummaryViewBinding.howsContainer.getRoot().setVisibility(8)
        } else {
        firstLaunchSummaryViewBinding.howsContainer.getRoot().setVisibility(0)
        howsListAdapter.submitList(howsItems)
    }
}
