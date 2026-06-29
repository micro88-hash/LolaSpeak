package com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity

import android.os.Bundle
import android.view.View
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityStreakDayCompletedBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.StreakDayCompletedConfigurator
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.interactor.StreakDayCompletedInteractorInput
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.router.StreakDayCompletedRouterInput
import com.lolaspeak.lolaspeak.networking.model.streak.StreakData
import com.lolaspeak.lolaspeak.networking.model.streak.StreaksReachedGoal
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
class StreakDayCompletedActivity : LocalizedActivity implements StreakDayCompletedActivityInput {
    private var xi: ,
    private var binding: ActivityStreakDayCompletedBinding
    private var interactor: StreakDayCompletedInteractorInput
    private var router: StreakDayCompletedRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityStreakDayCompletedBinding = ActivityStreakDayCompletedBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val streakDayCompletedInteractorInput: StreakDayCompletedInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        StreakDayCompletedConfigurator.INSTANCE.configure(this)
        configureView()
        val streakDayCompletedInteractorInput2: StreakDayCompletedInteractorInput = interactor
        if (streakDayCompletedInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        streakDayCompletedInteractorInput = streakDayCompletedInteractorInput2
        streakDayCompletedInteractorInput.initialize()
    }
    fun configure(interactor: StreakDayCompletedInteractorInput, router: StreakDayCompletedRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityStreakDayCompletedBinding: ActivityStreakDayCompletedBinding = binding
        val activityStreakDayCompletedBinding2: ActivityStreakDayCompletedBinding = null
        if (activityStreakDayCompletedBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakDayCompletedBinding = null
        activityStreakDayCompletedBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StreakDayCompletedActivity.configureView$lambda$0(StreakDayCompletedActivity.this, view)
        })
        val activityStreakDayCompletedBinding3: ActivityStreakDayCompletedBinding = binding
        if (activityStreakDayCompletedBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakDayCompletedBinding3 = null
        activityStreakDayCompletedBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null))
        val activityStreakDayCompletedBinding4: ActivityStreakDayCompletedBinding = binding
        if (activityStreakDayCompletedBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakDayCompletedBinding4 = null
        activityStreakDayCompletedBinding4.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StreakDayCompletedActivity.configureView$lambda$1(StreakDayCompletedActivity.this, view)
        })
        val activityStreakDayCompletedBinding5: ActivityStreakDayCompletedBinding = binding
        if (activityStreakDayCompletedBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakDayCompletedBinding5 = null
        activityStreakDayCompletedBinding5.usersStreakComponent.hideIconButton()
        val activityStreakDayCompletedBinding6: ActivityStreakDayCompletedBinding = binding
        if (activityStreakDayCompletedBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakDayCompletedBinding2 = activityStreakDayCompletedBinding6
        activityStreakDayCompletedBinding2.usersStreakComponent.setOnShareClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$2
        configureView$lambda$2 = StreakDayCompletedActivity.configureView$lambda$2(StreakDayCompletedActivity.this)
        return configureView$lambda$2
        })
    }
    private var streakDayCompletedInteractorInput: StreakDayCompletedInteractorInput
    private var streakDayCompletedInteractorInput: StreakDayCompletedInteractorInput
    private var streakDayCompletedInteractorInput: StreakDayCompletedInteractorInput
    fun close(): Unit {
        val streakDayCompletedRouterInput: StreakDayCompletedRouterInput = router
        if (streakDayCompletedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        streakDayCompletedRouterInput = null
        streakDayCompletedRouterInput.close()
    }
    fun displayShareStreak(currentStreaksCount: Int): Unit {
        val streakDayCompletedRouterInput: StreakDayCompletedRouterInput = router
        if (streakDayCompletedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        streakDayCompletedRouterInput = null
        streakDayCompletedRouterInput.openShareStreak(currentStreaksCount)
    }
    fun displayUserStreak(currentStreaksCount: Int, lastWeek: List<StreakData>, challengeStreaksDays: List<Integer>, challengeStreaksProgress: Int): Unit {
        val activityStreakDayCompletedBinding: ActivityStreakDayCompletedBinding = binding
        val activityStreakDayCompletedBinding2: ActivityStreakDayCompletedBinding = null
        if (activityStreakDayCompletedBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStreakDayCompletedBinding = null
        activityStreakDayCompletedBinding.usersStreakComponent.setData(currentStreaksCount, 0, lastWeek, challengeStreaksDays, challengeStreaksProgress)
        if (currentStreaksCount == 1) {
        val activityStreakDayCompletedBinding3: ActivityStreakDayCompletedBinding = binding
        if (activityStreakDayCompletedBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStreakDayCompletedBinding2 = activityStreakDayCompletedBinding3
        activityStreakDayCompletedBinding2.usersStreakComponent.showChallengeStartedText()
    }
    fun displayStreakAward(reachedGoal: StreaksReachedGoal): Unit {
        val streakDayCompletedRouterInput: StreakDayCompletedRouterInput = router
        if (streakDayCompletedRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        streakDayCompletedRouterInput = null
        streakDayCompletedRouterInput.openStreakAward(reachedGoal)
    }
}
