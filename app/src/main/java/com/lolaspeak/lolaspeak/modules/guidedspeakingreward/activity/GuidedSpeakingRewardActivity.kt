package com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity

import android.animation.Animator
import android.animation.ValueAnimator
import android.content.res.Resources
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.view.animation.LinearInterpolator
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityGuidedSpeakingRewardBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.GuidedSpeakingRewardConfigurator
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.interactor.GuidedSpeakingRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.router.GuidedSpeakingRewardRouterInput
import kotlin.Unit
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class GuidedSpeakingRewardActivity : LocalizedActivity implements GuidedSpeakingRewardActivityInput {
    private var xi: ,
    private val CORRECT_MEANING_EXTRA: String
    private val PHRASES_COUNT_EXTRA: String
    private val SCORE_EXTRA: String
    private val TRY_AGAIN_EXTRA: String
    private var binding: ActivityGuidedSpeakingRewardBinding
    private var fillingProgressAudioPlayer: MediaPlayer
    private var fillingProgressCompletedAudioPlayer: MediaPlayer
    private var interactor: GuidedSpeakingRewardInteractorInput
    private var progressAnimation: ValueAnimator
    private var router: GuidedSpeakingRewardRouterInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGuidedSpeakingRewardBinding = ActivityGuidedSpeakingRewardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val guidedSpeakingRewardInteractorInput: GuidedSpeakingRewardInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GuidedSpeakingRewardConfigurator.INSTANCE.configure(this)
        configureView()
        val guidedSpeakingRewardInteractorInput2: GuidedSpeakingRewardInteractorInput = interactor
        if (guidedSpeakingRewardInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        guidedSpeakingRewardInteractorInput = guidedSpeakingRewardInteractorInput2
        guidedSpeakingRewardInteractorInput.initialize()
    }
    fun configure(interactor: GuidedSpeakingRewardInteractorInput, router: GuidedSpeakingRewardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGuidedSpeakingRewardBinding: ActivityGuidedSpeakingRewardBinding = binding
        val activityGuidedSpeakingRewardBinding2: ActivityGuidedSpeakingRewardBinding = null
        if (activityGuidedSpeakingRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGuidedSpeakingRewardBinding = null
        activityGuidedSpeakingRewardBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GuidedSpeakingRewardActivity.configureView$lambda$0(GuidedSpeakingRewardActivity.this, view)
        })
        val activityGuidedSpeakingRewardBinding3: ActivityGuidedSpeakingRewardBinding = binding
        if (activityGuidedSpeakingRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGuidedSpeakingRewardBinding3 = null
        val guidedSpeakingRewardActivity: GuidedSpeakingRewardActivity = this
        activityGuidedSpeakingRewardBinding3.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, guidedSpeakingRewardActivity, 0.0f, 0.0f, 6, null))
        val activityGuidedSpeakingRewardBinding4: ActivityGuidedSpeakingRewardBinding = binding
        if (activityGuidedSpeakingRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGuidedSpeakingRewardBinding4 = null
        activityGuidedSpeakingRewardBinding4.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GuidedSpeakingRewardActivity.configureView$lambda$1(GuidedSpeakingRewardActivity.this, view)
        })
        val activityGuidedSpeakingRewardBinding5: ActivityGuidedSpeakingRewardBinding = binding
        if (activityGuidedSpeakingRewardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGuidedSpeakingRewardBinding2 = activityGuidedSpeakingRewardBinding5
        activityGuidedSpeakingRewardBinding2.tryAgain.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GuidedSpeakingRewardActivity.configureView$lambda$2(GuidedSpeakingRewardActivity.this, view)
        })
        fillingProgressAudioPlayer = MediaPlayer.create(guidedSpeakingRewardActivity, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(guidedSpeakingRewardActivity, R.raw.success)
    }
    private var guidedSpeakingRewardInteractorInput: GuidedSpeakingRewardInteractorInput
    private var guidedSpeakingRewardInteractorInput: GuidedSpeakingRewardInteractorInput
    private var guidedSpeakingRewardInteractorInput: GuidedSpeakingRewardInteractorInput
    fun close(): Unit {
        val guidedSpeakingRewardRouterInput: GuidedSpeakingRewardRouterInput = router
        if (guidedSpeakingRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        guidedSpeakingRewardRouterInput = null
        guidedSpeakingRewardRouterInput.close()
    }
    fun displayTryAgain(): Unit {
        val guidedSpeakingRewardRouterInput: GuidedSpeakingRewardRouterInput = router
        if (guidedSpeakingRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        guidedSpeakingRewardRouterInput = null
        guidedSpeakingRewardRouterInput.closeAndTryAgain()
    }
    fun displayInitialData(phrasesCount: Int): Unit {
        String str
        String str2
        val activityGuidedSpeakingRewardBinding: ActivityGuidedSpeakingRewardBinding = binding
        val activityGuidedSpeakingRewardBinding2: ActivityGuidedSpeakingRewardBinding = null
        if (activityGuidedSpeakingRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGuidedSpeakingRewardBinding = null
        val bitmapShaderTextView: BitmapShaderTextView = activityGuidedSpeakingRewardBinding.meaningScore
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        str = phrasesCount + "/0"
        } else {
        str = "0/" + phrasesCount
        bitmapShaderTextView.setText(str)
        val activityGuidedSpeakingRewardBinding3: ActivityGuidedSpeakingRewardBinding = binding
        if (activityGuidedSpeakingRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGuidedSpeakingRewardBinding3 = null
        val bitmapShaderTextView2: BitmapShaderTextView = activityGuidedSpeakingRewardBinding3.grammarScore
        val resources2: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources2)) {
        str2 = phrasesCount + "/0"
        } else {
        str2 = "0/" + phrasesCount
        bitmapShaderTextView2.setText(str2)
        val activityGuidedSpeakingRewardBinding4: ActivityGuidedSpeakingRewardBinding = binding
        if (activityGuidedSpeakingRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGuidedSpeakingRewardBinding2 = activityGuidedSpeakingRewardBinding4
        val bitmapShaderTextView3: BitmapShaderTextView = activityGuidedSpeakingRewardBinding2.totalScore
        val resources3: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)")
        bitmapShaderTextView3.setText(ResourcesExtKt.isRtl(resources3) ? "%0" : "0%")
    }
    fun displayScore(score: Int, phrasesCount: Int, correctMeaning: Int, correctGrammar: Int): Unit {
        val roundToLong: Long = MathKt.roundToLong((score * 2100) / 100.0f)
        val activityGuidedSpeakingRewardBinding: ActivityGuidedSpeakingRewardBinding = binding
        val activityGuidedSpeakingRewardBinding2: ActivityGuidedSpeakingRewardBinding = null
        if (activityGuidedSpeakingRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGuidedSpeakingRewardBinding = null
        val f: Float = phrasesCount
        activityGuidedSpeakingRewardBinding.meaningProgress.setProgress((correctMeaning / f) * 100.0f, roundToLong, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayScore$lambda$0
        displayScore$lambda$0 = GuidedSpeakingRewardActivity.displayScore$lambda$0(phrasesCount, this, ((Integer) obj).intValue())
        return displayScore$lambda$0
        })
        val activityGuidedSpeakingRewardBinding3: ActivityGuidedSpeakingRewardBinding = binding
        if (activityGuidedSpeakingRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGuidedSpeakingRewardBinding2 = activityGuidedSpeakingRewardBinding3
        activityGuidedSpeakingRewardBinding2.grammarProgress.setProgress((correctGrammar / f) * 100.0f, roundToLong, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayScore$lambda$1
        displayScore$lambda$1 = GuidedSpeakingRewardActivity.displayScore$lambda$1(phrasesCount, this, ((Integer) obj).intValue())
        return displayScore$lambda$1
        })
        val ofFloat: ValueAnimator = ValueAnimator.ofFloat(0.0f, score)
        progressAnimation = ofFloat
        Intrinsics.checkNotNull(ofFloat)
        ofFloat.setInterpolator(LinearInterpolator())
        val valueAnimator: ValueAnimator = progressAnimation
        Intrinsics.checkNotNull(valueAnimator)
        valueAnimator.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator2) {
        GuidedSpeakingRewardActivity.displayScore$lambda$2(GuidedSpeakingRewardActivity.this, valueAnimator2)
        })
        val valueAnimator2: ValueAnimator = progressAnimation
        Intrinsics.checkNotNull(valueAnimator2)
        valueAnimator2.setDuration(roundToLong)
        val valueAnimator3: ValueAnimator = progressAnimation
        Intrinsics.checkNotNull(valueAnimator3)
        valueAnimator3.addListener(Animator.AnimatorListener() {             override // android.animation.Animator.AnimatorListener
        void onAnimationCancel(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationRepeat(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationStart(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animator) {
        GuidedSpeakingRewardInteractorInput guidedSpeakingRewardInteractorInput
        guidedSpeakingRewardInteractorInput = GuidedSpeakingRewardActivity.interactor
        if (guidedSpeakingRewardInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        guidedSpeakingRewardInteractorInput = null
        guidedSpeakingRewardInteractorInput.notifyProgressAnimationEnd()
        })
        val valueAnimator4: ValueAnimator = progressAnimation
        Intrinsics.checkNotNull(valueAnimator4)
        valueAnimator4.start()
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.start()
    }
    private var str: String
    private var roundToInt: Int
    private var activityGuidedSpeakingRewardBinding: ActivityGuidedSpeakingRewardBinding
    private var bitmapShaderTextView: BitmapShaderTextView
    private var resources: Resources
    private var str: String
    private var roundToInt: Int
    private var activityGuidedSpeakingRewardBinding: ActivityGuidedSpeakingRewardBinding
    private var bitmapShaderTextView: BitmapShaderTextView
    private var resources: Resources
    private var animatedValue: Any
    private var floatValue: Float
    private var activityGuidedSpeakingRewardBinding: ActivityGuidedSpeakingRewardBinding
    private var activityGuidedSpeakingRewardBinding2: ActivityGuidedSpeakingRewardBinding
    private var roundToInt: Int
    private var activityGuidedSpeakingRewardBinding3: ActivityGuidedSpeakingRewardBinding
    private var bitmapShaderTextView: BitmapShaderTextView
    private var resources: Resources
    fun stopProgressAudio(): Unit {
        val valueAnimator: ValueAnimator = progressAnimation
        if (valueAnimator != null) {
        valueAnimator.cancel()
        progressAnimation = null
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
    fun onDestroy(): Unit {
        super.onDestroy()
        stopProgressAudio()
    }
}
