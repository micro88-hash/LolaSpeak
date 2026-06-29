package com.lolaspeak.lolaspeak.modules.achievementlist.activity

import android.content.Context
import android.content.res.Resources
import android.os.Bundle
import android.view.View
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityAchievementListBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievementlist.AchievementListConfigurator
import com.lolaspeak.lolaspeak.modules.achievementlist.adapters.AchievementListAdapter
import com.lolaspeak.lolaspeak.modules.achievementlist.interactor.AchievementListInteractorInput
import com.lolaspeak.lolaspeak.modules.achievementlist.router.AchievementListRouterInput
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class AchievementListActivity : LocalizedActivity implements AchievementListActivityInput {
    private var xi: ,
    private var achievementsHeaderAdapter: GenericListHeaderAdapter
    private var binding: ActivityAchievementListBinding
    private var interactor: AchievementListInteractorInput
    private var router: AchievementListRouterInput
    private var mv: 3,
    private var iArr: Array<Int>
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityAchievementListBinding = ActivityAchievementListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val achievementListInteractorInput: AchievementListInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        AchievementListConfigurator.INSTANCE.configure(this)
        configureView()
        val achievementListInteractorInput2: AchievementListInteractorInput = interactor
        if (achievementListInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        achievementListInteractorInput = achievementListInteractorInput2
        achievementListInteractorInput.initialize()
    }
    fun configure(interactor: AchievementListInteractorInput, router: AchievementListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityAchievementListBinding: ActivityAchievementListBinding = binding
        val activityAchievementListBinding2: ActivityAchievementListBinding = null
        if (activityAchievementListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityAchievementListBinding.awardsRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = AchievementListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val gridLayoutManager: GridLayoutManager = GridLayoutManager((Context) this, 3, 1, false)
        gridLayoutManager.setSpanSizeLookup(GridLayoutManager.SpanSizeLookup() {             override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        int getSpanSize(int position) {
        val position: return == 0 ? 3 : 1
        })
        val activityAchievementListBinding3: ActivityAchievementListBinding = binding
        if (activityAchievementListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityAchievementListBinding2 = activityAchievementListBinding3
        activityAchievementListBinding2.awardsRecyclerView.setLayoutManager(gridLayoutManager)
        achievementsHeaderAdapter = GenericListHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$1
        configureView$lambda$1 = AchievementListActivity.configureView$lambda$1(AchievementListActivity.this)
        return configureView$lambda$1
        })
    }
    private var insets2: Insets
    private var insets: return
    private var achievementListInteractorInput: AchievementListInteractorInput
    fun close(): Unit {
        val achievementListRouterInput: AchievementListRouterInput = router
        if (achievementListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        achievementListRouterInput = null
        achievementListRouterInput.close()
    }
    fun displayAchievements(items: List<AchievementItem>): Unit {
        AchievementKind achievementKind
        int i
        val achievementItem: AchievementItem = (AchievementItem) firstOrNull((List) items)
        if (achievementItem == null || (achievementKind = achievementItem.getKind()) == null) {
        achievementKind = AchievementKind.LOSCAR_AWARDS
        val genericListHeaderAdapter: GenericListHeaderAdapter = achievementsHeaderAdapter
        val genericListHeaderAdapter2: GenericListHeaderAdapter = null
        if (genericListHeaderAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("achievementsHeaderAdapter")
        genericListHeaderAdapter = null
        val resources: Resources = getResources()
        switch (WhenMappings.$EnumSwitchMapping$0[achievementKind.ordinal()]) {
        case 1:
        i = R.string.screen_profile_progress_hall_of_fame_loscar_awards
        break
        case 2:
        i = R.string.achievements_lord_of_time_title
        break
        case 3:
        i = R.string.achievements_pronunciation_guru_title
        break
        case 4:
        i = R.string.achievements_speaking_master_title
        break
        case 5:
        i = R.string.achievements_streak_power_title
        break
        case 6:
        i = R.string.achievements_word_wizard_title
        break
        default:
        throw NoWhenBranchMatchedException()
        val string: String = resources.getString(i)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        genericListHeaderAdapter.setTitleText(string)
        val achievementListAdapter: AchievementListAdapter = AchievementListAdapter(null, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayAchievements$lambda$0
        displayAchievements$lambda$0 = AchievementListActivity.displayAchievements$lambda$0(AchievementListActivity.this, (AchievementItem) obj)
        return displayAchievements$lambda$0
        }, true, 1, null)
        val activityAchievementListBinding: ActivityAchievementListBinding = binding
        if (activityAchievementListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementListBinding = null
        val recyclerView: RecyclerView = activityAchievementListBinding.awardsRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        val genericListHeaderAdapter3: GenericListHeaderAdapter = achievementsHeaderAdapter
        if (genericListHeaderAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("achievementsHeaderAdapter")
        } else {
        genericListHeaderAdapter2 = genericListHeaderAdapter3
        adapterArr[0] = genericListHeaderAdapter2
        adapterArr[1] = achievementListAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
        achievementListAdapter.submitList(items)
    }
    private var achievementListInteractorInput: AchievementListInteractorInput
    fun displayCourse(courseId: Int): Unit {
        val achievementListRouterInput: AchievementListRouterInput = router
        if (achievementListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        achievementListRouterInput = null
        achievementListRouterInput.openCourse(courseId)
    }
    fun displayAchievement(item: AchievementItem): Unit {
        val achievementListRouterInput: AchievementListRouterInput = router
        if (achievementListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        achievementListRouterInput = null
        achievementListRouterInput.openAchievement(item)
    }
}
