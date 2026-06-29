package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.graphics.Insets
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGenericListViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchLanguageTestViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNameViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchNotificationTimeViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPersonalizationViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchPracticeGoalViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchSummaryViewBinding
import com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGenericListViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchLanguageTestViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNotificationTimeViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPracticeGoalViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class FirstLaunchPageAdapter {
    private var k: ,
    private val ITEM_TYPE_GOOD_COMPANY: Int
    private val ITEM_TYPE_GOOD_HANDS: Int
    private val ITEM_TYPE_LANGUAGE_TEST: Int
    private val ITEM_TYPE_NAME: Int
    private val ITEM_TYPE_NOTIFICATION_TIME: Int
    private val ITEM_TYPE_PERSONALIZATION: Int
    private val ITEM_TYPE_PRACTICE_GOAL: Int
    private val ITEM_TYPE_SUMMARY: Int
    private val ITEM_TYPE_WELCOME_ABOARD: Int
    private var onItemsSelected: Unit>
    private var onNameChanged: Unit>
    private val onNameEntered: Function0<Unit>
    private var onNotificationTimeChanged: Unit>
    private val onPersonalizationComplete: Function0<Unit>
    private val pages: List<FirstLaunchPageItem>
    fun FirstLaunchPageAdapter(pages: List<FirstLaunchPageItem>, onItemsSelected: Function2<FirstLaunchPageType, List<FirstLaunchListItem>, Unit>, onNotificationTimeChanged: Function2<Integer, Integer, Unit>, onNameChanged: Function1<String, Unit>, onNameEntered: Function0<Unit>, onPersonalizationComplete: Function0<Unit>): public {
        pages = pages
        onItemsSelected = onItemsSelected
        onNotificationTimeChanged = onNotificationTimeChanged
        onNameChanged = onNameChanged
        onNameEntered = onNameEntered
        onPersonalizationComplete = onPersonalizationComplete
    }
    fun getOnItemsSelected(): Unit> {
        return onItemsSelected
    }
    fun getOnNotificationTimeChanged(): Unit> {
        return onNotificationTimeChanged
    }
    fun getOnNameChanged(): Unit> {
        return onNameChanged
    }
    fun getOnNameEntered(): Function0<Unit> {
        return onNameEntered
    }
    fun getOnPersonalizationComplete(): Function0<Unit> {
        return onPersonalizationComplete
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FirstLaunchPageViewHolder {
        val from: LayoutInflater = LayoutInflater.from(parent.getContext())
        switch (viewType) {
        case 1:
        val inflate: FirstLaunchNotificationTimeViewBinding = FirstLaunchNotificationTimeViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return FirstLaunchNotificationTimeViewHolder(inflate, this)
        case 2:
        val inflate2: FirstLaunchPersonalizationViewBinding = FirstLaunchPersonalizationViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate2, "inflate(...)")
        return FirstLaunchPersonalizationViewHolder(inflate2, this)
        case 3:
        val inflate3: FirstLaunchNameViewBinding = FirstLaunchNameViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate3, "inflate(...)")
        return FirstLaunchNameViewHolder(inflate3, this)
        case 4:
        val inflate4: FirstLaunchWelcomeAboardViewBinding = FirstLaunchWelcomeAboardViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate4, "inflate(...)")
        return FirstLaunchWelcomeAboardViewHolder(inflate4)
        case 5:
        val inflate5: FirstLaunchGoodHandsViewBinding = FirstLaunchGoodHandsViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate5, "inflate(...)")
        return FirstLaunchGoodHandsViewHolder(inflate5)
        case 6:
        val inflate6: FirstLaunchGoodCompanyViewBinding = FirstLaunchGoodCompanyViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate6, "inflate(...)")
        return FirstLaunchGoodCompanyViewHolder(inflate6)
        case 7:
        val inflate7: FirstLaunchPracticeGoalViewBinding = FirstLaunchPracticeGoalViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate7, "inflate(...)")
        return FirstLaunchPracticeGoalViewHolder(inflate7, this)
        case 8:
        val inflate8: FirstLaunchLanguageTestViewBinding = FirstLaunchLanguageTestViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate8, "inflate(...)")
        return FirstLaunchLanguageTestViewHolder(inflate8)
        case 9:
        val inflate9: FirstLaunchSummaryViewBinding = FirstLaunchSummaryViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate9, "inflate(...)")
        return FirstLaunchSummaryViewHolder(inflate9)
        default:
        val inflate10: FirstLaunchGenericListViewBinding = FirstLaunchGenericListViewBinding.inflate(from, parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate10, "inflate(...)")
        return FirstLaunchGenericListViewHolder(inflate10, this)
    }
    fun onViewRecycled(holder: FirstLaunchPageViewHolder): Unit {
        super.onViewRecycled((FirstLaunchPageAdapter) holder)
        if (holder instanceof FirstLaunchWelcomeAboardViewHolder) {
        ((FirstLaunchWelcomeAboardViewHolder) holder).releaseResources()
        } else if (holder instanceof FirstLaunchGoodHandsViewHolder) {
        ((FirstLaunchGoodHandsViewHolder) holder).releaseResources()
    }
    fun getItemViewType(position: Int): Int {
        switch (WhenMappings.$EnumSwitchMapping$0[pages.get(position).getType().ordinal()]) {
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
        case 6:
        case 7:
        return 0
        case 8:
        return 1
        case 9:
        return 2
        case 10:
        return 3
        case 11:
        return 4
        case 12:
        return 5
        case 13:
        return 6
        case 14:
        return 7
        case 15:
        return 8
        case 16:
        return 9
        default:
        throw NoWhenBranchMatchedException()
    }
    fun getItemCount(): Int {
        return pages.size()
    }
    fun onBindViewHolder(holder: FirstLaunchPageViewHolder, position: Int): Unit {
        holder.bind(pages.get(position))
    }
    fun FirstLaunchPageViewHolder(itemView: View): public {
        super(itemView)
    }
    fun bind(item: FirstLaunchPageItem): Unit {
        applyWindowInsets()
    }
    fun applyWindowInsets(): Unit {
        val context: Context = itemView.getContext()
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)")
        val systemInsets: Insets = ContextExtKt.getSystemInsets(context)
        val itemView: View = itemView
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView")
        itemView.setPadding(itemView.getPaddingLeft(), systemInsets.top, itemView.getPaddingRight(), systemInsets.bottom)
    }
}
