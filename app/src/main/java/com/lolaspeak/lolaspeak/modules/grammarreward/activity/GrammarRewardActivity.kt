package com.lolaspeak.lolaspeak.modules.grammarreward.activity

import android.animation.ObjectAnimator
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Property
import android.view.View
import android.widget.TextView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarRewardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.grammarreward.GrammarRewardConfigurator
import com.lolaspeak.lolaspeak.modules.grammarreward.interactor.GrammarRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.grammarreward.router.GrammarRewardRouterInput
class GrammarRewardActivity : LocalizedActivity implements GrammarRewardActivityInput {
    private var xi: ,
    private val NEXT_PRACTICE_EXTRA: String
    private val QUALITY_EXTRA: String
    private val TRY_AGAIN_EXTRA: String
    private var binding: ActivityGrammarRewardBinding
    private var fillingProgressAudioPlayer: MediaPlayer
    private var fillingProgressCompletedAudioPlayer: MediaPlayer
    private var interactor: GrammarRewardInteractorInput
    private val progressAnimationListener: GrammarRewardActivity$progressAnimationListener$1
    private var router: GrammarRewardRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGrammarRewardBinding = ActivityGrammarRewardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val grammarRewardInteractorInput: GrammarRewardInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GrammarRewardConfigurator.INSTANCE.configure(this)
        configureView()
        val grammarRewardInteractorInput2: GrammarRewardInteractorInput = interactor
        if (grammarRewardInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        grammarRewardInteractorInput = grammarRewardInteractorInput2
        grammarRewardInteractorInput.requestInitialData()
    }
    fun configure(interactor: GrammarRewardInteractorInput, router: GrammarRewardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGrammarRewardBinding: ActivityGrammarRewardBinding = binding
        val activityGrammarRewardBinding2: ActivityGrammarRewardBinding = null
        if (activityGrammarRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding = null
        activityGrammarRewardBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarRewardActivity.configureView$lambda$0(GrammarRewardActivity.this, view)
        })
        val activityGrammarRewardBinding3: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding3 = null
        activityGrammarRewardBinding3.tryAgain.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarRewardActivity.configureView$lambda$1(GrammarRewardActivity.this, view)
        })
        val activityGrammarRewardBinding4: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding4 = null
        val grammarRewardActivity: GrammarRewardActivity = this
        activityGrammarRewardBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, grammarRewardActivity, 0.0f, 0.0f, 6, null))
        val activityGrammarRewardBinding5: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding5 = null
        activityGrammarRewardBinding5.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarRewardActivity.configureView$lambda$2(GrammarRewardActivity.this, view)
        })
        val activityGrammarRewardBinding6: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGrammarRewardBinding2 = activityGrammarRewardBinding6
        activityGrammarRewardBinding2.finishTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarRewardActivity.configureView$lambda$3(GrammarRewardActivity.this, view)
        })
        fillingProgressAudioPlayer = MediaPlayer.create(grammarRewardActivity, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(grammarRewardActivity, R.raw.success)
    }
    private var grammarRewardInteractorInput: GrammarRewardInteractorInput
    private var grammarRewardInteractorInput: GrammarRewardInteractorInput
    private var grammarRewardInteractorInput: GrammarRewardInteractorInput
    private var grammarRewardInteractorInput: GrammarRewardInteractorInput
    fun displayQuality(quality: Int): Unit {
        val activityGrammarRewardBinding: ActivityGrammarRewardBinding = binding
        val activityGrammarRewardBinding2: ActivityGrammarRewardBinding = null
        if (activityGrammarRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding = null
        activityGrammarRewardBinding.progressBar.setListener(progressAnimationListener)
        val activityGrammarRewardBinding3: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding3 = null
        activityGrammarRewardBinding3.progressBar.setDuration(2100)
        val activityGrammarRewardBinding4: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGrammarRewardBinding2 = activityGrammarRewardBinding4
        activityGrammarRewardBinding2.progressBar.setProgress(quality)
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.start()
    }
    fun displayButtons(nextPracticeAvailable: Boolean): Unit {
        val activityGrammarRewardBinding: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding = null
        val finishTextView: TextView = activityGrammarRewardBinding.finishTextView
        Intrinsics.checkNotNullExpressionValue(finishTextView, "finishTextView")
        finishTextView.setVisibility(nextPracticeAvailable ? 0 : 8)
    }
    fun displayTitle(title: String): Unit {
        val activityGrammarRewardBinding: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding = null
        activityGrammarRewardBinding.titleLabel.setText(title)
        activityGrammarRewardBinding.titleLabel.setVisibility(0)
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_X, 0.5f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_Y, 0.5f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(activityGrammarRewardBinding.titleLabel, (Property<TextView, Float>) View.TRANSLATION_Y, 100.0f, 0.0f).setDuration(1000L).start()
    }
    fun closeActivity(): Unit {
        val grammarRewardRouterInput: GrammarRewardRouterInput = router
        if (grammarRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRewardRouterInput = null
        grammarRewardRouterInput.close()
    }
    fun displayTryAgain(): Unit {
        val grammarRewardRouterInput: GrammarRewardRouterInput = router
        if (grammarRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRewardRouterInput = null
        grammarRewardRouterInput.closeAndTryAgain()
    }
    fun displayNextPractice(): Unit {
        val grammarRewardRouterInput: GrammarRewardRouterInput = router
        if (grammarRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarRewardRouterInput = null
        grammarRewardRouterInput.closeAndNextPractice()
    }
    fun stopProgressAudio(): Unit {
        val activityGrammarRewardBinding: ActivityGrammarRewardBinding = binding
        if (activityGrammarRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarRewardBinding = null
        activityGrammarRewardBinding.progressBar.setListener(null)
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
        Intrinsics.checkNotNull(create)
        create.start()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        stopProgressAudio()
    }
}
