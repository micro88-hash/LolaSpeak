package com.lolaspeak.lolaspeak.modules.achievement.activity

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityAchievementBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.achievement.AchievementConfigurator
import com.lolaspeak.lolaspeak.modules.achievement.interactor.AchievementInteractorInput
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.router.AchievementRouterInput
class AchievementActivity : LocalizedActivity implements AchievementActivityInput {
    private var xi: ,
    private val IS_NEW_ACHIEVEMENT_EXTRA: String
    private var binding: ActivityAchievementBinding
    private var interactor: AchievementInteractorInput
    private var router: AchievementRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityAchievementBinding = ActivityAchievementBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val achievementInteractorInput: AchievementInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        AchievementConfigurator.INSTANCE.configure(this)
        configureView()
        val achievementInteractorInput2: AchievementInteractorInput = interactor
        if (achievementInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        achievementInteractorInput = achievementInteractorInput2
        achievementInteractorInput.initialize()
    }
    fun configure(interactor: AchievementInteractorInput, router: AchievementRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        val activityAchievementBinding2: ActivityAchievementBinding = null
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        AchievementActivity.configureView$lambda$0(AchievementActivity.this, view)
        })
        val activityAchievementBinding3: ActivityAchievementBinding = binding
        if (activityAchievementBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding3 = null
        activityAchievementBinding3.noThanksTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        AchievementActivity.configureView$lambda$1(AchievementActivity.this, view)
        })
        val activityAchievementBinding4: ActivityAchievementBinding = binding
        if (activityAchievementBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding4 = null
        activityAchievementBinding4.shareButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        val activityAchievementBinding5: ActivityAchievementBinding = binding
        if (activityAchievementBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding5 = null
        activityAchievementBinding5.shareButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        AchievementActivity.configureView$lambda$2(AchievementActivity.this, view)
        })
        val activityAchievementBinding6: ActivityAchievementBinding = binding
        if (activityAchievementBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityAchievementBinding2 = activityAchievementBinding6
        activityAchievementBinding2.achievementComponent.showShareButton(false)
    }
    private var achievementInteractorInput: AchievementInteractorInput
    private var activityAchievementBinding: ActivityAchievementBinding
    private var achievementInteractorInput: AchievementInteractorInput
    private var noThanksTextView: TextView
    private var achievementInteractorInput2: AchievementInteractorInput
    private var activityAchievementBinding: ActivityAchievementBinding
    private var achievementInteractorInput: AchievementInteractorInput
    private var shareButton: LinearLayout
    private var achievementInteractorInput2: AchievementInteractorInput
    fun close(): Unit {
        val achievementRouterInput: AchievementRouterInput = router
        if (achievementRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        achievementRouterInput = null
        achievementRouterInput.close()
    }
    fun displayTitle(isNewAchievement: Boolean): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.showTitle(isNewAchievement)
    }
    fun displayLogo(image: String): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.setLogo(image)
    }
    fun displayLogo(resId: Int): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.setLogo(resId)
    }
    fun displayKind(kind: AchievementKind): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.setKind(kind)
    }
    fun displayLevel(level: Int): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.setLevel(level)
    }
    fun displayCourseLogo(image: String): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.setCourseLogo(image)
    }
    fun displayResult(kind: AchievementKind, totalAmount: Int): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.setResult(kind, totalAmount)
    }
    fun displayResult(resId: Int): Unit {
        val activityAchievementBinding: ActivityAchievementBinding = binding
        if (activityAchievementBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityAchievementBinding = null
        activityAchievementBinding.achievementComponent.setResult(resId)
    }
    fun shareAchievement(shareImage: String): Unit {
        val achievementRouterInput: AchievementRouterInput = router
        if (achievementRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        achievementRouterInput = null
        achievementRouterInput.openShareAchievement(shareImage)
    }
}
