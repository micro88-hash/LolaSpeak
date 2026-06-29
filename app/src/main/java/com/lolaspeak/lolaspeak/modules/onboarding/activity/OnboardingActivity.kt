package com.lolaspeak.lolaspeak.modules.onboarding.activity

import android.animation.Animator
import android.graphics.Color
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.fragment.app.FragmentActivity
import androidx.media3.exoplayer.upstream.CmcdData
import com.airbnb.lottie.LottieAnimationView
import com.bumptech.glide.Glide
import com.facebook.share.internal.ShareConstants
import com.google.android.gms.measurement.api.AppMeasurementSdk
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityOnboardingBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.onboarding.OnboardingConfigurator
import com.lolaspeak.lolaspeak.modules.onboarding.interactor.OnboardingInteractorInput
import com.lolaspeak.lolaspeak.modules.onboarding.router.OnboardingRouterInput
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState
import com.lolaspeak.lolaspeak.modules.practice.services.SubtitlesService
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.PermissionsResult
import io.sentry.profilemeasurements.ProfileMeasurement
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.jvm.internal.Ref
class OnboardingActivity {
    private var k: ,
    private var binding: ActivityOnboardingBinding
    private var congratulateSound: MediaPlayer
    private var interactor: OnboardingInteractorInput
    private var mediaPlayer: MediaPlayer
    private var progressUpdateRunnable: Runnable
    private var router: OnboardingRouterInput
    private var speakAnimate: Boolean
    private var progressUpdateHandler: Handler
    private val progressUpdateInterval: Int
    private var lastText: String
    private var mv: 3,
    private var iArr: Array<Int>
    fun onError(mediaPlayer: MediaPlayer, i: Int, i1: Int): Boolean {
        return false
    }
    fun onInfo(mediaPlayer: MediaPlayer, i: Int, i1: Int): Boolean {
        return false
    }
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityOnboardingBinding = ActivityOnboardingBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val onboardingInteractorInput: OnboardingInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        OnboardingConfigurator.INSTANCE.configure(this)
        configureView()
        progressUpdateRunnable = Runnable() {             override // java.lang.Runnable
        void run() {
        OnboardingActivity.onCreate$lambda$0(OnboardingActivity.this)
        }
        val onboardingInteractorInput2: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        onboardingInteractorInput = onboardingInteractorInput2
        onboardingInteractorInput.initialize()
    }
    private var onboardingInteractorInput: OnboardingInteractorInput
    private var activityOnboardingBinding: ActivityOnboardingBinding
    private var activityOnboardingBinding2: ActivityOnboardingBinding
    private var currentPosition: Int
    private var activityOnboardingBinding3: ActivityOnboardingBinding
    private var handler: Handler
    private var runnable: Runnable
    fun configure(interactor: OnboardingInteractorInput, router: OnboardingRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        val activityOnboardingBinding2: ActivityOnboardingBinding = null
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityOnboardingBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = OnboardingActivity.configureView$lambda$0(OnboardingActivity.this, view, windowInsetsCompat)
        return configureView$lambda$0
        })
        progressUpdateHandler = Handler(Looper.getMainLooper())
        val activityOnboardingBinding3: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityOnboardingBinding2 = activityOnboardingBinding3
        activityOnboardingBinding2.rewindForward.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OnboardingActivity.configureView$lambda$1$0(OnboardingActivity.this, view)
        })
        activityOnboardingBinding2.pressToSpeakWizardText.setText(getResources().getString(R.string.wizard_practice_press_and_speak, "Let’s go!"))
        activityOnboardingBinding2.videoView.setOnErrorListener(this)
        activityOnboardingBinding2.videoView.setOnPreparedListener(this)
        activityOnboardingBinding2.videoView.setOnCompletionListener(this)
        activityOnboardingBinding2.videoView.setOnInfoListener(this)
        activityOnboardingBinding2.mic.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OnboardingActivity.configureView$lambda$1$1(OnboardingActivity.this, view)
        })
        activityOnboardingBinding2.videoView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OnboardingActivity.configureView$lambda$1$2(ActivityOnboardingBinding.this, this, view)
        })
        activityOnboardingBinding2.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        OnboardingActivity.configureView$lambda$1$3(OnboardingActivity.this, view)
        })
        activityOnboardingBinding2.micAnimation.setAnimation("DancingDots.json")
        activityOnboardingBinding2.micAnimation.setRepeatMode(1)
        activityOnboardingBinding2.micAnimation.setRepeatCount(-1)
        activityOnboardingBinding2.micAnimation.addAnimatorListener(Animator.AnimatorListener() {             override // android.animation.Animator.AnimatorListener
        void onAnimationCancel(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationEnd(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationStart(Animator animator) {
        override // android.animation.Animator.AnimatorListener
        void onAnimationRepeat(Animator animator) {
        boolean z
        z = OnboardingActivity.speakAnimate
        if (z) {
        activityOnboardingBinding2.micAnimation.setAnimation("Amplitude.json")
        } else {
        activityOnboardingBinding2.micAnimation.setAnimation("DancingDots.json")
        activityOnboardingBinding2.micAnimation.playAnimation()
        })
        activityOnboardingBinding2.micAnimation.playAnimation()
        Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.fire_animation)).into(activityOnboardingBinding2.fire)
        setupBackPressedHandler()
    }
    private var insets2: Insets
    private var activityOnboardingBinding: ActivityOnboardingBinding
    private var activityOnboardingBinding2: ActivityOnboardingBinding
    private var closeButton: ImageButton
    private var imageButton: ImageButton
    private var layoutParams: LayoutParams
    private var marginLayoutParams: MarginLayoutParams
    private var onboardingActivity2: OnboardingActivity
    private var activityOnboardingBinding3: ActivityOnboardingBinding
    private var rewindForward: ImageButton
    private var imageButton2: ImageButton
    private var layoutParams2: LayoutParams
    private var marginLayoutParams2: MarginLayoutParams
    private var activityOnboardingBinding4: ActivityOnboardingBinding
    private var pressToSpeakWizardAnimation: LottieAnimationView
    private var lottieAnimationView: LottieAnimationView
    private var layoutParams3: LayoutParams
    private var marginLayoutParams3: MarginLayoutParams
    private var insets: return
    private var onboardingInteractorInput: OnboardingInteractorInput
    private var onboardingInteractorInput: OnboardingInteractorInput
    private var onboardingInteractorInput: OnboardingInteractorInput
    private var onboardingInteractorInput2: OnboardingInteractorInput
    private var onboardingInteractorInput3: OnboardingInteractorInput
    private var onboardingInteractorInput: OnboardingInteractorInput
    fun setupBackPressedHandler(): Unit {
        getOnBackPressedDispatcher().addCallback(this, OnBackPressedCallback() {             override // androidx.activity.OnBackPressedCallback
        void handleOnBackPressed() {
        })
    }
    fun play(): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        val activityOnboardingBinding2: ActivityOnboardingBinding = null
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        if (activityOnboardingBinding.videoView.isPlaying()) {
        return
        val activityOnboardingBinding3: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityOnboardingBinding2 = activityOnboardingBinding3
        activityOnboardingBinding2.videoView.start()
        val handler: Handler = progressUpdateHandler
        val runnable: Runnable = progressUpdateRunnable
        Intrinsics.checkNotNull(runnable)
        handler.post(runnable)
    }
    fun pause(): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        val activityOnboardingBinding2: ActivityOnboardingBinding = null
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        if (activityOnboardingBinding.videoView.isPlaying()) {
        val activityOnboardingBinding3: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityOnboardingBinding2 = activityOnboardingBinding3
        activityOnboardingBinding2.videoView.pause()
        val handler: Handler = progressUpdateHandler
        val runnable: Runnable = progressUpdateRunnable
        Intrinsics.checkNotNull(runnable)
        handler.removeCallbacks(runnable)
    }
    fun onCompletion(mediaPlayer: MediaPlayer): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        val activityOnboardingBinding2: ActivityOnboardingBinding = null
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.videoView.pause()
        val handler: Handler = progressUpdateHandler
        val runnable: Runnable = progressUpdateRunnable
        Intrinsics.checkNotNull(runnable)
        handler.removeCallbacks(runnable)
        val onboardingInteractorInput: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        onboardingInteractorInput = null
        onboardingInteractorInput.setVideoCompleted()
        val activityOnboardingBinding3: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityOnboardingBinding2 = activityOnboardingBinding3
        activityOnboardingBinding2.loader.setVisibility(0)
    }
    fun onPrepared(mediaPlayer: MediaPlayer): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        val onboardingInteractorInput: OnboardingInteractorInput = null
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        val videoWidth: Float = (mediaPlayer.getVideoWidth() / mediaPlayer.getVideoHeight()) / (activityOnboardingBinding.videoView.getWidth() / activityOnboardingBinding.videoView.getHeight())
        if (videoWidth >= 1.0f) {
        activityOnboardingBinding.videoView.setScaleX(videoWidth)
        } else {
        activityOnboardingBinding.videoView.setScaleY(1.0f / videoWidth)
        mediaPlayer = mediaPlayer
        val onboardingInteractorInput2: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        onboardingInteractorInput = onboardingInteractorInput2
        onboardingInteractorInput.requestPlay()
        activityOnboardingBinding.loader.setVisibility(8)
        mediaPlayer.setOnSeekCompleteListener(MediaPlayer.OnSeekCompleteListener() {             override // android.media.MediaPlayer.OnSeekCompleteListener
        void onSeekComplete(MediaPlayer mediaPlayer2) {
        OnboardingActivity.onPrepared$lambda$0$0(OnboardingActivity.this, mediaPlayer2)
        })
        activityOnboardingBinding.rewindForward.setVisibility(0)
    }
    private var onboardingInteractorInput: OnboardingInteractorInput
    fun displayVideo(rawId: Int): Unit {
        val str: String = "android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + rawId
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.videoView.setVideoURI(Uri.parse(str))
    }
    fun displayVideo(uri: Uri): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.videoView.setVideoURI(uri)
    }
    fun displayCurrentProgress(percents: Int): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.progressHorizontal.setProgress(percents)
    }
    fun congratulate(): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        val activityOnboardingBinding2: ActivityOnboardingBinding = null
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.fire.setVisibility(0)
        val activityOnboardingBinding3: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityOnboardingBinding2 = activityOnboardingBinding3
        val fire: ImageView = activityOnboardingBinding2.fire
        Intrinsics.checkNotNullExpressionValue(fire, "fire")
        ViewExtKt.performHapticFeedback(fire)
        if (congratulateSound == null) {
        congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        val mediaPlayer: MediaPlayer = congratulateSound
        if (mediaPlayer != null) {
        mediaPlayer.start()
        val mediaPlayer2: MediaPlayer = congratulateSound
        if (mediaPlayer2 != null) {
        mediaPlayer2.setOnCompletionListener(MediaPlayer.OnCompletionListener() {                 override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer3) {
        OnboardingActivity.congratulate$lambda$0(OnboardingActivity.this, mediaPlayer3)
        })
    }
    private var activityOnboardingBinding: ActivityOnboardingBinding
    fun hideRewindForwardButton(): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.rewindForward.setVisibility(4)
    }
    fun displayFirstLaunchScreen(): Unit {
        val onboardingRouterInput: OnboardingRouterInput = router
        if (onboardingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        onboardingRouterInput = null
        onboardingRouterInput.openFirstLaunchScreen()
    }
    fun displayPermissionsRequest(): Unit {
        if (ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") != 0) {
        ActivityCompat.requestPermissions(this, String[]{"android.permission.RECORD_AUDIO"}, 1)
        return
        val onboardingInteractorInput: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        onboardingInteractorInput = null
        onboardingInteractorInput.requestPlay()
    }
    fun displayPressToSpeakTooltip(visible: Boolean): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        if (visible) {
        val pressToSpeakWizard: ConstraintLayout = activityOnboardingBinding.pressToSpeakWizard
        Intrinsics.checkNotNullExpressionValue(pressToSpeakWizard, "pressToSpeakWizard")
        ViewExtKt.visible$default(pressToSpeakWizard, false, 0L, 3, null)
        activityOnboardingBinding.pressToSpeakWizardAnimation.setAnimation("PressButtonArrow.json")
        activityOnboardingBinding.recognitionProgressContainer.setElevation(10.0f)
        activityOnboardingBinding.subtitle.setElevation(10.0f)
        activityOnboardingBinding.pressToSpeakWizard.postDelayed(Runnable() {                 override // java.lang.Runnable
        void run() {
        OnboardingActivity.displayPressToSpeakTooltip$lambda$0$0(ActivityOnboardingBinding.this)
        }, 200L)
        return
        val pressToSpeakWizard2: ConstraintLayout = activityOnboardingBinding.pressToSpeakWizard
        Intrinsics.checkNotNullExpressionValue(pressToSpeakWizard2, "pressToSpeakWizard")
        ViewExtKt.gone$default(pressToSpeakWizard2, false, 0L, 3, null)
        activityOnboardingBinding.pressToSpeakWizard.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        OnboardingActivity.displayPressToSpeakTooltip$lambda$0$1(ActivityOnboardingBinding.this)
        }, 200L)
    }
    fun getVideoFilePath(name: Int): String {
        FileOutputStream fileOutputStream
        Throwable th
        InputStream inputStream
        val inputStream2: InputStream = null
        try {
        val externalCacheDir: File = getExternalCacheDir()
        Intrinsics.checkNotNull(externalCacheDir)
        val str: String = externalCacheDir.getAbsolutePath() + "/review-onboard.mp4"
        inputStream = getResources().openRawResource(name)
        try {
        fileOutputStream = FileOutputStream(str)
        try {
        val bArr: Array<Byte> = byte[1024]
        val intRef: IntRef = Ref.IntRef()
        while (true) {
        val read: Int = inputStream.read(bArr)
        intRef.element = read
        if (read <= 0) {
        break
        fileOutputStream.write(bArr, 0, intRef.element)
        if (inputStream != null) {
        try {
        inputStream.close()
        } catch (IOException unused) {
        try {
        fileOutputStream.close()
        } catch (IOException unused2) {
        return str
        } catch (Exception unused3) {
        inputStream2 = inputStream
        if (inputStream2 != null) {
        try {
        inputStream2.close()
        } catch (IOException unused4) {
        if (fileOutputStream != null) {
        try {
        fileOutputStream.close()
        return ""
        } catch (IOException unused5) {
        return ""
        return ""
        } catch (Throwable th2) {
        th = th2
        if (inputStream != null) {
        try {
        inputStream.close()
        } catch (IOException unused6) {
        if (fileOutputStream != null) {
        try {
        fileOutputStream.close()
        throw th
        } catch (IOException unused7) {
        throw th
        throw th
        } catch (Exception unused8) {
        fileOutputStream = null
        } catch (Throwable th3) {
        th = th3
        fileOutputStream = null
        } catch (Exception unused9) {
        fileOutputStream = null
        } catch (Throwable th4) {
        fileOutputStream = null
        th = th4
        inputStream = null
    }
    fun displaySubtitles(subtitles: Subtitles): Unit {
        val original: String = subtitles.original
        Intrinsics.checkNotNullExpressionValue(original, "original")
        lastText = original
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.subtitle.setText(subtitles.original)
        val original2: String = subtitles.original
        Intrinsics.checkNotNullExpressionValue(original2, "original")
        if (original2.length() == 0) {
        activityOnboardingBinding.subtitle.setVisibility(8)
        return
        if (subtitles.isInteractive) {
        activityOnboardingBinding.subtitle.setBackgroundResource(R.drawable.subtitles_background_white)
        activityOnboardingBinding.subtitle.setTextColor(Color.parseColor("#121212"))
        } else {
        activityOnboardingBinding.subtitle.setBackgroundResource(R.drawable.subtitles_background_black)
        activityOnboardingBinding.subtitle.setTextColor(-1)
        activityOnboardingBinding.subtitle.setVisibility(0)
    }
    fun displayCurrentState(state: PracticeState): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        val i: Int = WhenMappings.$EnumSwitchMapping$0[state.ordinal()]
        if (i == 1) {
        activityOnboardingBinding.arcProgress.setVisibility(8)
        activityOnboardingBinding.micAnimationContainer.setVisibility(8)
        activityOnboardingBinding.mic.setVisibility(8)
        play()
        return
        if (i == 2) {
        activityOnboardingBinding.arcProgress.setVisibility(8)
        activityOnboardingBinding.micAnimationContainer.setVisibility(8)
        activityOnboardingBinding.mic.setVisibility(0)
        pause()
        return
        if (i == 3) {
        activityOnboardingBinding.arcProgress.setVisibility(0)
        activityOnboardingBinding.micAnimationContainer.setVisibility(0)
        activityOnboardingBinding.mic.setVisibility(8)
        play()
        return
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        activityOnboardingBinding.arcProgress.setVisibility(8)
        activityOnboardingBinding.micAnimationContainer.setVisibility(8)
        activityOnboardingBinding.mic.setVisibility(8)
        pause()
    }
    fun displaySegmentProgress(percent: Float): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.arcProgress.setProgress(percent)
    }
    fun seekVideoTo(milliseconds: Int): Unit {
        try {
        val mediaPlayer: MediaPlayer = mediaPlayer
        if (mediaPlayer != null) {
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.seekTo(milliseconds, 3)
        return
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.videoView.seekTo(milliseconds)
        } catch (Exception unused) {
    }
    fun displayRecognitionPhrase(indices: List<WordIndex>): Unit {
        val spannableString: SpannableString = SpannableString(lastText)
        for (WordIndex wordIndex : indices) {
        if (wordIndex.getEnd() > lastText.length()) {
        return
        } else {
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(this, R.color.m_green)), wordIndex.getStart(), wordIndex.getEnd(), 33)
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.subtitle.setText(spannableString, TextView.BufferType.SPANNABLE)
    }
    fun displaySpeakAnimation(active: Boolean): Unit {
        speakAnimate = active
    }
    fun mute(): Unit {
        val mediaPlayer: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.setVolume(0.0f, 0.0f)
    }
    fun unMute(): Unit {
        val mediaPlayer: MediaPlayer = mediaPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.setVolume(1.0f, 1.0f)
    }
    fun stop(): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        val activityOnboardingBinding2: ActivityOnboardingBinding = null
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        activityOnboardingBinding.closeButton.setEnabled(false)
        val activityOnboardingBinding3: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityOnboardingBinding2 = activityOnboardingBinding3
        activityOnboardingBinding2.videoView.pause()
        val handler: Handler = progressUpdateHandler
        val runnable: Runnable = progressUpdateRunnable
        Intrinsics.checkNotNull(runnable)
        handler.removeCallbacks(runnable)
    }
    fun toggleWatchingReviewLabel(visible: Boolean): Unit {
        val activityOnboardingBinding: ActivityOnboardingBinding = binding
        if (activityOnboardingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityOnboardingBinding = null
        val watchingReviewLabel: TextView = activityOnboardingBinding.watchingReviewLabel
        Intrinsics.checkNotNullExpressionValue(watchingReviewLabel, "watchingReviewLabel")
        watchingReviewLabel.setVisibility(visible ? 0 : 8)
    }
    fun onRequestPermissionsResult(requestCode: Int, permissions: Array<String>, grantResults: Array<Int>): Unit {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode != 1) {
        return
        val length: Int = permissions.length
        val i: Int = 0
        while (true) {
        val onboardingInteractorInput: OnboardingInteractorInput = null
        if (i < length) {
        if (grantResults[i] != 0) {
        val onboardingInteractorInput2: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        onboardingInteractorInput2 = null
        onboardingInteractorInput2.trackMicrophonePermissionsResult(PermissionsResult.DENIED)
        val onboardingInteractorInput3: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        onboardingInteractorInput = onboardingInteractorInput3
        onboardingInteractorInput.requestClose()
        return
        i++
        } else {
        val onboardingInteractorInput4: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        onboardingInteractorInput4 = null
        onboardingInteractorInput4.trackMicrophonePermissionsResult(PermissionsResult.GRANTED)
        val onboardingInteractorInput5: OnboardingInteractorInput = interactor
        if (onboardingInteractorInput5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        onboardingInteractorInput = onboardingInteractorInput5
        onboardingInteractorInput.requestPlay()
        return
    }
}
