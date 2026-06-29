package com.lolaspeak.lolaspeak.modules.readingchatreward.activity

import android.animation.ObjectAnimator
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Property
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.FragmentResultListener
import com.facebook.login.widget.ToolTipPopup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RewardProgress
import com.lolaspeak.lolaspeak.databinding.ActivityChatRewardBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.readingchatreward.ReadingChatRewardConfigurator
import com.lolaspeak.lolaspeak.modules.readingchatreward.components.GuidedSpeakingBalloon
import com.lolaspeak.lolaspeak.modules.readingchatreward.interactor.ReadingChatRewardInteractorInput
import com.lolaspeak.lolaspeak.modules.readingchatreward.router.ReadingChatRewardRouterInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.skydoves.balloon.Balloon
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.jvm.functions.Function0
class ReadingChatRewardActivity : LocalizedActivity implements ReadingChatRewardActivityInput {
    private var k: ,
    private val CHAT_ID_EXTRA: String
    private val QUALITY_EXTRA: String
    private val SHOW_GUIDED_SPEAKING_BUTTONS_EXTRA: String
    private val TAG: String
    private val TRY_AGAIN_EXTRA: String
    private val TRY_GUIDED_EXTRA: String
    private var binding: ActivityChatRewardBinding
    private val feedbackResultLauncher: ActivityResultLauncher<Intent>
    private var fillingProgressAudioPlayer: MediaPlayer
    private var fillingProgressCompletedAudioPlayer: MediaPlayer
    private var interactor: ReadingChatRewardInteractorInput
    private val progressAnimationListener: ReadingChatRewardActivity$progressAnimationListener$1
    private var router: ReadingChatRewardRouterInput
    fun ReadingChatRewardActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        ReadingChatRewardActivity.feedbackResultLauncher$lambda$0(ReadingChatRewardActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        feedbackResultLauncher = registerForActivityResult
        progressAnimationListener = RewardProgress.OnRewardProgressListener() {             override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
        void onProgressAnimationEnd(double x, double y) {
        ReadingChatRewardInteractorInput readingChatRewardInteractorInput
        readingChatRewardInteractorInput = ReadingChatRewardActivity.interactor
        if (readingChatRewardInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        readingChatRewardInteractorInput = null
        readingChatRewardInteractorInput.notifyProgressAnimationEnd(x, y)
        }
    }
    fun getGuidedSpeakingBalloon(): Balloon {
        return (Balloon) guidedSpeakingBalloon.getValue()
    }
    fun getMainHandler(): Handler {
        return (Handler) mainHandler.getValue()
    }
    private var readingChatRewardInteractorInput: ReadingChatRewardInteractorInput
    private var readingChatRewardInteractorInput2: ReadingChatRewardInteractorInput
    private var readingChatRewardInteractorInput3: ReadingChatRewardInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityChatRewardBinding = ActivityChatRewardBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val readingChatRewardInteractorInput: ReadingChatRewardInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        ReadingChatRewardConfigurator.INSTANCE.configure(this)
        configureView()
        val readingChatRewardInteractorInput2: ReadingChatRewardInteractorInput = interactor
        if (readingChatRewardInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        readingChatRewardInteractorInput = readingChatRewardInteractorInput2
        readingChatRewardInteractorInput.requestInitialData()
    }
    fun configure(interactor: ReadingChatRewardInteractorInput, router: ReadingChatRewardRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityChatRewardBinding: ActivityChatRewardBinding = binding
        val activityChatRewardBinding2: ActivityChatRewardBinding = null
        if (activityChatRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding = null
        activityChatRewardBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReadingChatRewardActivity.configureView$lambda$0(ReadingChatRewardActivity.this, view)
        })
        val activityChatRewardBinding3: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding3 = null
        activityChatRewardBinding3.tryAgain.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReadingChatRewardActivity.configureView$lambda$1(ReadingChatRewardActivity.this, view)
        })
        val activityChatRewardBinding4: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding4 = null
        val readingChatRewardActivity: ReadingChatRewardActivity = this
        activityChatRewardBinding4.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, readingChatRewardActivity, 0.0f, 0.0f, 6, null))
        val activityChatRewardBinding5: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding5 = null
        activityChatRewardBinding5.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReadingChatRewardActivity.configureView$lambda$2(ReadingChatRewardActivity.this, view)
        })
        val activityChatRewardBinding6: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding6 = null
        activityChatRewardBinding6.skipTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReadingChatRewardActivity.configureView$lambda$3(ReadingChatRewardActivity.this, view)
        })
        val activityChatRewardBinding7: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding7 = null
        activityChatRewardBinding7.guidedChatButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, readingChatRewardActivity, 0.0f, 0.0f, 6, null))
        val activityChatRewardBinding8: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatRewardBinding2 = activityChatRewardBinding8
        activityChatRewardBinding2.guidedChatButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        ReadingChatRewardActivity.configureView$lambda$4(ReadingChatRewardActivity.this, view)
        })
        fillingProgressAudioPlayer = MediaPlayer.create(readingChatRewardActivity, R.raw.filling_progress)
        fillingProgressCompletedAudioPlayer = MediaPlayer.create(readingChatRewardActivity, R.raw.success)
        getSupportFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY, this, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        ReadingChatRewardActivity.configureView$lambda$5(ReadingChatRewardActivity.this, str, bundle)
        })
    }
    private var readingChatRewardInteractorInput: ReadingChatRewardInteractorInput
    private var readingChatRewardInteractorInput: ReadingChatRewardInteractorInput
    private var readingChatRewardInteractorInput: ReadingChatRewardInteractorInput
    private var readingChatRewardInteractorInput: ReadingChatRewardInteractorInput
    private var readingChatRewardInteractorInput: ReadingChatRewardInteractorInput
    private var i: Int
    private var readingChatRewardInteractorInput: ReadingChatRewardInteractorInput
    fun displayQuality(quality: Int): Unit {
        val activityChatRewardBinding: ActivityChatRewardBinding = binding
        val activityChatRewardBinding2: ActivityChatRewardBinding = null
        if (activityChatRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding = null
        activityChatRewardBinding.progressBar.setListener(progressAnimationListener)
        val activityChatRewardBinding3: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding3 = null
        activityChatRewardBinding3.progressBar.setDuration(2100)
        val activityChatRewardBinding4: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityChatRewardBinding2 = activityChatRewardBinding4
        activityChatRewardBinding2.progressBar.setProgress(quality)
        val mediaPlayer: MediaPlayer = fillingProgressAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.start()
    }
    fun displayTitle(title: String): Unit {
        val activityChatRewardBinding: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding = null
        activityChatRewardBinding.titleLabel.setText(title)
        activityChatRewardBinding.titleLabel.setVisibility(0)
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_X, 0.5f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.SCALE_Y, 0.5f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(1000L).start()
        ObjectAnimator.ofFloat(activityChatRewardBinding.titleLabel, (Property<TextView, Float>) View.TRANSLATION_Y, 100.0f, 0.0f).setDuration(1000L).start()
    }
    fun closeActivity(): Unit {
        val readingChatRewardRouterInput: ReadingChatRewardRouterInput = null
        getMainHandler().removeCallbacksAndMessages(null)
        if (getGuidedSpeakingBalloon().getIsShowing()) {
        getGuidedSpeakingBalloon().dismiss()
        val readingChatRewardRouterInput2: ReadingChatRewardRouterInput = router
        if (readingChatRewardRouterInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        } else {
        readingChatRewardRouterInput = readingChatRewardRouterInput2
        readingChatRewardRouterInput.close()
    }
    fun displayTryAgain(): Unit {
        val readingChatRewardRouterInput: ReadingChatRewardRouterInput = null
        getMainHandler().removeCallbacksAndMessages(null)
        if (getGuidedSpeakingBalloon().getIsShowing()) {
        getGuidedSpeakingBalloon().dismiss()
        val readingChatRewardRouterInput2: ReadingChatRewardRouterInput = router
        if (readingChatRewardRouterInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        } else {
        readingChatRewardRouterInput = readingChatRewardRouterInput2
        readingChatRewardRouterInput.closeAndTryAgain()
    }
    fun stopProgressAudio(): Unit {
        val activityChatRewardBinding: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding = null
        activityChatRewardBinding.progressBar.setListener(null)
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
    fun displayFiveStarRateModal(): Unit {
        FiveStarRateModal.INSTANCE.newInstance(false, FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN, null).show(getSupportFragmentManager(), FiveStarRateModal.TAG)
    }
    fun displayFeedbackScreen(rate: Int, itemId: Int, containerId: Integer, feedbackKind: FeedbackKind, reasons: Array<UserComplaintReason>): Unit {
        val readingChatRewardRouterInput: ReadingChatRewardRouterInput = router
        if (readingChatRewardRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        readingChatRewardRouterInput = null
        readingChatRewardRouterInput.openFeedbackScreen(feedbackResultLauncher, rate, itemId, containerId, feedbackKind, reasons)
    }
    fun displayGratitudeBanner(): Unit {
        val duration: Builder = InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME)
        val string: String = getString(R.string.screen_winback_gratitude_title)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val title: Builder = duration.title(string)
        val string2: String = getString(R.string.screen_winback_gratitude_subtitle)
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        title.message(string2).show()
    }
    fun displayRepeatWithGuidedSpeaking(): Unit {
        val readingChatRewardRouterInput: ReadingChatRewardRouterInput = null
        getMainHandler().removeCallbacksAndMessages(null)
        if (getGuidedSpeakingBalloon().getIsShowing()) {
        getGuidedSpeakingBalloon().dismiss()
        val readingChatRewardRouterInput2: ReadingChatRewardRouterInput = router
        if (readingChatRewardRouterInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        } else {
        readingChatRewardRouterInput = readingChatRewardRouterInput2
        readingChatRewardRouterInput.closeRepeatWithGuidedSpeaking()
    }
    fun displayGuidedSpeakingButtons(): Unit {
        val activityChatRewardBinding: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding = null
        activityChatRewardBinding.guidedChatButton.setVisibility(0)
        activityChatRewardBinding.skipTextView.setVisibility(0)
        val guidedChatButton: LinearLayout = activityChatRewardBinding.guidedChatButton
        Intrinsics.checkNotNullExpressionValue(guidedChatButton, "guidedChatButton")
        val linearLayout: LinearLayout = guidedChatButton
        if (linearLayout.isLaidOut() && !linearLayout.isLayoutRequested()) {
        getMainHandler().postDelayed(ReadingChatRewardActivity$displayGuidedSpeakingButtons$1$1$1(this, activityChatRewardBinding), 750L)
        } else {
        linearLayout.addOnLayoutChangeListener(View.OnLayoutChangeListener() {                 override // android.view.View.OnLayoutChangeListener
        void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
        view.removeOnLayoutChangeListener(this)
        ReadingChatRewardActivity.getMainHandler().postDelayed(ReadingChatRewardActivity$displayGuidedSpeakingButtons$1$1$1(ReadingChatRewardActivity.this, activityChatRewardBinding), 750L)
        })
    }
    fun displayContinueButton(): Unit {
        val activityChatRewardBinding: ActivityChatRewardBinding = binding
        if (activityChatRewardBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityChatRewardBinding = null
        activityChatRewardBinding.continueButton.setVisibility(0)
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        stopProgressAudio()
    }
}
