package com.lolaspeak.lolaspeak.modules.grammarspeaking.activity

import android.content.Intent
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.os.Bundle
import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Space
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.gif.GifDrawable
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.card.MaterialCardView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarSpeakingBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent
import com.lolaspeak.lolaspeak.modules.grammarspeaking.GrammarSpeakingConfigurator
import com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters.GrammarSpeakingTaskItemAdapter
import com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem
import com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.ForwardToSettingsCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.permissionx.guolindev.request.ExplainScope
import com.permissionx.guolindev.request.ForwardScope
import java.io.Serializable
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class GrammarSpeakingActivity : LocalizedActivity implements GrammarSpeakingActivityInput {
    private var k: ,
    private val GRAMMAR_SPEAKING_ID_EXTRA: String
    private val IS_AI_CONTENT_EXTRA: String
    private val NEXT_PRACTICE_EXTRA: String
    private var binding: ActivityGrammarSpeakingBinding
    private var congratulateSound: MediaPlayer
    private var correctAnswerBackground: Drawable
    private val grammarRewardResultLauncher: ActivityResultLauncher<Intent>
    private var incorrectAnswerBackground: Drawable
    private var interactor: GrammarSpeakingInteractorInput
    private val languagesLauncher: ActivityResultLauncher<Intent>
    private var router: GrammarSpeakingRouterInput
    private var taskItemAdapter: GrammarSpeakingTaskItemAdapter
    private val wordsCollectionSelectorLauncher: ActivityResultLauncher<Intent>
    fun GrammarSpeakingActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        GrammarSpeakingActivity.languagesLauncher$lambda$0(GrammarSpeakingActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        languagesLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        GrammarSpeakingActivity.grammarRewardResultLauncher$lambda$0(GrammarSpeakingActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        grammarRewardResultLauncher = registerForActivityResult2
        val registerForActivityResult3: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        GrammarSpeakingActivity.wordsCollectionSelectorLauncher$lambda$0(GrammarSpeakingActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)")
        wordsCollectionSelectorLauncher = registerForActivityResult3
    }
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var data: Intent
    private var booleanExtra: Boolean
    private var data2: Intent
    private var booleanExtra2: Boolean
    private var grammarSpeakingInteractorInput2: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput3: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput4: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput5: GrammarSpeakingInteractorInput
    private var data: Intent
    private var intExtra: Int
    private var data2: Intent
    private var serializableExtra: Serializable
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var wordsCollectionKind: WordsCollectionKind
    private var grammarSpeakingInteractorInput2: GrammarSpeakingInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGrammarSpeakingBinding = ActivityGrammarSpeakingBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        getWindow().addFlags(128)
        GrammarSpeakingConfigurator.INSTANCE.configure(this)
        configureView()
        val grammarSpeakingInteractorInput2: GrammarSpeakingInteractorInput = interactor
        if (grammarSpeakingInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        grammarSpeakingInteractorInput = grammarSpeakingInteractorInput2
        grammarSpeakingInteractorInput.checkSecondLanguage()
    }
    fun configure(interactor: GrammarSpeakingInteractorInput, router: GrammarSpeakingRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = this
        correctAnswerBackground = BackgroundFactory.grammarSpeakingCurrentTaskCorrect$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null)
        incorrectAnswerBackground = BackgroundFactory.grammarSpeakingCurrentTaskIncorrect$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null)
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        val grammarSpeakingTaskItemAdapter: GrammarSpeakingTaskItemAdapter = null
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityGrammarSpeakingBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = GrammarSpeakingActivity.configureView$lambda$0$0(ActivityGrammarSpeakingBinding.this, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        taskItemAdapter = GrammarSpeakingTaskItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$1
        configureView$lambda$0$1 = GrammarSpeakingActivity.configureView$lambda$0$1(ActivityGrammarSpeakingBinding.this, this, (GrammarSpeakingTaskItem) obj)
        return configureView$lambda$0$1
        })
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null)
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null)
        val activityGrammarSpeakingBinding2: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding2 = null
        activityGrammarSpeakingBinding2.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default)
        val activityGrammarSpeakingBinding3: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding3 = null
        activityGrammarSpeakingBinding3.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default)
        val activityGrammarSpeakingBinding4: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding4 = null
        activityGrammarSpeakingBinding4.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default)
        activityGrammarSpeakingBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.configureView$lambda$0$2(GrammarSpeakingActivity.this, view)
        })
        activityGrammarSpeakingBinding.issueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.configureView$lambda$0$3(GrammarSpeakingActivity.this, view)
        })
        activityGrammarSpeakingBinding.theoryButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(grammarSpeakingActivity, 20.0f, 1.0f))
        activityGrammarSpeakingBinding.theoryButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.configureView$lambda$0$4(GrammarSpeakingActivity.this, view)
        })
        activityGrammarSpeakingBinding.continueButton.setBackground(BackgroundFactory.INSTANCE.primaryButton(grammarSpeakingActivity, 16.0f, 1.0f))
        activityGrammarSpeakingBinding.startOverButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(grammarSpeakingActivity, 16.0f, 1.0f))
        activityGrammarSpeakingBinding.startOverButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.configureView$lambda$0$5(GrammarSpeakingActivity.this, view)
        })
        val chatAnswerComponent: ChatAnswerComponent = activityGrammarSpeakingBinding.chatAnswerComponent
        val scalingAmplitudeCirclesView: ScalingAmplitudeCirclesView = activityGrammarSpeakingBinding.scalingAmplitudeCirclesView
        Intrinsics.checkNotNullExpressionValue(scalingAmplitudeCirclesView, "scalingAmplitudeCirclesView")
        chatAnswerComponent.setAmplitudeVisualizerView(scalingAmplitudeCirclesView)
        activityGrammarSpeakingBinding.chatAnswerComponent.onStart(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$6
        configureView$lambda$0$6 = GrammarSpeakingActivity.configureView$lambda$0$6(GrammarSpeakingActivity.this)
        return configureView$lambda$0$6
        })
        activityGrammarSpeakingBinding.chatAnswerComponent.onEnd(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$7
        configureView$lambda$0$7 = GrammarSpeakingActivity.configureView$lambda$0$7(GrammarSpeakingActivity.this)
        return configureView$lambda$0$7
        })
        activityGrammarSpeakingBinding.chatAnswerComponent.onSend(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$8
        configureView$lambda$0$8 = GrammarSpeakingActivity.configureView$lambda$0$8(GrammarSpeakingActivity.this)
        return configureView$lambda$0$8
        })
        activityGrammarSpeakingBinding.chatAnswerComponent.onCancel(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$9
        configureView$lambda$0$9 = GrammarSpeakingActivity.configureView$lambda$0$9(GrammarSpeakingActivity.this)
        return configureView$lambda$0$9
        })
        activityGrammarSpeakingBinding.replayUserAudioButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.configureView$lambda$0$10(GrammarSpeakingActivity.this, view)
        })
        activityGrammarSpeakingBinding.hintButton.setOnTouchListener(View.OnTouchListener() {             override // android.view.View.OnTouchListener
        boolean onTouch(View view, MotionEvent motionEvent) {
        boolean configureView$lambda$0$11
        configureView$lambda$0$11 = GrammarSpeakingActivity.configureView$lambda$0$11(ActivityGrammarSpeakingBinding.this, view, motionEvent)
        return configureView$lambda$0$11
        })
        activityGrammarSpeakingBinding.grammarButton.setBackground(BackgroundFactory.greenButton$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null))
        activityGrammarSpeakingBinding.grammarButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.configureView$lambda$0$12(GrammarSpeakingActivity.this, view)
        })
        val recyclerView: RecyclerView = activityGrammarSpeakingBinding.taskRecyclerView
        val defaultItemAnimator: DefaultItemAnimator = DefaultItemAnimator()
        defaultItemAnimator.setAddDuration(300L)
        defaultItemAnimator.setChangeDuration(300L)
        defaultItemAnimator.setRemoveDuration(300L)
        defaultItemAnimator.setMoveDuration(300L)
        recyclerView.setItemAnimator(defaultItemAnimator)
        activityGrammarSpeakingBinding.taskRecyclerView.setLayoutManager(LinearLayoutManager(grammarSpeakingActivity, 1, true))
        val recyclerView2: RecyclerView = activityGrammarSpeakingBinding.taskRecyclerView
        val grammarSpeakingTaskItemAdapter2: GrammarSpeakingTaskItemAdapter = taskItemAdapter
        if (grammarSpeakingTaskItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("taskItemAdapter")
        } else {
        grammarSpeakingTaskItemAdapter = grammarSpeakingTaskItemAdapter2
        recyclerView2.setAdapter(grammarSpeakingTaskItemAdapter)
        Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.fire_animation)).into(activityGrammarSpeakingBinding.fire)
    }
    private var insets2: Insets
    private var headerView: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var userInputControlsContainer: ConstraintLayout
    private var constraintLayout2: ConstraintLayout
    private var continueViewControlsContainer: ConstraintLayout
    private var constraintLayout3: ConstraintLayout
    private var bottomPanelViewSpacer: Space
    private var space: Space
    private var layoutParams: LayoutParams
    private var insets: return
    private var taskRecyclerView: RecyclerView
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    fun close(): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.close()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput = interactor
        if (grammarSpeakingInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        grammarSpeakingInteractorInput = null
        grammarSpeakingInteractorInput.onDestroy()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val loader: LinearLayout = activityGrammarSpeakingBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayLanguagesScreen(): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.openLanguagesScreen(languagesLauncher)
    }
    fun displayReplayUserAudioButtonState(isPlaying: Boolean): Unit {
        int i
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val imageView: ImageView = activityGrammarSpeakingBinding.replayUserAudioButton
        if (isPlaying) {
        i = R.drawable.ic_stop_glassy
        } else {
        i = R.drawable.ic_record_voice_over_glassy
        imageView.setImageResource(i)
    }
    fun displayProgressBarTotal(totalPhrasesCount: Int): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val segmentedProgressBar: SegmentedProgressBar = activityGrammarSpeakingBinding.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        SegmentedProgressBar.initialize$default(segmentedProgressBar, totalPhrasesCount, 0, 2, null)
    }
    fun displayProgressBarProgress(progress: Int): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.segmentedProgressBar.setProgress(progress)
    }
    fun displayTaskItems(taskItems: List<GrammarSpeakingTaskItem>): Unit {
        val grammarSpeakingTaskItemAdapter: GrammarSpeakingTaskItemAdapter = taskItemAdapter
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = null
        if (grammarSpeakingTaskItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("taskItemAdapter")
        grammarSpeakingTaskItemAdapter = null
        grammarSpeakingTaskItemAdapter.submitList(taskItems)
        val activityGrammarSpeakingBinding2: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGrammarSpeakingBinding = activityGrammarSpeakingBinding2
        activityGrammarSpeakingBinding.taskRecyclerView.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        GrammarSpeakingActivity.displayTaskItems$lambda$0(GrammarSpeakingActivity.this)
        }, 50L)
    }
    private var activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding
    fun displayHintText(currentTask: GrammarSpeakingPhrase): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        val activityGrammarSpeakingBinding2: ActivityGrammarSpeakingBinding = null
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.taskTextView.setText(currentTask.getContent().getTextLocalized())
        val activityGrammarSpeakingBinding3: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding3 = null
        activityGrammarSpeakingBinding3.taskPhraseTextView.setText(currentTask.getContent().getTextToShow())
        val activityGrammarSpeakingBinding4: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGrammarSpeakingBinding2 = activityGrammarSpeakingBinding4
        activityGrammarSpeakingBinding2.hintTextView.setText(currentTask.getContent().getEnglishSentence())
    }
    fun displayHintButtonState(visible: Boolean): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val hintButton: ImageButton = activityGrammarSpeakingBinding.hintButton
        Intrinsics.checkNotNullExpressionValue(hintButton, "hintButton")
        hintButton.setVisibility(visible ? 0 : 8)
    }
    fun displayTryAgainView(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.startOverButton.setVisibility(8)
        activityGrammarSpeakingBinding.continueButton.setText(R.string.common_try_again)
        activityGrammarSpeakingBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.displayTryAgainView$lambda$0$0(GrammarSpeakingActivity.this, view)
        })
        val continueView: MaterialCardView = activityGrammarSpeakingBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, true)
    }
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    fun displayStartOverView(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.startOverButton.setVisibility(0)
        activityGrammarSpeakingBinding.continueButton.setText(R.string.common_continue)
        activityGrammarSpeakingBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.displayStartOverView$lambda$0$0(GrammarSpeakingActivity.this, view)
        })
        val continueView: MaterialCardView = activityGrammarSpeakingBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, true)
    }
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    fun displayUserInputControlsView(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.resetInitialState()
        activityGrammarSpeakingBinding.hintTextView.setVisibility(8)
        activityGrammarSpeakingBinding.hintSeparatorView.setVisibility(8)
        val userInputControlsView: MaterialCardView = activityGrammarSpeakingBinding.userInputControlsView
        Intrinsics.checkNotNullExpressionValue(userInputControlsView, "userInputControlsView")
        updateBottomPanelViewVisibility(userInputControlsView, true)
        activityGrammarSpeakingBinding.bottomPanelView.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        GrammarSpeakingActivity.displayUserInputControlsView$lambda$0$0(GrammarSpeakingActivity.this)
        }, 300L)
    }
    fun Function1(): new {
        override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayUserInputControlsView$lambda$0$0$0
        displayUserInputControlsView$lambda$0$0$0 = GrammarSpeakingActivity.displayUserInputControlsView$lambda$0$0$0(GrammarSpeakingActivity.this, ((Boolean) obj).booleanValue())
        return displayUserInputControlsView$lambda$0$0$0
    }
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    fun displayUserInputControlsViewHidden(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val userInputControlsView: MaterialCardView = activityGrammarSpeakingBinding.userInputControlsView
        Intrinsics.checkNotNullExpressionValue(userInputControlsView, "userInputControlsView")
        updateBottomPanelViewVisibility(userInputControlsView, false)
    }
    fun displayContinueViewHidden(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val continueView: MaterialCardView = activityGrammarSpeakingBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, false)
    }
    fun displayEmptyResult(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        val activityGrammarSpeakingBinding2: ActivityGrammarSpeakingBinding = null
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.answerContainer.setVisibility(8)
        val activityGrammarSpeakingBinding3: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGrammarSpeakingBinding2 = activityGrammarSpeakingBinding3
        activityGrammarSpeakingBinding2.replayUserAudioButton.setVisibility(8)
    }
    fun displayWordsCollectionSelector(): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }
    fun displayFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }
    fun displayRecordingFinished(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.setRecordingFinished()
    }
    fun displayRecognitionError(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        val activityGrammarSpeakingBinding2: ActivityGrammarSpeakingBinding = null
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.resetInitialState()
        val activityGrammarSpeakingBinding3: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGrammarSpeakingBinding2 = activityGrammarSpeakingBinding3
        activityGrammarSpeakingBinding2.replayUserAudioButton.setVisibility(8)
    }
    fun displayUserIsSpeaking(isSpeaking: Boolean): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.onUserIsSpeaking(isSpeaking)
    }
    fun displayUserSpeechAmplitude(amplitude: Int): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.updateUserSpeechAmplitude(amplitude)
    }
    fun displayUserAudioPreview(filepath: String): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.recordingIsReadyToSend()
        activityGrammarSpeakingBinding.replayUserAudioButton.setImageResource(R.drawable.ic_record_voice_over_glassy)
        val replayUserAudioButton: ImageView = activityGrammarSpeakingBinding.replayUserAudioButton
        Intrinsics.checkNotNullExpressionValue(replayUserAudioButton, "replayUserAudioButton")
        replayUserAudioButton.setVisibility(0)
    }
    fun displayTaskResult(recognizedText: String, isCorrect: Boolean): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val answerContainer: LinearLayout = activityGrammarSpeakingBinding.answerContainer
        Intrinsics.checkNotNullExpressionValue(answerContainer, "answerContainer")
        answerContainer.setVisibility(0)
        val grammarButton: TextView = activityGrammarSpeakingBinding.grammarButton
        Intrinsics.checkNotNullExpressionValue(grammarButton, "grammarButton")
        grammarButton.setVisibility(isCorrect ? 8 : 0)
        activityGrammarSpeakingBinding.answerTextView.setText(recognizedText)
        if (isCorrect) {
        activityGrammarSpeakingBinding.answerTextView.setBackground(correctAnswerBackground)
        val answerTextView: TextView = activityGrammarSpeakingBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView")
        val textView: TextView = answerTextView
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), UIHelper.dip2px(this, 20.0f))
        return
        activityGrammarSpeakingBinding.answerTextView.setBackground(incorrectAnswerBackground)
        val answerTextView2: TextView = activityGrammarSpeakingBinding.answerTextView
        Intrinsics.checkNotNullExpressionValue(answerTextView2, "answerTextView")
        val textView2: TextView = answerTextView2
        textView2.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), UIHelper.dip2px(this, 40.0f))
    }
    fun displayFinishView(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.startOverButton.setVisibility(8)
        activityGrammarSpeakingBinding.continueButton.setText(R.string.screen_practice_modal_exit_button_close)
        activityGrammarSpeakingBinding.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GrammarSpeakingActivity.displayFinishView$lambda$0$0(GrammarSpeakingActivity.this, view)
        })
        val userInputControlsView: MaterialCardView = activityGrammarSpeakingBinding.userInputControlsView
        Intrinsics.checkNotNullExpressionValue(userInputControlsView, "userInputControlsView")
        updateBottomPanelViewVisibility(userInputControlsView, false)
        val continueView: MaterialCardView = activityGrammarSpeakingBinding.continueView
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView")
        updateBottomPanelViewVisibility(continueView, true)
    }
    private var grammarSpeakingInteractorInput: GrammarSpeakingInteractorInput
    fun displayRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.openRewardScreen(grammarRewardResultLauncher, quality, nextPracticeAvailable)
    }
    fun displayChatComponentWaiting(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.showWaitingState()
    }
    fun displayChatComponentReset(): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        activityGrammarSpeakingBinding.chatAnswerComponent.resetInitialState()
    }
    fun displayGrammar(sentence: String, targetSentence: String, grammarTask: String, assignmentText: String): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.openGrammar(sentence, targetSentence, grammarTask, assignmentText)
    }
    fun displayIssueReportModal(grammarSpeakingId: Int): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.openIssueReportModal(grammarSpeakingId)
    }
    fun displayTheoryButtonState(visible: Boolean): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val theoryButton: TextView = activityGrammarSpeakingBinding.theoryButton
        Intrinsics.checkNotNullExpressionValue(theoryButton, "theoryButton")
        theoryButton.setVisibility(visible ? 0 : 8)
    }
    fun displayTheory(theoryId: Int, isAiContent: Boolean): Unit {
        val grammarSpeakingRouterInput: GrammarSpeakingRouterInput = router
        if (grammarSpeakingRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarSpeakingRouterInput = null
        grammarSpeakingRouterInput.openTheory(theoryId, isAiContent)
    }
    fun displayActivityResult(nextPractice: GrammarNextPractice): Unit {
        val intent: Intent = Intent()
        intent.putExtra("NEXT_PRACTICE_EXTRA", nextPractice)
        setResult(-1, intent)
    }
    fun displayCongratulation(): Unit {
        if (congratulateSound == null) {
        congratulateSound = MediaPlayer.create(this, R.raw.fire_sound)
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val drawable: Drawable = activityGrammarSpeakingBinding.fire.getDrawable()
        if (drawable instanceof GifDrawable) {
        val gifDrawable: GifDrawable = (GifDrawable) drawable
        gifDrawable.stop()
        gifDrawable.startFromFirstFrame()
        val mediaPlayer: MediaPlayer = congratulateSound
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.start()
        val fire: ImageView = activityGrammarSpeakingBinding.fire
        Intrinsics.checkNotNullExpressionValue(fire, "fire")
        ViewExtKt.performHapticFeedback(fire)
        activityGrammarSpeakingBinding.fire.post(Runnable() {             override // java.lang.Runnable
        void run() {
        GrammarSpeakingActivity.displayCongratulation$lambda$0$0(ActivityGrammarSpeakingBinding.this)
        })
        val mediaPlayer2: MediaPlayer = congratulateSound
        Intrinsics.checkNotNull(mediaPlayer2)
        mediaPlayer2.setOnCompletionListener(MediaPlayer.OnCompletionListener() {             override // android.media.MediaPlayer.OnCompletionListener
        void onCompletion(MediaPlayer mediaPlayer3) {
        GrammarSpeakingActivity.displayCongratulation$lambda$0$1(ActivityGrammarSpeakingBinding.this, mediaPlayer3)
        })
    }
    fun updateBottomPanelViewVisibility(view: View, visible: Boolean): Unit {
        val activityGrammarSpeakingBinding: ActivityGrammarSpeakingBinding = binding
        if (activityGrammarSpeakingBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarSpeakingBinding = null
        val parent: ViewParent = activityGrammarSpeakingBinding.bottomPanelView.getParent()
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup")
        TransitionManager.beginDelayedTransition((ViewGroup) parent, ChangeBounds())
        if (visible) {
        val layoutParams: LayoutParams = view.getLayoutParams()
        if (layoutParams == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams2: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams
        val layoutParams3: LayoutParams = layoutParams2
        layoutParams3.topToBottom = -1
        layoutParams3.bottomToBottom = 0
        view.setLayoutParams(layoutParams2)
        return
        val layoutParams4: LayoutParams = view.getLayoutParams()
        if (layoutParams4 == null) {
        throw NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams")
        val layoutParams5: LayoutParams = (ConstraintLayout.LayoutParams) layoutParams4
        val layoutParams6: LayoutParams = layoutParams5
        layoutParams6.topToBottom = 0
        layoutParams6.bottomToBottom = -1
        view.setLayoutParams(layoutParams5)
    }
    fun checkPermission(result: Function1<Boolean, Unit>): Unit {
        try {
        PermissionX.init(this).permissions("android.permission.RECORD_AUDIO").onExplainRequestReason(ExplainReasonCallback() {                 override // com.permissionx.guolindev.callback.ExplainReasonCallback
        void onExplainReason(ExplainScope explainScope, List list) {
        GrammarSpeakingActivity.checkPermission$lambda$0(GrammarSpeakingActivity.this, explainScope, list)
        }).onForwardToSettings(ForwardToSettingsCallback() {                 override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
        void onForwardToSettings(ForwardScope forwardScope, List list) {
        GrammarSpeakingActivity.checkPermission$lambda$1(GrammarSpeakingActivity.this, forwardScope, list)
        }).request(RequestCallback() {                 override // com.permissionx.guolindev.callback.RequestCallback
        void onResult(boolean z, List list, List list2) {
        GrammarSpeakingActivity.checkPermission$lambda$2(Function1.this, z, list, list2)
        })
        } catch (Exception unused) {
        result.invoke(false)
    }
    private var string: String
    private var string2: String
    private var string: String
    private var string2: String
}
