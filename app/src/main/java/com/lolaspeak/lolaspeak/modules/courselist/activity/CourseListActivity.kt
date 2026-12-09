package com.lolaspeak.lolaspeak.modules.courselist.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter
import com.lolaspeak.lolaspeak.databinding.ActivityCourseListBinding
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.courselist.CourseListConfigurator
import com.lolaspeak.lolaspeak.modules.courselist.adapters.CourseListItemAdapter
import com.lolaspeak.lolaspeak.modules.courselist.interactor.CourseListInteractorInput
import com.lolaspeak.lolaspeak.modules.courselist.router.CourseListRouterInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.r0adkll.slidr.Slidr

class CourseListActivity : LocalizedActivity(), CourseListActivityInput {

    private lateinit var interactor: CourseListInteractorInput
    private lateinit var router: CourseListRouterInput
    private lateinit var binding: ActivityCourseListBinding
    private lateinit var courseListHeaderAdapter: SpeakListHeaderAdapter
    private lateinit var courseListItemAdapter: CourseListItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCourseListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        CourseListConfigurator.configure(this)
        configureView()
    }

    fun configure(interactor: CourseListInteractorInput, router: CourseListRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.courseListRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        binding.courseListRecyclerView.layoutManager = LinearLayoutManager(this)
        courseListHeaderAdapter = SpeakListHeaderAdapter({ interactor.close() })
        courseListHeaderAdapter.setData(SpeakPracticeType.EXPERIENCES, false)
        courseListItemAdapter = CourseListItemAdapter { course ->
            binding.courseListRecyclerView.performHapticFeedback()
            interactor.requestCourse(course)
        }
        binding.courseListRecyclerView.adapter =
            ConcatAdapter(courseListHeaderAdapter, courseListItemAdapter)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun close() {
        router.close()
    }

    override fun displayCourse(courseId: Int) {
        router.openCourse(courseId)
    }

    override fun displayCourseList(courses: List<Course>) {
        courseListItemAdapter.submitList(courses)
        binding.loader.visibility = View.GONE
    }

    override fun displayAchievement(achievement: AchievementItem) {
        router.openAchievement(achievement)
    }

    override fun displayStreakDayCompleted(streakProgress: StreakProgress) {
        router.openStreakDayCompleted(streakProgress)
    }
}
