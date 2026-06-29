package com.lolaspeak.lolaspeak.modules.studybuddy.activity

import android.animation.ObjectAnimator
import android.content.DialogInterface
import android.content.Intent
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Property
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.FrameLayout
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.Player
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.AmplitudeAudioProcessor
import com.lolaspeak.lolaspeak.components.CustomAudioRenderersFactory
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityStudyBuddyBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.studybuddy.StudyBuddyConfigurator
import com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep
import com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.permissionx.guolindev.request.ExplainScope
import java.io.Serializable
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class StudyBuddyActivity : LocalizedActivity implements StudyBuddyActivityInput {
    private var d2: ,
    private var k: ,
    private var interactor: StudyBuddyInteractorInput
    private val rewardResultLauncher: ActivityResultLauncher<Intent>
    private var router: StudyBuddyRouterInput
    private var shortSoundsPlayer: ExoPlayer
    private var starImageAnimator: ObjectAnimator
    private var tasksPlayer: ExoPlayer
    private var tasksPlayerCompletionCallback: Listener
    private val wordsCollectionSelectorLauncher: ActivityResultLauncher<Intent>
    private var amplitudeProcessor: AmplitudeAudioProcessor
    private val uiHandler: Handler
    private val updateAmplitudeRunnable: StudyBuddyActivity$updateAmplitudeRunnable$1
    fun StudyBuddyActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        StudyBuddyActivity.rewardResultLauncher$lambda$0(StudyBuddyActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        rewardResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        StudyBuddyActivity.wordsCollectionSelectorLauncher$lambda$0(StudyBuddyActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        wordsCollectionSelectorLauncher = registerForActivityResult2
    }
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var data: Intent
    private var booleanExtra: Boolean
    private var data2: Intent
    private var booleanExtra2: Boolean
    private var studyBuddyInteractorInput2: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput3: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput4: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput5: StudyBuddyInteractorInput
    private var data: Intent
    private var intExtra: Int
    private var data2: Intent
    private var serializableExtra: Serializable
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var wordsCollectionKind: WordsCollectionKind
    private var studyBuddyInteractorInput2: StudyBuddyInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityStudyBuddyBinding = ActivityStudyBuddyBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val studyBuddyInteractorInput: StudyBuddyInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        getWindow().addFlags(128)
        StudyBuddyConfigurator.INSTANCE.configure(this)
        configureView()
        val studyBuddyInteractorInput2: StudyBuddyInteractorInput = interactor
        if (studyBuddyInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        studyBuddyInteractorInput = studyBuddyInteractorInput2
        studyBuddyInteractorInput.requestPermissions()
    }
    fun configure(interactor: StudyBuddyInteractorInput, router: StudyBuddyRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        val activityStudyBuddyBinding2: ActivityStudyBuddyBinding = null
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val studyBuddyActivity: StudyBuddyActivity = this
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null)
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null)
        val activityStudyBuddyBinding3: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding3 = null
        activityStudyBuddyBinding3.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default)
        val activityStudyBuddyBinding4: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding4 = null
        activityStudyBuddyBinding4.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default)
        val activityStudyBuddyBinding5: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyBinding2 = activityStudyBuddyBinding5
        activityStudyBuddyBinding2.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default)
        activityStudyBuddyBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$0(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.issueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$1(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.pauseButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$2(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.resumeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$3(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.showHintButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$4(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.playHintButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$5(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.favoritesButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null))
        activityStudyBuddyBinding.favoritesButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$6(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.mistakeButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null))
        activityStudyBuddyBinding.mistakeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$7(StudyBuddyActivity.this, view)
        })
        activityStudyBuddyBinding.skipButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        StudyBuddyActivity.configureView$lambda$0$8(StudyBuddyActivity.this, view)
        })
        initializeTasksPlayer()
        initializeShortSoundsPlayer()
    }
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput2: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput3: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput2: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput3: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    fun initializeTasksPlayer(): Unit {
        val studyBuddyActivity: StudyBuddyActivity = this
        val build: ExoPlayer = ExoPlayer.Builder(studyBuddyActivity).setRenderersFactory(CustomAudioRenderersFactory(studyBuddyActivity, AudioProcessor[]{amplitudeProcessor})).build()
        Intrinsics.checkNotNullExpressionValue(build, "build(...)")
        tasksPlayer = build
        if (build == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        build = null
        build.addListener(Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onIsPlayingChanged(boolean isPlaying) {
        Handler handler
        StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$1
        ActivityStudyBuddyBinding activityStudyBuddyBinding
        Handler handler2
        StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$12
        StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$13
        ActivityStudyBuddyBinding activityStudyBuddyBinding2
        val activityStudyBuddyBinding3: ActivityStudyBuddyBinding = null
        if (isPlaying) {
        handler2 = StudyBuddyActivity.uiHandler
        studyBuddyActivity$updateAmplitudeRunnable$12 = StudyBuddyActivity.updateAmplitudeRunnable
        handler2.removeCallbacks(studyBuddyActivity$updateAmplitudeRunnable$12)
        studyBuddyActivity$updateAmplitudeRunnable$13 = StudyBuddyActivity.updateAmplitudeRunnable
        studyBuddyActivity$updateAmplitudeRunnable$13.run()
        activityStudyBuddyBinding2 = StudyBuddyActivity.binding
        if (activityStudyBuddyBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyBinding3 = activityStudyBuddyBinding2
        activityStudyBuddyBinding3.taskAmplitudeView.startAnimation()
        return
        handler = StudyBuddyActivity.uiHandler
        studyBuddyActivity$updateAmplitudeRunnable$1 = StudyBuddyActivity.updateAmplitudeRunnable
        handler.removeCallbacks(studyBuddyActivity$updateAmplitudeRunnable$1)
        activityStudyBuddyBinding = StudyBuddyActivity.binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyBinding3 = activityStudyBuddyBinding
        activityStudyBuddyBinding3.taskAmplitudeView.stopAnimation()
        override // androidx.media3.common.Player.Listener
        void onPlaybackStateChanged(int playbackState) {
        Handler handler
        StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$1
        ActivityStudyBuddyBinding activityStudyBuddyBinding
        if (playbackState == 1 || playbackState == 4) {
        handler = StudyBuddyActivity.uiHandler
        studyBuddyActivity$updateAmplitudeRunnable$1 = StudyBuddyActivity.updateAmplitudeRunnable
        handler.removeCallbacks(studyBuddyActivity$updateAmplitudeRunnable$1)
        activityStudyBuddyBinding = StudyBuddyActivity.binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        activityStudyBuddyBinding.taskAmplitudeView.stopAnimation()
        })
    }
    fun playTaskSound(mediaUri: String, onComplete: Function0<Unit>): Unit {
        if (tasksPlayer == null) {
        initializeTasksPlayer()
        val fromUri: MediaItem = MediaItem.fromUri(mediaUri)
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val listener: Listener = tasksPlayerCompletionCallback
        val exoPlayer: ExoPlayer = null
        if (listener != null) {
        val exoPlayer2: ExoPlayer = tasksPlayer
        if (exoPlayer2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer2 = null
        exoPlayer2.removeListener(listener)
        val listener2: Listener = Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onPlaybackStateChanged(int playbackState) {
        ExoPlayer exoPlayer3
        if (playbackState == 4) {
        exoPlayer3 = StudyBuddyActivity.tasksPlayer
        if (exoPlayer3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer3 = null
        exoPlayer3.removeListener(this)
        val function0: Function0<Unit> = onComplete
        if (function0 != null) {
        function0.invoke()
        }
        val exoPlayer3: ExoPlayer = tasksPlayer
        if (exoPlayer3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer3 = null
        val listener3: Listener = listener2
        exoPlayer3.addListener(listener3)
        tasksPlayerCompletionCallback = listener3
        val exoPlayer4: ExoPlayer = tasksPlayer
        if (exoPlayer4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer4 = null
        exoPlayer4.setMediaItem(fromUri)
        val exoPlayer5: ExoPlayer = tasksPlayer
        if (exoPlayer5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer5 = null
        exoPlayer5.prepare()
        val exoPlayer6: ExoPlayer = tasksPlayer
        if (exoPlayer6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        } else {
        exoPlayer = exoPlayer6
        exoPlayer.setPlayWhenReady(true)
    }
    fun initializeShortSoundsPlayer(): Unit {
        val build: ExoPlayer = ExoPlayer.Builder(this).build()
        Intrinsics.checkNotNullExpressionValue(build, "build(...)")
        shortSoundsPlayer = build
    }
    fun playShortSound(soundRes: Int, onComplete: Function0<Unit>): Unit {
        if (shortSoundsPlayer == null) {
        initializeShortSoundsPlayer()
        val fromUri: MediaItem = MediaItem.fromUri(Uri.Builder().scheme("android.resource").path(String.valueOf(soundRes)).build())
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = shortSoundsPlayer
        val exoPlayer2: ExoPlayer = null
        if (exoPlayer == null) {
        Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer")
        exoPlayer = null
        exoPlayer.addListener(Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onPlaybackStateChanged(int playbackState) {
        ExoPlayer exoPlayer3
        if (playbackState == 4) {
        exoPlayer3 = StudyBuddyActivity.shortSoundsPlayer
        if (exoPlayer3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer")
        exoPlayer3 = null
        exoPlayer3.removeListener(this)
        val function0: Function0<Unit> = onComplete
        if (function0 != null) {
        function0.invoke()
        })
        val exoPlayer3: ExoPlayer = shortSoundsPlayer
        if (exoPlayer3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer")
        exoPlayer3 = null
        exoPlayer3.setMediaItem(fromUri)
        val exoPlayer4: ExoPlayer = shortSoundsPlayer
        if (exoPlayer4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer")
        exoPlayer4 = null
        exoPlayer4.prepare()
        val exoPlayer5: ExoPlayer = shortSoundsPlayer
        if (exoPlayer5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer")
        } else {
        exoPlayer2 = exoPlayer5
        exoPlayer2.play()
    }
    fun onStart(): Unit {
        super.onStart()
        val exoPlayer: ExoPlayer = tasksPlayer
        if (exoPlayer != null) {
        if (exoPlayer == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer = null
        if (exoPlayer.isPlaying()) {
        uiHandler.removeCallbacks(updateAmplitudeRunnable)
        uiHandler.post(updateAmplitudeRunnable)
    }
    fun onResume(): Unit {
        super.onResume()
        if (ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") == 0) {
        val studyBuddyInteractorInput: StudyBuddyInteractorInput = interactor
        if (studyBuddyInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        studyBuddyInteractorInput = null
        studyBuddyInteractorInput.initializeAudioRecorder()
    }
    fun onPause(): Unit {
        super.onPause()
        if (isFinishing()) {
        return
        val studyBuddyInteractorInput: StudyBuddyInteractorInput = interactor
        val studyBuddyInteractorInput2: StudyBuddyInteractorInput = null
        if (studyBuddyInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        studyBuddyInteractorInput = null
        studyBuddyInteractorInput.requestPause()
        val studyBuddyInteractorInput3: StudyBuddyInteractorInput = interactor
        if (studyBuddyInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        studyBuddyInteractorInput2 = studyBuddyInteractorInput3
        studyBuddyInteractorInput2.releaseAudioRecorder()
    }
    fun onStop(): Unit {
        super.onStop()
        uiHandler.removeCallbacks(updateAmplitudeRunnable)
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        stopWaitingAnimation()
        uiHandler.removeCallbacks(updateAmplitudeRunnable)
        val exoPlayer: ExoPlayer = tasksPlayer
        val studyBuddyInteractorInput: StudyBuddyInteractorInput = null
        if (exoPlayer != null) {
        if (exoPlayer == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer = null
        exoPlayer.release()
        val exoPlayer2: ExoPlayer = shortSoundsPlayer
        if (exoPlayer2 != null) {
        if (exoPlayer2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer")
        exoPlayer2 = null
        exoPlayer2.release()
        val studyBuddyInteractorInput2: StudyBuddyInteractorInput = interactor
        if (studyBuddyInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        studyBuddyInteractorInput2 = null
        studyBuddyInteractorInput2.releaseAudioRecorder()
        val studyBuddyInteractorInput3: StudyBuddyInteractorInput = interactor
        if (studyBuddyInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        studyBuddyInteractorInput = studyBuddyInteractorInput3
        studyBuddyInteractorInput.releaseSimpleRecognizer()
    }
    fun close(): Unit {
        val studyBuddyRouterInput: StudyBuddyRouterInput = router
        if (studyBuddyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRouterInput = null
        studyBuddyRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val loader: FrameLayout = activityStudyBuddyBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayPermissionRequest(): Unit {
        checkPermission("android.permission.RECORD_AUDIO", Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayPermissionRequest$lambda$0
        displayPermissionRequest$lambda$0 = StudyBuddyActivity.displayPermissionRequest$lambda$0(StudyBuddyActivity.this, ((Boolean) obj).booleanValue())
        return displayPermissionRequest$lambda$0
        })
    }
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    fun displayPermissionCheckSuccess(): Unit {
        val studyBuddyInteractorInput: StudyBuddyInteractorInput = interactor
        if (studyBuddyInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        studyBuddyInteractorInput = null
        studyBuddyInteractorInput.checkMediaVolume(ContextExtKt.isMediaVolumeMuted(this))
    }
    fun displayMediaVolumeMutedAlert(): Unit {
        AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_study_buddy_sound_off_title).setMessage(R.string.screen_study_buddy_sound_off_message).setCancelable(true).setPositiveButton(R.string.common_ok, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        StudyBuddyActivity.displayMediaVolumeMutedAlert$lambda$0(StudyBuddyActivity.this, dialogInterface, i)
        }).setOnCancelListener(DialogInterface.OnCancelListener() {             override // android.content.DialogInterface.OnCancelListener
        void onCancel(DialogInterface dialogInterface) {
        StudyBuddyActivity.displayMediaVolumeMutedAlert$lambda$1(StudyBuddyActivity.this, dialogInterface)
        }).create().show()
    }
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    fun displayMessageStep(step: StudyBuddyMessageStep): Unit {
        resetUiVisibility()
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        val activityStudyBuddyBinding2: ActivityStudyBuddyBinding = null
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val messageTextView: TextView = activityStudyBuddyBinding.messageTextView
        Intrinsics.checkNotNullExpressionValue(messageTextView, "messageTextView")
        messageTextView.setVisibility(0)
        val activityStudyBuddyBinding3: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding3 = null
        val segmentedProgressBar: SegmentedProgressBar = activityStudyBuddyBinding3.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        segmentedProgressBar.setVisibility(8)
        val activityStudyBuddyBinding4: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyBinding2 = activityStudyBuddyBinding4
        val messageTextView2: TextView = activityStudyBuddyBinding2.messageTextView
        Intrinsics.checkNotNullExpressionValue(messageTextView2, "messageTextView")
        displayStep(messageTextView2, step.getText(), step.getAudio(), step.getProgress(), false)
    }
    fun displayWordStep(step: StudyBuddyWordStep, isRepeatAfterMistake: Boolean): Unit {
        resetUiVisibility()
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        val activityStudyBuddyBinding2: ActivityStudyBuddyBinding = null
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val showHintButton: ImageButton = activityStudyBuddyBinding.showHintButton
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton")
        showHintButton.setVisibility(0)
        val activityStudyBuddyBinding3: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding3 = null
        val segmentedProgressBar: SegmentedProgressBar = activityStudyBuddyBinding3.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        segmentedProgressBar.setVisibility(0)
        val activityStudyBuddyBinding4: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyBinding2 = activityStudyBuddyBinding4
        val taskTextView: TextView = activityStudyBuddyBinding2.taskTextView
        Intrinsics.checkNotNullExpressionValue(taskTextView, "taskTextView")
        displayStep(taskTextView, step.getWord().getLocalized().getText(), step.getWord().getLocalized().getVoiceOver(), step.getProgress(), isRepeatAfterMistake)
    }
    fun displayPhraseStep(step: StudyBuddyPhraseStep, isRepeatAfterMistake: Boolean): Unit {
        resetUiVisibility()
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        val activityStudyBuddyBinding2: ActivityStudyBuddyBinding = null
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val showHintButton: ImageButton = activityStudyBuddyBinding.showHintButton
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton")
        showHintButton.setVisibility(0)
        val activityStudyBuddyBinding3: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding3 = null
        val segmentedProgressBar: SegmentedProgressBar = activityStudyBuddyBinding3.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        segmentedProgressBar.setVisibility(0)
        val activityStudyBuddyBinding4: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyBinding2 = activityStudyBuddyBinding4
        val taskTextView: TextView = activityStudyBuddyBinding2.taskTextView
        Intrinsics.checkNotNullExpressionValue(taskTextView, "taskTextView")
        displayStep(taskTextView, step.getPhrase().getLocalized().getText(), step.getPhrase().getLocalized().getVoiceOver(), step.getProgress(), isRepeatAfterMistake)
    }
    fun displayStep(targetTextView: TextView, text: String, audio: String, progress: Int, isRepeatAfterMistake: Boolean): Unit {
        targetTextView.setMaxLines(StringExtKt.getWordsCount(text))
        targetTextView.setText(text)
        targetTextView.setVisibility(0)
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        val studyBuddyInteractorInput: StudyBuddyInteractorInput = null
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        activityStudyBuddyBinding.segmentedProgressBar.setProgress(progress)
        if (isRepeatAfterMistake) {
        val studyBuddyInteractorInput2: StudyBuddyInteractorInput = interactor
        if (studyBuddyInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        studyBuddyInteractorInput = studyBuddyInteractorInput2
        studyBuddyInteractorInput.onAudioPlaybackEnded()
        return
        playTaskSound(audio, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayStep$lambda$0
        displayStep$lambda$0 = StudyBuddyActivity.displayStep$lambda$0(StudyBuddyActivity.this)
        return displayStep$lambda$0
        })
    }
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    fun displayInitialUIState(stepsCount: Int): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        activityStudyBuddyBinding.segmentedProgressBar.initialize(stepsCount, 0)
        activityStudyBuddyBinding.taskTextView.setText("")
        activityStudyBuddyBinding.answerTextView.setText("")
        resetUiVisibility()
    }
    fun displayUserSpeechAmplitude(amplitude: Int): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        activityStudyBuddyBinding.answerAmplitudeView.setAmplitude(amplitude)
    }
    fun displayStartRecording(): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val pauseButton: ImageButton = activityStudyBuddyBinding.pauseButton
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton")
        pauseButton.setVisibility(0)
        val resumeButton: ImageButton = activityStudyBuddyBinding.resumeButton
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton")
        resumeButton.setVisibility(8)
        val micView: ImageView = activityStudyBuddyBinding.micView
        Intrinsics.checkNotNullExpressionValue(micView, "micView")
        micView.setVisibility(0)
        val micCircleView: View = activityStudyBuddyBinding.micCircleView
        Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView")
        micCircleView.setVisibility(0)
        val micCircleView2: View = activityStudyBuddyBinding.micCircleView
        Intrinsics.checkNotNullExpressionValue(micCircleView2, "micCircleView")
        ViewExtKt.performHapticFeedback(micCircleView2)
        startWaitingAnimation()
    }
    fun displayUserIsSpeaking(speaking: Boolean): Unit {
        if (speaking) {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        val activityStudyBuddyBinding2: ActivityStudyBuddyBinding = null
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val answerAmplitudeView: ScalingAmplitudeCirclesView = activityStudyBuddyBinding.answerAmplitudeView
        Intrinsics.checkNotNullExpressionValue(answerAmplitudeView, "answerAmplitudeView")
        answerAmplitudeView.setVisibility(0)
        val activityStudyBuddyBinding3: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityStudyBuddyBinding2 = activityStudyBuddyBinding3
        val micCircleView: View = activityStudyBuddyBinding2.micCircleView
        Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView")
        micCircleView.setVisibility(8)
        stopWaitingAnimation()
    }
    fun startWaitingAnimation(): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(activityStudyBuddyBinding.micCircleView, (Property<View, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(1500L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        starImageAnimator = ofFloat
    }
    fun stopWaitingAnimation(): Unit {
        val objectAnimator: ObjectAnimator = starImageAnimator
        if (objectAnimator != null) {
        objectAnimator.cancel()
        starImageAnimator = null
    }
    fun displayRecordingAnimation(): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        activityStudyBuddyBinding.answerAmplitudeView.startAnimation()
    }
    fun displayRecordingFinished(): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val micView: ImageView = activityStudyBuddyBinding.micView
        Intrinsics.checkNotNullExpressionValue(micView, "micView")
        micView.setVisibility(8)
        val micCircleView: View = activityStudyBuddyBinding.micCircleView
        Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView")
        micCircleView.setVisibility(8)
        val answerAmplitudeView: ScalingAmplitudeCirclesView = activityStudyBuddyBinding.answerAmplitudeView
        Intrinsics.checkNotNullExpressionValue(answerAmplitudeView, "answerAmplitudeView")
        answerAmplitudeView.setVisibility(8)
        activityStudyBuddyBinding.answerAmplitudeView.stopAnimation()
    }
    fun displayAnswerIsCorrect(recognizedText: String): Unit {
        playShortSound$default(this, R.raw.fire_sound, null, 2, null)
        displayUserAnswer(recognizedText, R.color.warnings_green, R.drawable.ic_green_tick_in_circle_56, false)
    }
    fun displayAnswerIsIncorrect(recognizedText: String, showMistakeButton: Boolean): Unit {
        playShortSound$default(this, R.raw.mistake_sound, null, 2, null)
        displayUserAnswer(recognizedText, R.color.warnings_red, R.drawable.ic_red_cross_in_circle_56, showMistakeButton)
    }
    fun displayUserAnswer(recognizedText: String, colorRes: Int, imageRes: Int, showMistakeButton: Boolean): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(recognizedText))
        activityStudyBuddyBinding.answerTextView.setText(recognizedText)
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, colorRes))
        val answerTextView: TextView = activityStudyBuddyBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView")
        answerTextView.setVisibility(0)
        activityStudyBuddyBinding.resultImage.setImageResource(imageRes)
        val resultImage: ImageView = activityStudyBuddyBinding.resultImage
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage")
        resultImage.setVisibility(0)
        if (showMistakeButton) {
        val mistakeButton: TextView = activityStudyBuddyBinding.mistakeButton
        Intrinsics.checkNotNullExpressionValue(mistakeButton, "mistakeButton")
        mistakeButton.setVisibility(0)
    }
    fun displayCorrectedWordAnswer(step: StudyBuddyWordStep): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val resultImage: ImageView = activityStudyBuddyBinding.resultImage
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage")
        resultImage.setVisibility(8)
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getWord().getWord()))
        activityStudyBuddyBinding.answerTextView.setText(step.getWord().getWord())
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
        playTaskSound(step.getWord().getVoiceOver(), Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayCorrectedWordAnswer$lambda$0$0
        displayCorrectedWordAnswer$lambda$0$0 = StudyBuddyActivity.displayCorrectedWordAnswer$lambda$0$0(StudyBuddyActivity.this)
        return displayCorrectedWordAnswer$lambda$0$0
        })
    }
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    fun displayCorrectedPhraseAnswer(step: StudyBuddyPhraseStep): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val resultImage: ImageView = activityStudyBuddyBinding.resultImage
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage")
        resultImage.setVisibility(8)
        val mistakeButton: TextView = activityStudyBuddyBinding.mistakeButton
        Intrinsics.checkNotNullExpressionValue(mistakeButton, "mistakeButton")
        mistakeButton.setVisibility(8)
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getPhrase().getText()))
        activityStudyBuddyBinding.answerTextView.setText(step.getPhrase().getText())
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
        playTaskSound(step.getPhrase().getAudio(), Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayCorrectedPhraseAnswer$lambda$0$0
        displayCorrectedPhraseAnswer$lambda$0$0 = StudyBuddyActivity.displayCorrectedPhraseAnswer$lambda$0$0(StudyBuddyActivity.this)
        return displayCorrectedPhraseAnswer$lambda$0$0
        })
    }
    private var studyBuddyInteractorInput: StudyBuddyInteractorInput
    fun displayTaskAudioStop(): Unit {
        if (tasksPlayer == null) {
        initializeTasksPlayer()
        val listener: Listener = tasksPlayerCompletionCallback
        val exoPlayer: ExoPlayer = null
        if (listener != null) {
        val exoPlayer2: ExoPlayer = tasksPlayer
        if (exoPlayer2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        exoPlayer2 = null
        exoPlayer2.removeListener(listener)
        tasksPlayerCompletionCallback = null
        val exoPlayer3: ExoPlayer = tasksPlayer
        if (exoPlayer3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer")
        } else {
        exoPlayer = exoPlayer3
        exoPlayer.stop()
    }
    fun displayRewardScreen(resultItems: List<StudyBuddyResultItem>): Unit {
        val studyBuddyRouterInput: StudyBuddyRouterInput = router
        if (studyBuddyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRouterInput = null
        studyBuddyRouterInput.openRewardScreen(rewardResultLauncher, resultItems)
    }
    fun displayMessageStepPause(): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val pauseButton: ImageButton = activityStudyBuddyBinding.pauseButton
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton")
        pauseButton.setVisibility(8)
        val resumeButton: ImageButton = activityStudyBuddyBinding.resumeButton
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton")
        resumeButton.setVisibility(0)
    }
    fun displayWordStepPause(step: StudyBuddyWordStep): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val pauseButton: ImageButton = activityStudyBuddyBinding.pauseButton
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton")
        pauseButton.setVisibility(8)
        val resumeButton: ImageButton = activityStudyBuddyBinding.resumeButton
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton")
        resumeButton.setVisibility(0)
        if (step.getIsAnswered()) {
        val showHintButton: ImageButton = activityStudyBuddyBinding.showHintButton
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton")
        showHintButton.setVisibility(8)
        val resultImage: ImageView = activityStudyBuddyBinding.resultImage
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage")
        resultImage.setVisibility(8)
        val playHintButton: ImageButton = activityStudyBuddyBinding.playHintButton
        Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton")
        playHintButton.setVisibility(0)
        val answerTextView: TextView = activityStudyBuddyBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView")
        answerTextView.setVisibility(0)
        if (step.getFavoritesAvailable()) {
        val favoritesButton: TextView = activityStudyBuddyBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        favoritesButton.setVisibility(0)
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getWord().getWord()))
        activityStudyBuddyBinding.answerTextView.setText(step.getWord().getWord())
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
    }
    fun displayPhraseStepPause(step: StudyBuddyPhraseStep): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val pauseButton: ImageButton = activityStudyBuddyBinding.pauseButton
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton")
        pauseButton.setVisibility(8)
        val resumeButton: ImageButton = activityStudyBuddyBinding.resumeButton
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton")
        resumeButton.setVisibility(0)
        val skipButton: TextView = activityStudyBuddyBinding.skipButton
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton")
        skipButton.setVisibility(0)
        if (step.getIsAnswered() && step.getIsCorrect()) {
        val showHintButton: ImageButton = activityStudyBuddyBinding.showHintButton
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton")
        showHintButton.setVisibility(8)
        val resultImage: ImageView = activityStudyBuddyBinding.resultImage
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage")
        resultImage.setVisibility(8)
        val playHintButton: ImageButton = activityStudyBuddyBinding.playHintButton
        Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton")
        playHintButton.setVisibility(0)
        val favoritesButton: TextView = activityStudyBuddyBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        favoritesButton.setVisibility(0)
        val answerTextView: TextView = activityStudyBuddyBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView")
        answerTextView.setVisibility(0)
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getPhrase().getText()))
        activityStudyBuddyBinding.answerTextView.setText(step.getPhrase().getText())
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
    }
    fun displayHint(hintText: String, favoritesAvailable: Boolean): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val playHintButton: ImageButton = activityStudyBuddyBinding.playHintButton
        Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton")
        playHintButton.setVisibility(0)
        val resultImage: ImageView = activityStudyBuddyBinding.resultImage
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage")
        resultImage.setVisibility(8)
        val showHintButton: ImageButton = activityStudyBuddyBinding.showHintButton
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton")
        showHintButton.setVisibility(8)
        val answerTextView: TextView = activityStudyBuddyBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView")
        answerTextView.setVisibility(0)
        if (favoritesAvailable) {
        val favoritesButton: TextView = activityStudyBuddyBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        favoritesButton.setVisibility(0)
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(hintText))
        activityStudyBuddyBinding.answerTextView.setText(hintText)
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01))
    }
    fun displayHintAudio(hintAudio: String): Unit {
        playTaskSound$default(this, hintAudio, null, 2, null)
    }
    fun displayWordsCollectionSelector(): Unit {
        val studyBuddyRouterInput: StudyBuddyRouterInput = router
        if (studyBuddyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRouterInput = null
        studyBuddyRouterInput.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }
    fun displayFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val studyBuddyRouterInput: StudyBuddyRouterInput = router
        if (studyBuddyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRouterInput = null
        studyBuddyRouterInput.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }
    fun displayMistakeDetails(originalText: String, originalTextEnglish: String, recognizedText: String, correctedText: String, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, incorrectMeaning: Boolean): Unit {
        val studyBuddyRouterInput: StudyBuddyRouterInput = router
        if (studyBuddyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRouterInput = null
        studyBuddyRouterInput.openMistakeDetails(originalText, originalTextEnglish, recognizedText, correctedText, mistakeIndices, improvedIndices, incorrectMeaning)
    }
    fun displayIssueReportModal(wordId: Integer, phraseId: Integer): Unit {
        val studyBuddyRouterInput: StudyBuddyRouterInput = router
        if (studyBuddyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        studyBuddyRouterInput = null
        studyBuddyRouterInput.openIssueReportModal(wordId, phraseId)
    }
    fun displayWordAddedNotification(word: String): Unit {
        val duration: Builder = InnerNotificationBanner.Builder(this, null, 2, null).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)
        val string: String = getString(R.string.words_collections_adding_word_success, Object[]{word})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        duration.title(string).show()
    }
    fun resetUiVisibility(): Unit {
        val activityStudyBuddyBinding: ActivityStudyBuddyBinding = binding
        if (activityStudyBuddyBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityStudyBuddyBinding = null
        val pauseButton: ImageButton = activityStudyBuddyBinding.pauseButton
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton")
        pauseButton.setVisibility(0)
        val taskTextView: TextView = activityStudyBuddyBinding.taskTextView
        Intrinsics.checkNotNullExpressionValue(taskTextView, "taskTextView")
        taskTextView.setVisibility(4)
        val answerTextView: TextView = activityStudyBuddyBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView")
        answerTextView.setVisibility(4)
        val messageTextView: TextView = activityStudyBuddyBinding.messageTextView
        Intrinsics.checkNotNullExpressionValue(messageTextView, "messageTextView")
        messageTextView.setVisibility(8)
        val resultImage: ImageView = activityStudyBuddyBinding.resultImage
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage")
        resultImage.setVisibility(8)
        val mistakeButton: TextView = activityStudyBuddyBinding.mistakeButton
        Intrinsics.checkNotNullExpressionValue(mistakeButton, "mistakeButton")
        mistakeButton.setVisibility(8)
        val favoritesButton: TextView = activityStudyBuddyBinding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        favoritesButton.setVisibility(8)
        val answerAmplitudeView: ScalingAmplitudeCirclesView = activityStudyBuddyBinding.answerAmplitudeView
        Intrinsics.checkNotNullExpressionValue(answerAmplitudeView, "answerAmplitudeView")
        answerAmplitudeView.setVisibility(8)
        val micView: ImageView = activityStudyBuddyBinding.micView
        Intrinsics.checkNotNullExpressionValue(micView, "micView")
        micView.setVisibility(8)
        val micCircleView: View = activityStudyBuddyBinding.micCircleView
        Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView")
        micCircleView.setVisibility(8)
        val resumeButton: ImageButton = activityStudyBuddyBinding.resumeButton
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton")
        resumeButton.setVisibility(8)
        val showHintButton: ImageButton = activityStudyBuddyBinding.showHintButton
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton")
        showHintButton.setVisibility(8)
        val playHintButton: ImageButton = activityStudyBuddyBinding.playHintButton
        Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton")
        playHintButton.setVisibility(8)
        val skipButton: TextView = activityStudyBuddyBinding.skipButton
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton")
        skipButton.setVisibility(8)
    }
    fun checkPermission(permission: String, result: Function1<Boolean, Unit>): Unit {
        try {
        PermissionX.init(this).permissions(permission).onExplainRequestReason(ExplainReasonCallback() {                 override // com.permissionx.guolindev.callback.ExplainReasonCallback
        void onExplainReason(ExplainScope explainScope, List list) {
        StudyBuddyActivity.checkPermission$lambda$0(StudyBuddyActivity.this, explainScope, list)
        }).request(RequestCallback() {                 override // com.permissionx.guolindev.callback.RequestCallback
        void onResult(boolean z, List list, List list2) {
        StudyBuddyActivity.checkPermission$lambda$1(Function1.this, z, list, list2)
        })
        } catch (Exception unused) {
        result.invoke(false)
    }
    private var string: String
    private var string2: String
}
