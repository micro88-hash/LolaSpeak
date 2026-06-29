package com.lolaspeak.lolaspeak.modules.halloffame.activity

import android.os.Bundle
import android.os.Parcelable
import android.util.DisplayMetrics
import android.view.View
import android.widget.FrameLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityHallOfFameBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter
import com.lolaspeak.lolaspeak.modules.halloffame.HallOfFameConfigurator
import com.lolaspeak.lolaspeak.modules.halloffame.components.HallOfFameAchievementsContainer
import com.lolaspeak.lolaspeak.modules.halloffame.interactor.HallOfFameInteractorInput
import com.lolaspeak.lolaspeak.modules.halloffame.router.HallOfFameRouterInput
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class HallOfFameActivity : LocalizedActivity implements HallOfFameActivityInput {
    private var k: ,
    private var interactor: HallOfFameInteractorInput
    private var lordOfTimeAdapter: AchievementListAdapter
    private var loscarAwardsAdapter: AchievementListAdapter
    private var pronunciationGuruAdapter: AchievementListAdapter
    private var router: HallOfFameRouterInput
    private var speakingMasterAdapter: AchievementListAdapter
    private var streakPowerAdapter: AchievementListAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityHallOfFameBinding = ActivityHallOfFameBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        HallOfFameConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configureView(): Unit {
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        activityHallOfFameBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        HallOfFameActivity.configureView$lambda$0(HallOfFameActivity.this, view)
        })
        configureLoscarAwards()
        configureLordOfTime()
        configurePronunciationGuru()
        configureSpeakingMaster()
        configureStreakPower()
    }
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    fun configure(interactor: HallOfFameInteractorInput, router: HallOfFameRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureLoscarAwards(): Unit {
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        val achievementListAdapter: AchievementListAdapter = null
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        activityHallOfFameBinding.loscarAwardsContainer.setOnHeaderClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureLoscarAwards$lambda$0
        configureLoscarAwards$lambda$0 = HallOfFameActivity.configureLoscarAwards$lambda$0(HallOfFameActivity.this)
        return configureLoscarAwards$lambda$0
        })
        val activityHallOfFameBinding2: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding2 = null
        activityHallOfFameBinding2.loscarAwardsRecyclerView.addItemDecoration(getItemDecoration(44))
        val activityHallOfFameBinding3: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding3 = null
        activityHallOfFameBinding3.loscarAwardsRecyclerView.setLayoutManager(getLinearLayoutManager())
        loscarAwardsAdapter = AchievementListAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureLoscarAwards$lambda$1
        configureLoscarAwards$lambda$1 = HallOfFameActivity.configureLoscarAwards$lambda$1(HallOfFameActivity.this, (AchievementKind) obj)
        return configureLoscarAwards$lambda$1
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureLoscarAwards$lambda$2
        configureLoscarAwards$lambda$2 = HallOfFameActivity.configureLoscarAwards$lambda$2(HallOfFameActivity.this, (AchievementItem) obj)
        return configureLoscarAwards$lambda$2
        }, false, 4, null)
        val activityHallOfFameBinding4: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding4 = null
        val recyclerView: RecyclerView = activityHallOfFameBinding4.loscarAwardsRecyclerView
        val achievementListAdapter2: AchievementListAdapter = loscarAwardsAdapter
        if (achievementListAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter")
        } else {
        achievementListAdapter = achievementListAdapter2
        recyclerView.setAdapter(achievementListAdapter)
    }
    private var activityHallOfFameBinding: ActivityHallOfFameBinding
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var loscarAwardsContainer: HallOfFameAchievementsContainer
    private var hallOfFameInteractorInput2: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    fun configureLordOfTime(): Unit {
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        val achievementListAdapter: AchievementListAdapter = null
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        activityHallOfFameBinding.lordOfTimeContainer.setOnHeaderClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureLordOfTime$lambda$0
        configureLordOfTime$lambda$0 = HallOfFameActivity.configureLordOfTime$lambda$0(HallOfFameActivity.this)
        return configureLordOfTime$lambda$0
        })
        val activityHallOfFameBinding2: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding2 = null
        activityHallOfFameBinding2.lordOfTimeRecyclerView.addItemDecoration(getItemDecoration(8))
        val activityHallOfFameBinding3: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding3 = null
        activityHallOfFameBinding3.lordOfTimeRecyclerView.setLayoutManager(getLinearLayoutManager())
        lordOfTimeAdapter = AchievementListAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureLordOfTime$lambda$1
        configureLordOfTime$lambda$1 = HallOfFameActivity.configureLordOfTime$lambda$1(HallOfFameActivity.this, (AchievementKind) obj)
        return configureLordOfTime$lambda$1
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureLordOfTime$lambda$2
        configureLordOfTime$lambda$2 = HallOfFameActivity.configureLordOfTime$lambda$2(HallOfFameActivity.this, (AchievementItem) obj)
        return configureLordOfTime$lambda$2
        }, false, 4, null)
        val activityHallOfFameBinding4: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding4 = null
        val recyclerView: RecyclerView = activityHallOfFameBinding4.lordOfTimeRecyclerView
        val achievementListAdapter2: AchievementListAdapter = lordOfTimeAdapter
        if (achievementListAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter")
        } else {
        achievementListAdapter = achievementListAdapter2
        recyclerView.setAdapter(achievementListAdapter)
    }
    private var activityHallOfFameBinding: ActivityHallOfFameBinding
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var lordOfTimeContainer: HallOfFameAchievementsContainer
    private var hallOfFameInteractorInput2: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    fun configurePronunciationGuru(): Unit {
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        val achievementListAdapter: AchievementListAdapter = null
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        activityHallOfFameBinding.pronunciationGuruContainer.setOnHeaderClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configurePronunciationGuru$lambda$0
        configurePronunciationGuru$lambda$0 = HallOfFameActivity.configurePronunciationGuru$lambda$0(HallOfFameActivity.this)
        return configurePronunciationGuru$lambda$0
        })
        val activityHallOfFameBinding2: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding2 = null
        activityHallOfFameBinding2.pronunciationGuruRecyclerView.addItemDecoration(getItemDecoration(8))
        val activityHallOfFameBinding3: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding3 = null
        activityHallOfFameBinding3.pronunciationGuruRecyclerView.setLayoutManager(getLinearLayoutManager())
        pronunciationGuruAdapter = AchievementListAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configurePronunciationGuru$lambda$1
        configurePronunciationGuru$lambda$1 = HallOfFameActivity.configurePronunciationGuru$lambda$1(HallOfFameActivity.this, (AchievementKind) obj)
        return configurePronunciationGuru$lambda$1
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configurePronunciationGuru$lambda$2
        configurePronunciationGuru$lambda$2 = HallOfFameActivity.configurePronunciationGuru$lambda$2(HallOfFameActivity.this, (AchievementItem) obj)
        return configurePronunciationGuru$lambda$2
        }, false, 4, null)
        val activityHallOfFameBinding4: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding4 = null
        val recyclerView: RecyclerView = activityHallOfFameBinding4.pronunciationGuruRecyclerView
        val achievementListAdapter2: AchievementListAdapter = pronunciationGuruAdapter
        if (achievementListAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter")
        } else {
        achievementListAdapter = achievementListAdapter2
        recyclerView.setAdapter(achievementListAdapter)
    }
    private var activityHallOfFameBinding: ActivityHallOfFameBinding
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var pronunciationGuruContainer: HallOfFameAchievementsContainer
    private var hallOfFameInteractorInput2: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    fun configureSpeakingMaster(): Unit {
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        val achievementListAdapter: AchievementListAdapter = null
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        activityHallOfFameBinding.speakingMasterContainer.setOnHeaderClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureSpeakingMaster$lambda$0
        configureSpeakingMaster$lambda$0 = HallOfFameActivity.configureSpeakingMaster$lambda$0(HallOfFameActivity.this)
        return configureSpeakingMaster$lambda$0
        })
        val activityHallOfFameBinding2: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding2 = null
        activityHallOfFameBinding2.speakingMasterRecyclerView.addItemDecoration(getItemDecoration(8))
        val activityHallOfFameBinding3: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding3 = null
        activityHallOfFameBinding3.speakingMasterRecyclerView.setLayoutManager(getLinearLayoutManager())
        speakingMasterAdapter = AchievementListAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureSpeakingMaster$lambda$1
        configureSpeakingMaster$lambda$1 = HallOfFameActivity.configureSpeakingMaster$lambda$1(HallOfFameActivity.this, (AchievementKind) obj)
        return configureSpeakingMaster$lambda$1
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureSpeakingMaster$lambda$2
        configureSpeakingMaster$lambda$2 = HallOfFameActivity.configureSpeakingMaster$lambda$2(HallOfFameActivity.this, (AchievementItem) obj)
        return configureSpeakingMaster$lambda$2
        }, false, 4, null)
        val activityHallOfFameBinding4: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding4 = null
        val recyclerView: RecyclerView = activityHallOfFameBinding4.speakingMasterRecyclerView
        val achievementListAdapter2: AchievementListAdapter = speakingMasterAdapter
        if (achievementListAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter")
        } else {
        achievementListAdapter = achievementListAdapter2
        recyclerView.setAdapter(achievementListAdapter)
    }
    private var activityHallOfFameBinding: ActivityHallOfFameBinding
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var speakingMasterContainer: HallOfFameAchievementsContainer
    private var hallOfFameInteractorInput2: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    fun configureStreakPower(): Unit {
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        val achievementListAdapter: AchievementListAdapter = null
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        activityHallOfFameBinding.streakPowerContainer.setOnHeaderClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureStreakPower$lambda$0
        configureStreakPower$lambda$0 = HallOfFameActivity.configureStreakPower$lambda$0(HallOfFameActivity.this)
        return configureStreakPower$lambda$0
        })
        val activityHallOfFameBinding2: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding2 = null
        activityHallOfFameBinding2.streakPowerRecyclerView.addItemDecoration(getItemDecoration(8))
        val activityHallOfFameBinding3: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding3 = null
        activityHallOfFameBinding3.streakPowerRecyclerView.setLayoutManager(getLinearLayoutManager())
        streakPowerAdapter = AchievementListAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureStreakPower$lambda$1
        configureStreakPower$lambda$1 = HallOfFameActivity.configureStreakPower$lambda$1(HallOfFameActivity.this, (AchievementKind) obj)
        return configureStreakPower$lambda$1
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureStreakPower$lambda$2
        configureStreakPower$lambda$2 = HallOfFameActivity.configureStreakPower$lambda$2(HallOfFameActivity.this, (AchievementItem) obj)
        return configureStreakPower$lambda$2
        }, false, 4, null)
        val activityHallOfFameBinding4: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding4 = null
        val recyclerView: RecyclerView = activityHallOfFameBinding4.streakPowerRecyclerView
        val achievementListAdapter2: AchievementListAdapter = streakPowerAdapter
        if (achievementListAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter")
        } else {
        achievementListAdapter = achievementListAdapter2
        recyclerView.setAdapter(achievementListAdapter)
    }
    private var activityHallOfFameBinding: ActivityHallOfFameBinding
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var streakPowerContainer: HallOfFameAchievementsContainer
    private var hallOfFameInteractorInput2: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    private var hallOfFameInteractorInput: HallOfFameInteractorInput
    fun getLinearLayoutManager(): LinearLayoutManager {
        return LinearLayoutManager(this, 0, false)
    }
    fun getItemDecoration(horizontalSpacing: Int): RecyclerViewSpacerItemDecoration {
        return RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(this, horizontalSpacing), false, 5, null)
    }
    fun smoothScrollToPosition(recyclerView: RecyclerView, position: Int): Unit {
        val linearSmoothScroller: LinearSmoothScroller = LinearSmoothScroller(this) {             override // androidx.recyclerview.widget.LinearSmoothScroller
        protected int getHorizontalSnapPreference() {
        return -1
        super(this)
        override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi
        }
        recyclerView.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        HallOfFameActivity.smoothScrollToPosition$lambda$0(RecyclerView.SmoothScroller.this, position, recyclerView)
        }, 300L)
    }
    private var layoutManager: LayoutManager
    private var linearLayoutManager: LinearLayoutManager
    fun displayLoscarAwards(loscarAwardsItems: List<AchievementItem>): Unit {
        val achievementListAdapter: AchievementListAdapter = loscarAwardsAdapter
        val achievementListAdapter2: AchievementListAdapter = null
        if (achievementListAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter")
        achievementListAdapter = null
        achievementListAdapter.submitList(loscarAwardsItems)
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        val loscarAwardsRecyclerView: RecyclerView = activityHallOfFameBinding.loscarAwardsRecyclerView
        Intrinsics.checkNotNullExpressionValue(loscarAwardsRecyclerView, "loscarAwardsRecyclerView")
        val achievementListAdapter3: AchievementListAdapter = loscarAwardsAdapter
        if (achievementListAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter")
        } else {
        achievementListAdapter2 = achievementListAdapter3
        smoothScrollToPosition(loscarAwardsRecyclerView, achievementListAdapter2.getInProgressItemPosition())
    }
    fun displayCourse(courseId: Int): Unit {
        val hallOfFameRouterInput: HallOfFameRouterInput = router
        if (hallOfFameRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        hallOfFameRouterInput = null
        hallOfFameRouterInput.openCourse(courseId)
    }
    fun displayLordOfTime(lordOfTimeItems: List<AchievementItem>): Unit {
        val achievementListAdapter: AchievementListAdapter = lordOfTimeAdapter
        val achievementListAdapter2: AchievementListAdapter = null
        if (achievementListAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter")
        achievementListAdapter = null
        achievementListAdapter.submitList(lordOfTimeItems)
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        val lordOfTimeRecyclerView: RecyclerView = activityHallOfFameBinding.lordOfTimeRecyclerView
        Intrinsics.checkNotNullExpressionValue(lordOfTimeRecyclerView, "lordOfTimeRecyclerView")
        val achievementListAdapter3: AchievementListAdapter = lordOfTimeAdapter
        if (achievementListAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter")
        } else {
        achievementListAdapter2 = achievementListAdapter3
        smoothScrollToPosition(lordOfTimeRecyclerView, achievementListAdapter2.getInProgressItemPosition())
    }
    fun displayPronunciationGuru(pronunciationGuruItems: List<AchievementItem>): Unit {
        val achievementListAdapter: AchievementListAdapter = pronunciationGuruAdapter
        val achievementListAdapter2: AchievementListAdapter = null
        if (achievementListAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter")
        achievementListAdapter = null
        achievementListAdapter.submitList(pronunciationGuruItems)
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        val pronunciationGuruRecyclerView: RecyclerView = activityHallOfFameBinding.pronunciationGuruRecyclerView
        Intrinsics.checkNotNullExpressionValue(pronunciationGuruRecyclerView, "pronunciationGuruRecyclerView")
        val achievementListAdapter3: AchievementListAdapter = pronunciationGuruAdapter
        if (achievementListAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter")
        } else {
        achievementListAdapter2 = achievementListAdapter3
        smoothScrollToPosition(pronunciationGuruRecyclerView, achievementListAdapter2.getInProgressItemPosition())
    }
    fun displaySpeakingMaster(speakingMasterItems: List<AchievementItem>): Unit {
        val achievementListAdapter: AchievementListAdapter = speakingMasterAdapter
        val achievementListAdapter2: AchievementListAdapter = null
        if (achievementListAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter")
        achievementListAdapter = null
        achievementListAdapter.submitList(speakingMasterItems)
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        val speakingMasterRecyclerView: RecyclerView = activityHallOfFameBinding.speakingMasterRecyclerView
        Intrinsics.checkNotNullExpressionValue(speakingMasterRecyclerView, "speakingMasterRecyclerView")
        val achievementListAdapter3: AchievementListAdapter = speakingMasterAdapter
        if (achievementListAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter")
        } else {
        achievementListAdapter2 = achievementListAdapter3
        smoothScrollToPosition(speakingMasterRecyclerView, achievementListAdapter2.getInProgressItemPosition())
    }
    fun displayStreakPower(streakPowerItems: List<AchievementItem>): Unit {
        val achievementListAdapter: AchievementListAdapter = streakPowerAdapter
        val achievementListAdapter2: AchievementListAdapter = null
        if (achievementListAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter")
        achievementListAdapter = null
        achievementListAdapter.submitList(streakPowerItems)
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        val streakPowerRecyclerView: RecyclerView = activityHallOfFameBinding.streakPowerRecyclerView
        Intrinsics.checkNotNullExpressionValue(streakPowerRecyclerView, "streakPowerRecyclerView")
        val achievementListAdapter3: AchievementListAdapter = streakPowerAdapter
        if (achievementListAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter")
        } else {
        achievementListAdapter2 = achievementListAdapter3
        smoothScrollToPosition(streakPowerRecyclerView, achievementListAdapter2.getInProgressItemPosition())
    }
    fun displayAchievementsList(achievements: List<Parcelable>): Unit {
        val hallOfFameRouterInput: HallOfFameRouterInput = router
        if (hallOfFameRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        hallOfFameRouterInput = null
        hallOfFameRouterInput.openAchievementsList(achievements)
    }
    fun displayAchievement(item: AchievementItem, isNew: Boolean): Unit {
        val hallOfFameRouterInput: HallOfFameRouterInput = router
        if (hallOfFameRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        hallOfFameRouterInput = null
        hallOfFameRouterInput.openAchievement(item, isNew)
    }
    fun onResume(): Unit {
        super.onResume()
        val hallOfFameInteractorInput: HallOfFameInteractorInput = interactor
        val achievementListAdapter: AchievementListAdapter = null
        if (hallOfFameInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        hallOfFameInteractorInput = null
        hallOfFameInteractorInput.onResume()
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        val loscarAwardsRecyclerView: RecyclerView = activityHallOfFameBinding.loscarAwardsRecyclerView
        Intrinsics.checkNotNullExpressionValue(loscarAwardsRecyclerView, "loscarAwardsRecyclerView")
        val achievementListAdapter2: AchievementListAdapter = loscarAwardsAdapter
        if (achievementListAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("loscarAwardsAdapter")
        achievementListAdapter2 = null
        smoothScrollToPosition(loscarAwardsRecyclerView, achievementListAdapter2.getInProgressItemPosition())
        val activityHallOfFameBinding2: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding2 = null
        val lordOfTimeRecyclerView: RecyclerView = activityHallOfFameBinding2.lordOfTimeRecyclerView
        Intrinsics.checkNotNullExpressionValue(lordOfTimeRecyclerView, "lordOfTimeRecyclerView")
        val achievementListAdapter3: AchievementListAdapter = lordOfTimeAdapter
        if (achievementListAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("lordOfTimeAdapter")
        achievementListAdapter3 = null
        smoothScrollToPosition(lordOfTimeRecyclerView, achievementListAdapter3.getInProgressItemPosition())
        val activityHallOfFameBinding3: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding3 = null
        val pronunciationGuruRecyclerView: RecyclerView = activityHallOfFameBinding3.pronunciationGuruRecyclerView
        Intrinsics.checkNotNullExpressionValue(pronunciationGuruRecyclerView, "pronunciationGuruRecyclerView")
        val achievementListAdapter4: AchievementListAdapter = pronunciationGuruAdapter
        if (achievementListAdapter4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("pronunciationGuruAdapter")
        achievementListAdapter4 = null
        smoothScrollToPosition(pronunciationGuruRecyclerView, achievementListAdapter4.getInProgressItemPosition())
        val activityHallOfFameBinding4: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding4 = null
        val speakingMasterRecyclerView: RecyclerView = activityHallOfFameBinding4.speakingMasterRecyclerView
        Intrinsics.checkNotNullExpressionValue(speakingMasterRecyclerView, "speakingMasterRecyclerView")
        val achievementListAdapter5: AchievementListAdapter = speakingMasterAdapter
        if (achievementListAdapter5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("speakingMasterAdapter")
        achievementListAdapter5 = null
        smoothScrollToPosition(speakingMasterRecyclerView, achievementListAdapter5.getInProgressItemPosition())
        val activityHallOfFameBinding5: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding5 = null
        val streakPowerRecyclerView: RecyclerView = activityHallOfFameBinding5.streakPowerRecyclerView
        Intrinsics.checkNotNullExpressionValue(streakPowerRecyclerView, "streakPowerRecyclerView")
        val achievementListAdapter6: AchievementListAdapter = streakPowerAdapter
        if (achievementListAdapter6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("streakPowerAdapter")
        } else {
        achievementListAdapter = achievementListAdapter6
        smoothScrollToPosition(streakPowerRecyclerView, achievementListAdapter.getInProgressItemPosition())
    }
    fun close(): Unit {
        val hallOfFameRouterInput: HallOfFameRouterInput = router
        if (hallOfFameRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        hallOfFameRouterInput = null
        hallOfFameRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityHallOfFameBinding: ActivityHallOfFameBinding = binding
        if (activityHallOfFameBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityHallOfFameBinding = null
        val loader: FrameLayout = activityHallOfFameBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
}
