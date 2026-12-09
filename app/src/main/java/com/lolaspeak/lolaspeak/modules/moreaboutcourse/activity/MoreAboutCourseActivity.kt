package com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity

import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityMoreAboutCourseBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.MoreAboutCourseConfigurator
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters.BenefitsViewAdapter
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.adapters.StatsViewAdapter
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.interactor.MoreAboutCourseInteractorInput
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.model.StatsItem
import com.lolaspeak.lolaspeak.modules.moreaboutcourse.router.MoreAboutCourseRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.episodes.Benefit

class MoreAboutCourseActivity : LocalizedActivity(), MoreAboutCourseActivityInput {

    private lateinit var interactor: MoreAboutCourseInteractorInput
    private lateinit var router: MoreAboutCourseRouterInput
    private lateinit var binding: ActivityMoreAboutCourseBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoreAboutCourseBinding.inflate(layoutInflater)
        setContentView(binding.root)
        MoreAboutCourseConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: MoreAboutCourseInteractorInput, router: MoreAboutCourseRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        binding.closeButton.setOnClickListener {
            interactor.close()
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener { view ->
            view.performHapticFeedback()
            interactor.close()
        }
    }

    override fun close() {
        router.close()
    }

    override fun setTitleImage(courseTitleImageUrl: String) {
        DownloadImageTask(binding.courseTitleImage).execute(courseTitleImageUrl)
    }

    override fun setCourseDescription(description: String) {
        binding.courseDescription.text = description
    }

    override fun setBenefitsData(benefits: List<Benefit>) {
        val layoutManager = LinearLayoutManager(this)
        layoutManager.orientation = LinearLayoutManager.HORIZONTAL
        binding.benefitsRecyclerView.layoutManager = layoutManager
        binding.benefitsRecyclerView.adapter = BenefitsViewAdapter(benefits)
    }

    override fun setEnglishLevel(englishLevel: EnglishLevel) {
        binding.englishLevelLabel.setText(englishLevel.titleResource)
        binding.englishLevelImage.setImageResource(englishLevel.imageResource)
    }

    override fun showCourseStats(statsItems: List<StatsItem>) {
        binding.statsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.statsRecyclerView.adapter = StatsViewAdapter(statsItems)
    }

    companion object {
        const val COURSE_DATA_EXTRA = "COURSE_DATA_EXTRA"
    }
}
