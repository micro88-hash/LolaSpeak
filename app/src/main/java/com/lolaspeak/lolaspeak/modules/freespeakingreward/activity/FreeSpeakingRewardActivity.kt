package com.lolaspeak.lolaspeak.modules.freespeakingreward.activity

import android.content.res.Resources
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.TextView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFreeSpeakingRewardBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.freespeakingreward.FreeSpeakingRewardConfigurator
import com.lolaspeak.lolaspeak.modules.freespeakingreward.interactor.FreeSpeakingRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.freespeakingreward.router.FreeSpeakingRewardRouterInput
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class FreeSpeakingRewardActivity : LocalizedActivity implements FreeSpeakingRewardActivityInput {
    private var k: ,
    private val COMPLETED_TASKS_EXTRA: String
    private val LEVEL_EXTRA: String
    private val NATIVENESS_EXTRA: String
    private val SCORE_EXTRA: String
    private val TOTAL_TASKS_EXTRA: String
    private val TRY_AGAIN_EXTRA: String
    private val WORDS_SPOKEN_EXTRA: String
    private var binding: ActivityFreeSpeakingRewardBinding
    private var fillingProgressAudioPlayer: MediaPlayer
    private var fillingProgressCompletedAudioPlayer: MediaPlayer
    private var interactor: FreeSpeakingRewardInteractorInput
    private var mainHandler: Handler
    private var router: FreeSpeakingRewardRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityFreeSpeakingRewardBinding = ActivityFreeSpeakingRewardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val freeSpeakingRewardInteractorInput: FreeSpeakingRewardInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        FreeSpeakingRewardConfigurator.INSTANCE.configure(this)
        configureView()
        val freeSpeakingRewardInteractorInput2: FreeSpeakingRewardInteractorInput = interactor
        if (freeSpeakingRewardInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        freeSpeakingRewardInteractorInput = freeSpeakingRewardInteractorInput2
        freeSpeakingRewardInteractorInput.initialize()
    }
    fun configure(interactor: FreeSpeakingRewardInteractorInput, router: FreeSpeakingRewardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityFreeSpeakingRewardBinding: ActivityFreeSpeakingRewardBinding = binding
        val activityFreeSpeakingRewardBinding2: ActivityFreeSpeakingRewardBinding = null
        if (activityFreeSpeakingRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingRewardBinding = null
        activityFreeSpeakingRewardBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingRewardActivity.configureView$lambda$0(FreeSpeakingRewardActivity.this, view)
        })
        val activityFreeSpeakingRewardBinding3: ActivityFreeSpeakingRewardBinding = binding
        if (activityFreeSpeakingRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingRewardBinding3 = null
        val freeSpeakingRewardActivity: FreeSpeakingRewardActivity = this
        activityFreeSpeakingRewardBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, freeSpeakingRewardActivity, 0.0f, 0.0f, 6, null))
        val activityFreeSpeakingRewardBinding4: ActivityFreeSpeakingRewardBinding = binding
        if (activityFreeSpeakingRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingRewardBinding4 = null
        activityFreeSpeakingRewardBinding4.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingRewardActivity.configureView$lambda$1(FreeSpeakingRewardActivity.this, view)
        })
        val activityFreeSpeakingRewardBinding5: ActivityFreeSpeakingRewardBinding = binding
        if (activityFreeSpeakingRewardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingRewardBinding5 = null
        activityFreeSpeakingRewardBinding5.startOverButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, freeSpeakingRewardActivity, 0.0f, 0.0f, 6, null))
        val activityFreeSpeakingRewardBinding6: ActivityFreeSpeakingRewardBinding = binding
        if (activityFreeSpeakingRewardBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityFreeSpeakingRewardBinding2 = activityFreeSpeakingRewardBinding6
        activityFreeSpeakingRewardBinding2.startOverButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        FreeSpeakingRewardActivity.configureView$lambda$2(FreeSpeakingRewardActivity.this, view)
        })
        fillingProgressAudioPlayer = MediaPlayer.create(freeSpeakingRewardActivity, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(freeSpeakingRewardActivity, R.raw.success)
    }
    private var freeSpeakingRewardInteractorInput: FreeSpeakingRewardInteractorInput
    private var freeSpeakingRewardInteractorInput: FreeSpeakingRewardInteractorInput
    private var freeSpeakingRewardInteractorInput: FreeSpeakingRewardInteractorInput
    fun close(): Unit {
        val freeSpeakingRewardRouterInput: FreeSpeakingRewardRouterInput = router
        if (freeSpeakingRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRewardRouterInput = null
        freeSpeakingRewardRouterInput.close()
    }
    fun displayTryAgain(): Unit {
        val freeSpeakingRewardRouterInput: FreeSpeakingRewardRouterInput = router
        if (freeSpeakingRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRewardRouterInput = null
        freeSpeakingRewardRouterInput.closeAndTryAgain()
    }
    fun displayScores(score: Int, nativeness: Int, level: String): Unit {
        val activityFreeSpeakingRewardBinding: ActivityFreeSpeakingRewardBinding = binding
        if (activityFreeSpeakingRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingRewardBinding = null
        val textView: TextView = activityFreeSpeakingRewardBinding.grammarTextView
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        textView.setText(ResourcesExtKt.isRtl(resources) ? "%0" : "0%")
        val textView2: TextView = activityFreeSpeakingRewardBinding.nativenessTextView
        val resources2: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)")
        textView2.setText(ResourcesExtKt.isRtl(resources2) ? "%0" : "0%")
        activityFreeSpeakingRewardBinding.levelTextView.setText(level)
        if (score > 0 || nativeness > 0) {
        mainHandler.postDelayed(Runnable() {                 override // java.lang.Runnable
        void run() {
        FreeSpeakingRewardActivity.displayScores$lambda$0$0(FreeSpeakingRewardActivity.this, score, nativeness, activityFreeSpeakingRewardBinding)
        }, 500L)
    }
    private var mediaPlayer: MediaPlayer
    private var roundToLong: Long
    fun Function1(): new {
        override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayScores$lambda$0$0$0
        displayScores$lambda$0$0$0 = FreeSpeakingRewardActivity.displayScores$lambda$0$0$0(ActivityFreeSpeakingRewardBinding.this, freeSpeakingRewardActivity, ((Integer) obj).intValue())
        return displayScores$lambda$0$0$0
    }
    fun Function1(): new {
        override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayScores$lambda$0$0$1
        displayScores$lambda$0$0$1 = FreeSpeakingRewardActivity.displayScores$lambda$0$0$1(ActivityFreeSpeakingRewardBinding.this, freeSpeakingRewardActivity, ((Integer) obj).intValue())
        return displayScores$lambda$0$0$1
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        FreeSpeakingRewardActivity.displayScores$lambda$0$0$2(FreeSpeakingRewardActivity.this)
    }
    private var textView: TextView
    private var resources: Resources
    private var textView: TextView
    private var resources: Resources
    private var freeSpeakingRewardInteractorInput: FreeSpeakingRewardInteractorInput
    fun stopProgressAudio(): Unit {
        try {
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.stop()
        } catch (Exception unused) {
        try {
        val mediaPlayer2: MediaPlayer = fillingProgressCompletedAudioPlayer
        if (mediaPlayer2 != null) {
        mediaPlayer2.stop()
        } catch (Exception unused2) {
    }
    fun playProgressCompletedAudio(): Unit {
        val create: MediaPlayer = MediaPlayer.create(this, R.raw.success)
        fillingProgressCompletedAudioPlayer = create
        if (create != null) {
        create.start()
    }
    fun displayTasks(totalTasks: Int, completedTasks: Int): Unit {
        val activityFreeSpeakingRewardBinding: ActivityFreeSpeakingRewardBinding = binding
        val activityFreeSpeakingRewardBinding2: ActivityFreeSpeakingRewardBinding = null
        if (activityFreeSpeakingRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingRewardBinding = null
        activityFreeSpeakingRewardBinding.goalsCompletedTextView.setText(getString(R.string.screen_chats_free_speaking_goals_completed, Object[]{Integer.valueOf(completedTasks), Integer.valueOf(totalTasks)}))
        val activityFreeSpeakingRewardBinding3: ActivityFreeSpeakingRewardBinding = binding
        if (activityFreeSpeakingRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityFreeSpeakingRewardBinding2 = activityFreeSpeakingRewardBinding3
        activityFreeSpeakingRewardBinding2.tasksProgressComponent.setData(totalTasks, completedTasks)
    }
    fun displayWordsSpoken(wordsCount: Int): Unit {
        val activityFreeSpeakingRewardBinding: ActivityFreeSpeakingRewardBinding = binding
        if (activityFreeSpeakingRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFreeSpeakingRewardBinding = null
        activityFreeSpeakingRewardBinding.wordsSpoken.setData(String.valueOf(wordsCount))
    }
    fun displayPaywall(): Unit {
        val freeSpeakingRewardRouterInput: FreeSpeakingRewardRouterInput = router
        if (freeSpeakingRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRewardRouterInput = null
        freeSpeakingRewardRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val freeSpeakingRewardRouterInput: FreeSpeakingRewardRouterInput = router
        if (freeSpeakingRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        freeSpeakingRewardRouterInput = null
        freeSpeakingRewardRouterInput.openWinbackOffer()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        mainHandler.removeCallbacksAndMessages(null)
        stopProgressAudio()
    }
}
