package com.lolaspeak.lolaspeak.modules.courselist.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.courselist.networking.CourseListNetworkingInput
import com.lolaspeak.lolaspeak.modules.courselist.presenter.CourseListPresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.speak.Course
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CourseListInteractor(
    private val presenter: CourseListPresenterInput,
    private val courseListNetworking: CourseListNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : CourseListInteractorInput, CoroutineScope by MainScope() {

    private var initializationJob: Job? = null

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val response = courseListNetworking.getCourses()
            if (response != null) {
                withContext(Dispatchers.Main) {
                    presenter.presentCourseList(response.courses)
                }
            } else {
                close()
            }
        }
    }

    override fun onResume() {
        mixpanelAnalytics.SPEAK_EXPERIENCES_VIEW()
        initialize()
        checkNewAchievements()
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressData = profileNetworking.getAchievementsProgress()
            if (achievementsProgressData != null) {
                val earnedAwards = achievementsProgressData.completed.map { AchievementItem(it) }
                withContext(Dispatchers.Main) {
                    achievementsProgressData.currentStreak?.let {
                        presenter.presentStreakDayCompleted(it)
                    }
                    for (achievementItem in earnedAwards) {
                        presenter.presentAchievement(achievementItem)
                        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                            Source.COURSE_LIST,
                            achievementItem.kind,
                            achievementItem.level
                        )
                    }
                }
            }
        }
    }

    override fun requestCourse(course: Course) {
        presenter.presentCourse(course.id)
    }

    override fun close() {
        presenter.close()
    }
}
