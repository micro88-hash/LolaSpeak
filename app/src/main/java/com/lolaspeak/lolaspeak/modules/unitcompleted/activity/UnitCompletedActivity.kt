package com.lolaspeak.lolaspeak.modules.unitcompleted.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import androidx.viewpager.widget.PagerAdapter
import androidx.viewpager.widget.ViewPager
import com.google.android.material.tabs.TabLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RtlViewPager
import com.lolaspeak.lolaspeak.components.ViewPagerAdapter
import com.lolaspeak.lolaspeak.databinding.ActivityUnitCompletedBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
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
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
class UnitCompletedActivity : LocalizedActivity implements UnitCompletedActivityInput {
    private var xi: ,
    private val SECTION_LESSONS_EXTRA: String
    private val SECTION_NAME_EXTRA: String
    private val SECTION_NUMBER_EXTRA: String
    private val SHOW_SECTION_COMPLETED_EXTRA: String
    private val UNIT_NUMBER_EXTRA: String
    private var binding: ActivityUnitCompletedBinding
    private var interactor: UnitCompletedInteractorInput
    private var router: UnitCompletedRouterInput
    private var mv: 3,
    private var iArr: Array<Int>
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityUnitCompletedBinding = ActivityUnitCompletedBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val unitCompletedInteractorInput: UnitCompletedInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        UnitCompletedConfigurator.INSTANCE.configure(this)
        configureView()
        val unitCompletedInteractorInput2: UnitCompletedInteractorInput = interactor
        if (unitCompletedInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        unitCompletedInteractorInput = unitCompletedInteractorInput2
        unitCompletedInteractorInput.initialize()
    }
    fun configure(interactor: UnitCompletedInteractorInput, router: UnitCompletedRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityUnitCompletedBinding: ActivityUnitCompletedBinding = binding
        if (activityUnitCompletedBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityUnitCompletedBinding = null
        activityUnitCompletedBinding.viewPager.addOnPageChangeListener(ViewPager.SimpleOnPageChangeListener() {             override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        void onPageSelected(int position) {
        int i
        UnitCompletedInteractorInput unitCompletedInteractorInput
        super.onPageSelected(position)
        val adapter: PagerAdapter = ActivityUnitCompletedBinding.viewPager.getAdapter()
        val i2: Int = adapter != null ? adapter.get$childrenCount() : 0
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        val tabAt: Tab = ActivityUnitCompletedBinding.tabLayout.getTabAt(ResourcesExtKt.isRtl(resources) ? (i2 - 1) - position : position)
        if (tabAt != null) {
        tabAt.select()
        val button: Button = ActivityUnitCompletedBinding.continueButton
        if (position < i2 - 1) {
        i = R.string.screen_practice_guide_control_next
        } else {
        i = R.string.screen_practice_modal_exit_button_close
        button.setText(i)
        unitCompletedInteractorInput = interactor
        if (unitCompletedInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        unitCompletedInteractorInput = null
        unitCompletedInteractorInput.onPageSelected(position)
        })
        activityUnitCompletedBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        activityUnitCompletedBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        UnitCompletedActivity.configureView$lambda$0$0(ActivityUnitCompletedBinding.this, this, view)
        })
        activityUnitCompletedBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        UnitCompletedActivity.configureView$lambda$0$1(UnitCompletedActivity.this, view)
        })
    }
    private var adapter: PagerAdapter
    private var i: Int
    private var resources: Resources
    private var rtlViewPager: RtlViewPager
    private var unitCompletedInteractorInput: UnitCompletedInteractorInput
    private var unitCompletedInteractorInput: UnitCompletedInteractorInput
    fun close(): Unit {
        val unitCompletedRouterInput: UnitCompletedRouterInput = router
        if (unitCompletedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        unitCompletedRouterInput = null
        unitCompletedRouterInput.close()
    }
    fun shareAchievement(shareImageUrl: String): Unit {
        val unitCompletedRouterInput: UnitCompletedRouterInput = router
        if (unitCompletedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        unitCompletedRouterInput = null
        unitCompletedRouterInput.openShareAchievement(shareImageUrl)
    }
    fun displayViewPager(pages: List<UnitCompletedPage>): Unit {
        val arrayList: ArrayList = ArrayList()
        for (final UnitCompletedPage unitCompletedPage : pages) {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[unitCompletedPage.getType().ordinal()]
        if (i != 1) {
        if (i != 2) {
        if (i != 3) {
        if (i == 4) {
        if (!unitCompletedPage.getAwardsInProgress().isEmpty()) {
        val unitCompletedActivity: UnitCompletedActivity = this
        val awardProgressComponent: AwardProgressComponent = AwardProgressComponent(unitCompletedActivity, null, 0, 6, null)
        val awardProgressComponent2: AwardProgressComponent = awardProgressComponent
        awardProgressComponent2.setPadding(awardProgressComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity).top, awardProgressComponent2.getPaddingRight(), awardProgressComponent2.getPaddingBottom())
        awardProgressComponent.setData(unitCompletedPage.getAwardsInProgress())
        arrayList.add(awardProgressComponent)
        } else {
        if (i != 5) {
        throw NoWhenBranchMatchedException()
        if (unitCompletedPage.getLeaderboardData() != null) {
        val unitCompletedActivity2: UnitCompletedActivity = this
        val leaderboardComponent: LeaderboardComponent = LeaderboardComponent(unitCompletedActivity2, null, 0, 6, null)
        leaderboardComponent.setTopPadding(ContextExtKt.getSystemInsets(unitCompletedActivity2).top)
        leaderboardComponent.initCollapsableHeader()
        leaderboardComponent.setData(unitCompletedPage.getLeaderboardData().getLeaderboardEndTimestamp(), unitCompletedPage.getLeaderboardData().getLeaderboardLeagues(), unitCompletedPage.getLeaderboardData().getLeaderboardUsers())
        arrayList.add(leaderboardComponent)
        } else if (unitCompletedPage.getEarnedAward() != null) {
        val unitCompletedActivity3: UnitCompletedActivity = this
        val achievementComponent: AchievementComponent = AchievementComponent(unitCompletedActivity3, null, 0, 6, null)
        val achievementComponent2: AchievementComponent = achievementComponent
        achievementComponent2.setPadding(achievementComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity3).top, achievementComponent2.getPaddingRight(), achievementComponent2.getPaddingBottom())
        achievementComponent.showShareButton(true)
        achievementComponent.setOnShareClickListener(Function0() {                             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayViewPager$lambda$0$2$0
        displayViewPager$lambda$0$2$0 = UnitCompletedActivity.displayViewPager$lambda$0$2$0(UnitCompletedActivity.this, unitCompletedPage)
        return displayViewPager$lambda$0$2$0
        })
        achievementComponent.showTitle(false)
        achievementComponent.setLogo(unitCompletedPage.getEarnedAward().getBigImage())
        achievementComponent.setKind(unitCompletedPage.getEarnedAward().getKind())
        achievementComponent.setLevel(unitCompletedPage.getEarnedAward().getLevel())
        achievementComponent.setResult(unitCompletedPage.getEarnedAward().getKind(), unitCompletedPage.getEarnedAward().getTotalAmount())
        arrayList.add(achievementComponent)
        } else if (unitCompletedPage.getSectionData() != null) {
        val unitCompletedActivity4: UnitCompletedActivity = this
        val sectionCompletedComponent: SectionCompletedComponent = SectionCompletedComponent(unitCompletedActivity4, null, 0, 6, null)
        val sectionCompletedComponent2: SectionCompletedComponent = sectionCompletedComponent
        sectionCompletedComponent2.setPadding(sectionCompletedComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity4).top, sectionCompletedComponent2.getPaddingRight(), sectionCompletedComponent2.getPaddingBottom())
        sectionCompletedComponent.setData(unitCompletedPage.getSectionData())
        arrayList.add(sectionCompletedComponent)
        } else if (unitCompletedPage.getUnitData() != null) {
        val unitCompletedActivity5: UnitCompletedActivity = this
        val unitCompletedComponent: UnitCompletedComponent = UnitCompletedComponent(unitCompletedActivity5, null, 0, 6, null)
        val unitCompletedComponent2: UnitCompletedComponent = unitCompletedComponent
        unitCompletedComponent2.setPadding(unitCompletedComponent2.getPaddingLeft(), ContextExtKt.getSystemInsets(unitCompletedActivity5).top, unitCompletedComponent2.getPaddingRight(), unitCompletedComponent2.getPaddingBottom())
        unitCompletedComponent.setCountText(unitCompletedPage.getUnitData().getUnitNumber())
        unitCompletedComponent.setOnShareClickListener(Function0() {                     override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayViewPager$lambda$0$0$0
        displayViewPager$lambda$0$0$0 = UnitCompletedActivity.displayViewPager$lambda$0$0$0(UnitCompletedActivity.this, unitCompletedPage)
        return displayViewPager$lambda$0$0$0
        })
        arrayList.add(unitCompletedComponent)
        val activityUnitCompletedBinding: ActivityUnitCompletedBinding = binding
        if (activityUnitCompletedBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityUnitCompletedBinding = null
        val size: Int = arrayList.size()
        for (int i2 = 0 i2 < size i2++) {
        val unitCompletedActivity6: UnitCompletedActivity = this
        val dip2px: Int = UIHelper.dip2px(unitCompletedActivity6, 8.0f)
        val imageView: ImageView = ImageView(unitCompletedActivity6)
        imageView.setLayoutParams(ViewGroup.LayoutParams(dip2px, dip2px))
        imageView.setImageResource(R.drawable.tab_selector)
        val newTab: Tab = activityUnitCompletedBinding.tabLayout.newTab()
        Intrinsics.checkNotNullExpressionValue(newTab, "newTab(...)")
        newTab.setCustomView(imageView)
        activityUnitCompletedBinding.tabLayout.addTab(newTab)
        val touchables: ArrayList = activityUnitCompletedBinding.tabLayout.getTouchables()
        Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)")
        val it: Iterator = touchables.iterator()
        while (it.hasNext()) {
        ((View) it.next()).setClickable(false)
        activityUnitCompletedBinding.viewPager.setOffscreenPageLimit(arrayList.size() - 1)
        val rtlViewPager: RtlViewPager = activityUnitCompletedBinding.viewPager
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        rtlViewPager.setAdapter(ViewPagerAdapter(arrayList, ResourcesExtKt.isRtl(resources)))
        activityUnitCompletedBinding.viewPager.post(Runnable() {             override // java.lang.Runnable
        void run() {
        UnitCompletedActivity.displayViewPager$lambda$1$2(ActivityUnitCompletedBinding.this)
        })
    }
    private var unitCompletedInteractorInput: UnitCompletedInteractorInput
    private var unitCompletedInteractorInput: UnitCompletedInteractorInput
}
