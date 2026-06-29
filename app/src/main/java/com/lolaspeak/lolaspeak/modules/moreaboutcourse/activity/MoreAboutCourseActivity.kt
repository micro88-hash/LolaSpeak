package com.lolaspeak.lolaspeak.modules.moreaboutcourse.activity

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityMoreAboutCourseBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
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
import java.util.List
class MoreAboutCourseActivity : LocalizedActivity implements MoreAboutCourseActivityInput {
    private var xi: ,
    private var binding: ActivityMoreAboutCourseBinding
    private var interactor: MoreAboutCourseInteractorInput
    private var router: MoreAboutCourseRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityMoreAboutCourseBinding = ActivityMoreAboutCourseBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val moreAboutCourseInteractorInput: MoreAboutCourseInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        MoreAboutCourseConfigurator.INSTANCE.configure(this)
        configureView()
        val moreAboutCourseInteractorInput2: MoreAboutCourseInteractorInput = interactor
        if (moreAboutCourseInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        moreAboutCourseInteractorInput = moreAboutCourseInteractorInput2
        moreAboutCourseInteractorInput.initialize()
    }
    fun configure(interactor: MoreAboutCourseInteractorInput, router: MoreAboutCourseRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityMoreAboutCourseBinding: ActivityMoreAboutCourseBinding = binding
        val activityMoreAboutCourseBinding2: ActivityMoreAboutCourseBinding = null
        if (activityMoreAboutCourseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMoreAboutCourseBinding = null
        activityMoreAboutCourseBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        MoreAboutCourseActivity.configureView$lambda$0(MoreAboutCourseActivity.this, view)
        })
        val activityMoreAboutCourseBinding3: ActivityMoreAboutCourseBinding = binding
        if (activityMoreAboutCourseBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMoreAboutCourseBinding3 = null
        activityMoreAboutCourseBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        val activityMoreAboutCourseBinding4: ActivityMoreAboutCourseBinding = binding
        if (activityMoreAboutCourseBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding4
        activityMoreAboutCourseBinding2.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        MoreAboutCourseActivity.configureView$lambda$1(MoreAboutCourseActivity.this, view)
        })
    }
    private var moreAboutCourseInteractorInput: MoreAboutCourseInteractorInput
    private var moreAboutCourseInteractorInput: MoreAboutCourseInteractorInput
    fun close(): Unit {
        val moreAboutCourseRouterInput: MoreAboutCourseRouterInput = router
        if (moreAboutCourseRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        moreAboutCourseRouterInput = null
        moreAboutCourseRouterInput.close()
    }
    fun setTitleImage(courseTitleImageUrl: String): Unit {
        val activityMoreAboutCourseBinding: ActivityMoreAboutCourseBinding = binding
        if (activityMoreAboutCourseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMoreAboutCourseBinding = null
        val courseTitleImage: ImageView = activityMoreAboutCourseBinding.courseTitleImage
        Intrinsics.checkNotNullExpressionValue(courseTitleImage, "courseTitleImage")
        DownloadImageTask.execute$default(DownloadImageTask(courseTitleImage), courseTitleImageUrl, null, 2, null)
    }
    fun setCourseDescription(description: String): Unit {
        val activityMoreAboutCourseBinding: ActivityMoreAboutCourseBinding = binding
        if (activityMoreAboutCourseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMoreAboutCourseBinding = null
        activityMoreAboutCourseBinding.courseDescription.setText(description)
    }
    fun setBenefitsData(benefits: List<Benefit>): Unit {
        val activityMoreAboutCourseBinding: ActivityMoreAboutCourseBinding = binding
        val activityMoreAboutCourseBinding2: ActivityMoreAboutCourseBinding = null
        if (activityMoreAboutCourseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMoreAboutCourseBinding = null
        val recyclerView: RecyclerView = activityMoreAboutCourseBinding.benefitsRecyclerView
        val linearLayoutManager: LinearLayoutManager = LinearLayoutManager(this)
        linearLayoutManager.setOrientation(0)
        recyclerView.setLayoutManager(linearLayoutManager)
        val activityMoreAboutCourseBinding3: ActivityMoreAboutCourseBinding = binding
        if (activityMoreAboutCourseBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding3
        activityMoreAboutCourseBinding2.benefitsRecyclerView.setAdapter(BenefitsViewAdapter(benefits))
    }
    fun setEnglishLevel(englishLevel: EnglishLevel): Unit {
        val activityMoreAboutCourseBinding: ActivityMoreAboutCourseBinding = binding
        val activityMoreAboutCourseBinding2: ActivityMoreAboutCourseBinding = null
        if (activityMoreAboutCourseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMoreAboutCourseBinding = null
        activityMoreAboutCourseBinding.englishLevelLabel.setText(englishLevel.getTitleResource())
        val activityMoreAboutCourseBinding3: ActivityMoreAboutCourseBinding = binding
        if (activityMoreAboutCourseBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding3
        activityMoreAboutCourseBinding2.englishLevelImage.setImageResource(englishLevel.getImageResource())
    }
    fun showCourseStats(statsItems: List<StatsItem>): Unit {
        val activityMoreAboutCourseBinding: ActivityMoreAboutCourseBinding = binding
        val activityMoreAboutCourseBinding2: ActivityMoreAboutCourseBinding = null
        if (activityMoreAboutCourseBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityMoreAboutCourseBinding = null
        activityMoreAboutCourseBinding.statsRecyclerView.setLayoutManager(LinearLayoutManager(this))
        val activityMoreAboutCourseBinding3: ActivityMoreAboutCourseBinding = binding
        if (activityMoreAboutCourseBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityMoreAboutCourseBinding2 = activityMoreAboutCourseBinding3
        activityMoreAboutCourseBinding2.statsRecyclerView.setAdapter(StatsViewAdapter(statsItems))
    }
}
