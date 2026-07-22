package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter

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
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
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

class FirstLaunchPageAdapter(
    private val pages: List<FirstLaunchPageItem>,
    val onItemsSelected: (FirstLaunchPageType, List<FirstLaunchListItem>) -> Unit,
    val onNotificationTimeChanged: (Int, Int) -> Unit,
    val onNameChanged: (String) -> Unit,
    val onNameEntered: () -> Unit,
    val onPersonalizationComplete: () -> Unit
) : RecyclerView.Adapter<FirstLaunchPageAdapter.FirstLaunchPageViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FirstLaunchPageViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            ITEM_TYPE_NOTIFICATION_TIME -> {
                val binding = FirstLaunchNotificationTimeViewBinding.inflate(inflater, parent, false)
                FirstLaunchNotificationTimeViewHolder(binding, this)
            }
            ITEM_TYPE_PERSONALIZATION -> {
                val binding = FirstLaunchPersonalizationViewBinding.inflate(inflater, parent, false)
                FirstLaunchPersonalizationViewHolder(binding, this)
            }
            ITEM_TYPE_NAME -> {
                val binding = FirstLaunchNameViewBinding.inflate(inflater, parent, false)
                FirstLaunchNameViewHolder(binding, this)
            }
            ITEM_TYPE_WELCOME_ABOARD -> {
                val binding = FirstLaunchWelcomeAboardViewBinding.inflate(inflater, parent, false)
                FirstLaunchWelcomeAboardViewHolder(binding)
            }
            ITEM_TYPE_GOOD_HANDS -> {
                val binding = FirstLaunchGoodHandsViewBinding.inflate(inflater, parent, false)
                FirstLaunchGoodHandsViewHolder(binding)
            }
            ITEM_TYPE_GOOD_COMPANY -> {
                val binding = FirstLaunchGoodCompanyViewBinding.inflate(inflater, parent, false)
                FirstLaunchGoodCompanyViewHolder(binding)
            }
            ITEM_TYPE_PRACTICE_GOAL -> {
                val binding = FirstLaunchPracticeGoalViewBinding.inflate(inflater, parent, false)
                FirstLaunchPracticeGoalViewHolder(binding, this)
            }
            ITEM_TYPE_LANGUAGE_TEST -> {
                val binding = FirstLaunchLanguageTestViewBinding.inflate(inflater, parent, false)
                FirstLaunchLanguageTestViewHolder(binding)
            }
            ITEM_TYPE_SUMMARY -> {
                val binding = FirstLaunchSummaryViewBinding.inflate(inflater, parent, false)
                FirstLaunchSummaryViewHolder(binding)
            }
            else -> {
                val binding = FirstLaunchGenericListViewBinding.inflate(inflater, parent, false)
                FirstLaunchGenericListViewHolder(binding, this)
            }
        }
    }

    override fun onViewRecycled(holder: FirstLaunchPageViewHolder) {
        super.onViewRecycled(holder)
        when (holder) {
            is FirstLaunchWelcomeAboardViewHolder -> holder.releaseResources()
            is FirstLaunchGoodHandsViewHolder -> holder.releaseResources()
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (pages[position].type) {
            FirstLaunchPageType.HOW_DID_YOU_FIND,
            FirstLaunchPageType.AGE,
            FirstLaunchPageType.ENGLISH_LEVEL,
            FirstLaunchPageType.HOWS,
            FirstLaunchPageType.WHYS,
            FirstLaunchPageType.STRUGGLES,
            FirstLaunchPageType.FAVORITE_TOPIC,
            -> ITEM_TYPE_GENERIC_LIST
            FirstLaunchPageType.NOTIFICATION_TIME -> ITEM_TYPE_NOTIFICATION_TIME
            FirstLaunchPageType.PERSONALIZATION -> ITEM_TYPE_PERSONALIZATION
            FirstLaunchPageType.NAME -> ITEM_TYPE_NAME
            FirstLaunchPageType.WELCOME_ABOARD -> ITEM_TYPE_WELCOME_ABOARD
            FirstLaunchPageType.GOOD_HANDS -> ITEM_TYPE_GOOD_HANDS
            FirstLaunchPageType.GOOD_COMPANY -> ITEM_TYPE_GOOD_COMPANY
            FirstLaunchPageType.PRACTICE_GOAL -> ITEM_TYPE_PRACTICE_GOAL
            FirstLaunchPageType.LANGUAGE_TEST -> ITEM_TYPE_LANGUAGE_TEST
            FirstLaunchPageType.SUMMARY -> ITEM_TYPE_SUMMARY
        }
    }

    override fun getItemCount(): Int = pages.size

    override fun onBindViewHolder(holder: FirstLaunchPageViewHolder, position: Int) {
        holder.bind(pages[position])
    }

    abstract class FirstLaunchPageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        open fun bind(item: FirstLaunchPageItem) {
            applyWindowInsets()
        }

        protected open fun applyWindowInsets() {
            val systemInsets: Insets = itemView.context.getSystemInsets()
            itemView.setPadding(
                itemView.paddingLeft,
                systemInsets.top,
                itemView.paddingRight,
                systemInsets.bottom,
            )
        }
    }

    private companion object {
        private const val ITEM_TYPE_GENERIC_LIST = 0
        private const val ITEM_TYPE_NOTIFICATION_TIME = 1
        private const val ITEM_TYPE_PERSONALIZATION = 2
        private const val ITEM_TYPE_NAME = 3
        private const val ITEM_TYPE_WELCOME_ABOARD = 4
        private const val ITEM_TYPE_GOOD_HANDS = 5
        private const val ITEM_TYPE_GOOD_COMPANY = 6
        private const val ITEM_TYPE_PRACTICE_GOAL = 7
        private const val ITEM_TYPE_LANGUAGE_TEST = 8
        private const val ITEM_TYPE_SUMMARY = 9
    }
}
