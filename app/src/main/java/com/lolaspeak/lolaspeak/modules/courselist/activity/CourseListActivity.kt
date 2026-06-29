package com.lolaspeak.lolaspeak.modules.courselist.activity

import android.content.res.Resources
import android.os.Bundle
import android.view.View
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter
import com.lolaspeak.lolaspeak.databinding.ActivityCourseListBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.courselist.CourseListConfigurator
import com.lolaspeak.lolaspeak.modules.courselist.adapters.CourseListItemAdapter
import com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractorInput
import com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouterInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class CourseListActivity : LocalizedActivity implements CourseListActivityInput {
    private var xi: ,
    private var courseListHeaderAdapter: SpeakListHeaderAdapter
    private var courseListItemAdapter: CourseListItemAdapter
    private var interactor: CourseListInteractorInput
    private var router: CourseListRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityCourseListBinding = ActivityCourseListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        CourseListConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: CourseListInteractorInput, router: CourseListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityCourseListBinding: ActivityCourseListBinding = binding
        val courseListItemAdapter: CourseListItemAdapter = null
        if (activityCourseListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCourseListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityCourseListBinding.courseListRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = CourseListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityCourseListBinding2: ActivityCourseListBinding = binding
        if (activityCourseListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCourseListBinding2 = null
        activityCourseListBinding2.courseListRecyclerView.setLayoutManager(LinearLayoutManager(this))
        val speakListHeaderAdapter: SpeakListHeaderAdapter = SpeakListHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$1
        configureView$lambda$1 = CourseListActivity.configureView$lambda$1(CourseListActivity.this)
        return configureView$lambda$1
        }, null, null, 6, null)
        courseListHeaderAdapter = speakListHeaderAdapter
        speakListHeaderAdapter.setData(SpeakPracticeType.EXPERIENCES, false)
        courseListItemAdapter = CourseListItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$2
        configureView$lambda$2 = CourseListActivity.configureView$lambda$2(CourseListActivity.this, (Course) obj)
        return configureView$lambda$2
        })
        val activityCourseListBinding3: ActivityCourseListBinding = binding
        if (activityCourseListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCourseListBinding3 = null
        val recyclerView: RecyclerView = activityCourseListBinding3.courseListRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        val speakListHeaderAdapter2: SpeakListHeaderAdapter = courseListHeaderAdapter
        if (speakListHeaderAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("courseListHeaderAdapter")
        speakListHeaderAdapter2 = null
        adapterArr[0] = speakListHeaderAdapter2
        val courseListItemAdapter2: CourseListItemAdapter = courseListItemAdapter
        if (courseListItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("courseListItemAdapter")
        } else {
        courseListItemAdapter = courseListItemAdapter2
        adapterArr[1] = courseListItemAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var courseListInteractorInput: CourseListInteractorInput
    private var activityCourseListBinding: ActivityCourseListBinding
    private var courseListInteractorInput: CourseListInteractorInput
    private var courseListRecyclerView: RecyclerView
    private var courseListInteractorInput2: CourseListInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val courseListInteractorInput: CourseListInteractorInput = interactor
        if (courseListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        courseListInteractorInput = null
        courseListInteractorInput.onResume()
    }
    fun close(): Unit {
        val courseListRouterInput: CourseListRouterInput = router
        if (courseListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        courseListRouterInput = null
        courseListRouterInput.close()
    }
    fun displayCourse(courseId: Int): Unit {
        val courseListRouterInput: CourseListRouterInput = router
        if (courseListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        courseListRouterInput = null
        courseListRouterInput.openCourse(courseId)
    }
    fun displayCourseList(courses: List<Course>): Unit {
        val courseListItemAdapter: CourseListItemAdapter = courseListItemAdapter
        val activityCourseListBinding: ActivityCourseListBinding = null
        if (courseListItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("courseListItemAdapter")
        courseListItemAdapter = null
        courseListItemAdapter.submitList(courses)
        val activityCourseListBinding2: ActivityCourseListBinding = binding
        if (activityCourseListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCourseListBinding = activityCourseListBinding2
        activityCourseListBinding.loader.setVisibility(8)
    }
    fun displayAchievement(achievement: AchievementItem): Unit {
        val courseListRouterInput: CourseListRouterInput = router
        if (courseListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        courseListRouterInput = null
        courseListRouterInput.openAchievement(achievement)
    }
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val courseListRouterInput: CourseListRouterInput = router
        if (courseListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        courseListRouterInput = null
        courseListRouterInput.openStreakDayCompleted(streakProgress)
    }
}
