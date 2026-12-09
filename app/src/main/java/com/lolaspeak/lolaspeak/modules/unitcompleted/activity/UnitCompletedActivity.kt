package com.lolaspeak.lolaspeak.modules.unitcompleted.activity

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.view.updatePadding
import androidx.viewpager.widget.ViewPager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ViewPagerAdapter
import com.lolaspeak.lolaspeak.databinding.ActivityUnitCompletedBinding
import com.lolaspeak.lolaspeak.extensions.getSystemInsets
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.components.AchievementComponent
import com.lolaspeak.lolaspeak.modules.leaderboard.components.LeaderboardComponent
import com.lolaspeak.lolaspeak.modules.unitcompleted.UnitCompletedConfigurator
import com.lolaspeak.lolaspeak.modules.unitcompleted.components.AwardProgressComponent
import com.lolaspeak.lolaspeak.modules.unitcompleted.components.SectionCompletedComponent
import com.lolaspeak.lolaspeak.modules.unitcompleted.components.UnitCompletedComponent
import com.lolaspeak.lolaspeak.modules.unitcompleted.interactor.UnitCompletedInteractorInput
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPage
import com.lolaspeak.lolaspeak.modules.unitcompleted.model.UnitCompletedPageType
import com.lolaspeak.lolaspeak.modules.unitcompleted.router.UnitCompletedRouterInput

class UnitCompletedActivity : LocalizedActivity(), UnitCompletedActivityInput {

    private lateinit var interactor: UnitCompletedInteractorInput
    private lateinit var router: UnitCompletedRouterInput
    private lateinit var binding: ActivityUnitCompletedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUnitCompletedBinding.inflate(layoutInflater)
        setContentView(binding.root)
        UnitCompletedConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: UnitCompletedInteractorInput, router: UnitCompletedRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.viewPager.addOnPageChangeListener(object : ViewPager.SimpleOnPageChangeListener() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val pageCount = binding.viewPager.adapter?.count ?: 0
                val tabIndex = if (resources.isRtl) pageCount - 1 - position else position
                binding.tabLayout.getTabAt(tabIndex)?.select()
                binding.continueButton.setText(
                    if (position < pageCount - 1) {
                        R.string.screen_practice_guide_control_next
                    } else {
                        R.string.screen_practice_modal_exit_button_close
                    }
                )
                interactor.onPageSelected(position)
            }
        })
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            val pageCount = binding.viewPager.adapter?.count ?: 0
            val currentIndex = if (resources.isRtl) {
                pageCount - 1 - binding.viewPager.currentItem
            } else {
                binding.viewPager.currentItem
            }
            if (currentIndex < pageCount - 1) {
                binding.viewPager.currentItem = binding.viewPager.currentItem + 1
            } else {
                interactor.close()
            }
        }
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
    }

    override fun close() {
        router.close()
    }

    override fun shareAchievement(shareImageUrl: String) {
        router.openShareAchievement(shareImageUrl)
    }

    override fun displayViewPager(pages: List<UnitCompletedPage>) {
        val views = ArrayList<View>()
        for (page in pages) {
            when (page.type) {
                UnitCompletedPageType.UNIT_COMPLETED -> {
                    if (page.unitData != null) {
                        val component = UnitCompletedComponent(this)
                        component.updatePadding(top = getSystemInsets().top)
                        component.setCountText(page.unitData.unitNumber)
                        component.setOnShareClickListener {
                            interactor.shareUnitCompleted(page.unitData!!.shareImageUrl)
                        }
                        views.add(component)
                    }
                }
                UnitCompletedPageType.SECTION_COMPLETED -> {
                    if (page.sectionData != null) {
                        val component = SectionCompletedComponent(this)
                        component.updatePadding(top = getSystemInsets().top)
                        component.setData(page.sectionData)
                        views.add(component)
                    }
                }
                UnitCompletedPageType.EARNED_AWARD -> {
                    if (page.earnedAward != null) {
                        val component = AchievementComponent(this)
                        component.updatePadding(top = getSystemInsets().top)
                        component.showShareButton(true)
                        component.setOnShareClickListener {
                            interactor.shareAchievement(page.earnedAward!!)
                        }
                        component.showTitle(false)
                        component.setLogo(page.earnedAward.bigImage)
                        component.setKind(page.earnedAward.kind)
                        component.setLevel(page.earnedAward.level)
                        component.setResult(page.earnedAward.kind, page.earnedAward.totalAmount)
                        views.add(component)
                    }
                }
                UnitCompletedPageType.AWARDS_IN_PROGRESS -> {
                    if (page.awardsInProgress.isNotEmpty()) {
                        val component = AwardProgressComponent(this)
                        component.updatePadding(top = getSystemInsets().top)
                        component.setData(page.awardsInProgress)
                        views.add(component)
                    }
                }
                UnitCompletedPageType.LEADERBOARD -> {
                    if (page.leaderboardData != null) {
                        val component = LeaderboardComponent(this)
                        component.setTopPadding(getSystemInsets().top)
                        component.initCollapsableHeader()
                        component.setData(
                            page.leaderboardData.leaderboardEndTimestamp,
                            page.leaderboardData.leaderboardLeagues,
                            page.leaderboardData.leaderboardUsers
                        )
                        views.add(component)
                    }
                }
            }
        }

        for (i in 0 until views.size) {
            val tabSize = UIHelper.dip2px(this, 8f)
            val indicator = ImageView(this)
            indicator.layoutParams = ViewGroup.LayoutParams(tabSize, tabSize)
            indicator.setImageResource(R.drawable.tab_selector)
            val tab = binding.tabLayout.newTab()
            tab.setCustomView(indicator)
            binding.tabLayout.addTab(tab)
        }
        for (touchable in binding.tabLayout.touchables) {
            touchable.isClickable = false
        }
        binding.viewPager.offscreenPageLimit = views.size - 1
        binding.viewPager.adapter = ViewPagerAdapter(views, resources.isRtl)
        binding.viewPager.post {
            binding.viewPager.setCurrentItem(0, false)
            binding.loader.visibility = View.GONE
        }
    }

    companion object {
        const val UNIT_NUMBER_EXTRA = "UNIT_NUMBER_EXTRA"
        const val SHOW_SECTION_COMPLETED_EXTRA = "SHOW_SECTION_COMPLETED_EXTRA"
        const val SECTION_NUMBER_EXTRA = "SECTION_NUMBER_EXTRA"
        const val SECTION_NAME_EXTRA = "SECTION_NAME_EXTRA"
        const val SECTION_IMAGE_EXTRA = "SECTION_IMAGE_EXTRA"
        const val SECTION_LESSONS_EXTRA = "SECTION_LESSONS_EXTRA"
    }
}
