package com.lolaspeak.lolaspeak.modules.wordspractice.activity

import android.content.Intent
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewGroupKt
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils
import androidx.fragment.app.FragmentResultListener
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityWordsPracticeBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.wordspractice.WordsPracticeConfigurator
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder
import com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult
import com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.permissionx.guolindev.PermissionX
import com.permissionx.guolindev.callback.ExplainReasonCallback
import com.permissionx.guolindev.callback.RequestCallback
import com.permissionx.guolindev.request.ExplainScope
import java.util.Iterator
import java.util.List
import java.util.Locale
import java.util.Set
import java.util.UUID
import kotlin.Unit
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.math.MathKt
class WordsPracticeActivity : LocalizedActivity implements WordsPracticeActivityInput {
    private var k: ,
    private val DIFFICULTY_EXTRA: String
    private val GRAMMAR_PROGRAM_ID_EXTRA: String
    private val GRAMMAR_TOPIC_ID_EXTRA: String
    private val JOURNEY_ITEM_ID_EXTRA: String
    private val JOURNEY_WORDS_TYPE_EXTRA: String
    private val NEXT_PRACTICE_EXTRA: String
    private val PACK_ID_EXTRA: String
    private val WORDS_COLLECTION_KIND_EXTRA: String
    private val WORDS_COUNT_EXTRA: String
    private val WORDS_TO_LEARN_EXTRA: String
    private var adapter: WordsPracticeItemsAdapter
    private var binding: ActivityWordsPracticeBinding
    private var congratulationAudioPlayer: MediaPlayer
    private val grammarRewardResultLauncher: ActivityResultLauncher<Intent>
    private var interactor: WordsPracticeInteractorInput
    private val languagesLauncher: ActivityResultLauncher<Intent>
    private val mainHandler: Handler
    private var router: WordsPracticeRouterInput
    private var textToSpeech: TextToSpeech
    private var wordAudioPlayer: ExoPlayer
    private val wordsRewardResultLauncher: ActivityResultLauncher<Intent>
    fun WordsPracticeActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsPracticeActivity.wordsRewardResultLauncher$lambda$0(WordsPracticeActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        wordsRewardResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsPracticeActivity.languagesLauncher$lambda$0(WordsPracticeActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        languagesLauncher = registerForActivityResult2
        val registerForActivityResult3: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsPracticeActivity.grammarRewardResultLauncher$lambda$0(WordsPracticeActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)")
        grammarRewardResultLauncher = registerForActivityResult3
    }
    private var emptyList: List<Integer>
    private var data: Intent
    private var intArrayExtra: Array<Int>
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var data: Intent
    private var booleanExtra: Boolean
    private var data2: Intent
    private var booleanExtra2: Boolean
    private var wordsPracticeInteractorInput2: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput3: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput4: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput5: WordsPracticeInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWordsPracticeBinding = ActivityWordsPracticeBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val wordsPracticeInteractorInput: WordsPracticeInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        WordsPracticeConfigurator.INSTANCE.configure(this)
        configureView()
        val wordsPracticeInteractorInput2: WordsPracticeInteractorInput = interactor
        if (wordsPracticeInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsPracticeInteractorInput = wordsPracticeInteractorInput2
        wordsPracticeInteractorInput.checkSecondLanguage()
    }
    fun configure(interactor: WordsPracticeInteractorInput, router: WordsPracticeRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = this
        val textToSpeech: TextToSpeech = TextToSpeech(wordsPracticeActivity, TextToSpeech.OnInitListener() {             override // android.speech.tts.TextToSpeech.OnInitListener
        void onInit(int i) {
        WordsPracticeActivity.configureView$lambda$0(WordsPracticeActivity.this, i)
        }, "com.google.android.tts")
        textToSpeech = textToSpeech
        textToSpeech.setOnUtteranceProgressListener(UtteranceProgressListener() {             override // android.speech.tts.UtteranceProgressListener
        void onError(String utteranceId) {
        override // android.speech.tts.UtteranceProgressListener
        void onStart(String utteranceId) {
        override // android.speech.tts.UtteranceProgressListener
        void onDone(String utteranceId) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput
        wordsPracticeInteractorInput = WordsPracticeActivity.interactor
        if (wordsPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsPracticeInteractorInput = null
        wordsPracticeInteractorInput.requestWordAudioDone()
        })
        val build: ExoPlayer = ExoPlayer.Builder(wordsPracticeActivity).build()
        wordAudioPlayer = build
        Intrinsics.checkNotNull(build)
        build.addListener(Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onPlaybackStateChanged(int playbackState) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput
        if (playbackState == 4) {
        wordsPracticeInteractorInput = WordsPracticeActivity.interactor
        if (wordsPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsPracticeInteractorInput = null
        wordsPracticeInteractorInput.requestWordAudioDone()
        })
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null)
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null)
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        val activityWordsPracticeBinding2: ActivityWordsPracticeBinding = null
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        activityWordsPracticeBinding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default)
        val activityWordsPracticeBinding3: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding3 = null
        activityWordsPracticeBinding3.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default)
        val activityWordsPracticeBinding4: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding4 = null
        activityWordsPracticeBinding4.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default)
        val activityWordsPracticeBinding5: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding5 = null
        activityWordsPracticeBinding5.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsPracticeActivity.configureView$lambda$1(WordsPracticeActivity.this, view)
        })
        val activityWordsPracticeBinding6: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding6 = null
        activityWordsPracticeBinding6.issueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsPracticeActivity.configureView$lambda$2(WordsPracticeActivity.this, view)
        })
        val activityWordsPracticeBinding7: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding7 = null
        activityWordsPracticeBinding7.wordsTaskPager.setOffscreenPageLimit(1)
        val activityWordsPracticeBinding8: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding8 = null
        activityWordsPracticeBinding8.wordsTaskPager.setUserInputEnabled(false)
        val activityWordsPracticeBinding9: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding9 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding9 = null
        val childAt: View = activityWordsPracticeBinding9.wordsTaskPager.getChildAt(0)
        val recyclerView: RecyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null
        if (recyclerView != null) {
        recyclerView.setClipToPadding(false)
        if (recyclerView != null) {
        recyclerView.setClipChildren(false)
        adapter = WordsPracticeItemsAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$3
        configureView$lambda$3 = WordsPracticeActivity.configureView$lambda$3(WordsPracticeActivity.this)
        return configureView$lambda$3
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$4
        configureView$lambda$4 = WordsPracticeActivity.configureView$lambda$4(WordsPracticeActivity.this, (WordAudioItem) obj)
        return configureView$lambda$4
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$5
        configureView$lambda$5 = WordsPracticeActivity.configureView$lambda$5(WordsPracticeActivity.this)
        return configureView$lambda$5
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$6
        configureView$lambda$6 = WordsPracticeActivity.configureView$lambda$6(WordsPracticeActivity.this)
        return configureView$lambda$6
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$7
        configureView$lambda$7 = WordsPracticeActivity.configureView$lambda$7(WordsPracticeActivity.this, (String) obj)
        return configureView$lambda$7
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$8
        configureView$lambda$8 = WordsPracticeActivity.configureView$lambda$8(WordsPracticeActivity.this)
        return configureView$lambda$8
        })
        val activityWordsPracticeBinding10: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding10 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding10 = null
        val viewPager2: ViewPager2 = activityWordsPracticeBinding10.wordsTaskPager
        val wordsPracticeItemsAdapter: WordsPracticeItemsAdapter = adapter
        if (wordsPracticeItemsAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("adapter")
        wordsPracticeItemsAdapter = null
        viewPager2.setAdapter(wordsPracticeItemsAdapter)
        val marginPageTransformer: MarginPageTransformer = MarginPageTransformer(MathKt.roundToInt(24 * Resources.getSystem().getDisplayMetrics().density))
        val activityWordsPracticeBinding11: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding11 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding11 = null
        activityWordsPracticeBinding11.wordsTaskPager.setPageTransformer(marginPageTransformer)
        val activityWordsPracticeBinding12: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding12 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding12 = null
        activityWordsPracticeBinding12.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null))
        val activityWordsPracticeBinding13: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding13 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding13 = null
        activityWordsPracticeBinding13.nextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsPracticeActivity.configureView$lambda$9(WordsPracticeActivity.this, view)
        })
        val activityWordsPracticeBinding14: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding14 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding14 = null
        activityWordsPracticeBinding14.theoryButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(wordsPracticeActivity, 20.0f, 1.0f))
        val activityWordsPracticeBinding15: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding15 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding15 = null
        activityWordsPracticeBinding15.theoryButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsPracticeActivity.configureView$lambda$10(WordsPracticeActivity.this, view)
        })
        getSupportFragmentManager().setFragmentResultListener(LockedContentHint.LOCKED_CONTENT_HINT_REQUEST_KEY, this, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        WordsPracticeActivity.configureView$lambda$11(WordsPracticeActivity.this, str, bundle)
        })
        val activityWordsPracticeBinding16: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding16 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsPracticeBinding2 = activityWordsPracticeBinding16
        activityWordsPracticeBinding2.spacedRepetitionModal.startButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null))
        setupBackPressedHandler()
    }
    private var textToSpeech: TextToSpeech
    private var voices: Set<Voice>
    private var textToSpeech2: TextToSpeech
    private var textToSpeech3: TextToSpeech
    private var voice: Voice
    private var it: Iterator<T>
    private var next: Any
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    fun setupBackPressedHandler(): Unit {
        getOnBackPressedDispatcher().addCallback(this, OnBackPressedCallback() {             {
        super(true)
        override // androidx.activity.OnBackPressedCallback
        void handleOnBackPressed() {
        ActivityWordsPracticeBinding activityWordsPracticeBinding
        WordsPracticeInteractorInput wordsPracticeInteractorInput
        WordsPracticeInteractorInput wordsPracticeInteractorInput2
        activityWordsPracticeBinding = WordsPracticeActivity.binding
        val wordsPracticeInteractorInput3: WordsPracticeInteractorInput = null
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        val root: EdgeToEdgeConstraintLayout = activityWordsPracticeBinding.spacedRepetitionModal.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        if (root.getVisibility() == 0) {
        wordsPracticeInteractorInput2 = WordsPracticeActivity.interactor
        if (wordsPracticeInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsPracticeInteractorInput3 = wordsPracticeInteractorInput2
        wordsPracticeInteractorInput3.requestSpacedRepetition()
        return
        wordsPracticeInteractorInput = WordsPracticeActivity.interactor
        if (wordsPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsPracticeInteractorInput3 = wordsPracticeInteractorInput
        wordsPracticeInteractorInput3.requestClose()
        })
    }
    fun checkPermission(permission: String, result: Function1<Boolean, Unit>): Unit {
        try {
        PermissionX.init(this).permissions(permission).onExplainRequestReason(ExplainReasonCallback() {                 override // com.permissionx.guolindev.callback.ExplainReasonCallback
        void onExplainReason(ExplainScope explainScope, List list) {
        WordsPracticeActivity.checkPermission$lambda$0(WordsPracticeActivity.this, explainScope, list)
        }).request(RequestCallback() {                 override // com.permissionx.guolindev.callback.RequestCallback
        void onResult(boolean z, List list, List list2) {
        WordsPracticeActivity.checkPermission$lambda$1(Function1.this, z, list, list2)
        })
        } catch (Exception unused) {
        result.invoke(false)
    }
    private var string: String
    private var string2: String
    fun releaseResources(): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        val wordsTaskPager: ViewPager2 = activityWordsPracticeBinding.wordsTaskPager
        Intrinsics.checkNotNullExpressionValue(wordsTaskPager, "wordsTaskPager")
        val view: View = ViewGroupKt.get(wordsTaskPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val recyclerView: RecyclerView = (RecyclerView) view
        val wordsPracticeItemsAdapter: WordsPracticeItemsAdapter = adapter
        if (wordsPracticeItemsAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("adapter")
        wordsPracticeItemsAdapter = null
        val itemCount: Int = wordsPracticeItemsAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val findViewHolderForAdapterPosition: ViewHolder = recyclerView.findViewHolderForAdapterPosition(i)
        val wordsPracticeItemsViewHolder: WordsPracticeItemsViewHolder = findViewHolderForAdapterPosition instanceof WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder ? (WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder) findViewHolderForAdapterPosition : null
        if (wordsPracticeItemsViewHolder != null) {
        wordsPracticeItemsViewHolder.releaseResources()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        val textToSpeech2: TextToSpeech = textToSpeech
        if (textToSpeech2 != null) {
        textToSpeech2.shutdown()
        val wordsPracticeInteractorInput: WordsPracticeInteractorInput = null
        textToSpeech = null
        val exoPlayer: ExoPlayer = wordAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = wordAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        wordAudioPlayer = null
        val wordsPracticeInteractorInput2: WordsPracticeInteractorInput = interactor
        if (wordsPracticeInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsPracticeInteractorInput = wordsPracticeInteractorInput2
        wordsPracticeInteractorInput.onDestroy()
    }
    fun displayCounter(): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        val practiceCounterComponent: PracticeCounterComponent = activityWordsPracticeBinding.counter
        val string: String = getString(R.string.common_practice_begins)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        practiceCounterComponent.start(string, "", "android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + R.raw.start_counter, PracticeCounterComponent.Callback() {             override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
        void onSkipClicked() {
        ActivityWordsPracticeBinding activityWordsPracticeBinding2
        WordsPracticeInteractorInput wordsPracticeInteractorInput
        activityWordsPracticeBinding2 = WordsPracticeActivity.binding
        val wordsPracticeInteractorInput2: WordsPracticeInteractorInput = null
        if (activityWordsPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding2 = null
        activityWordsPracticeBinding2.counter.setVisibility(8)
        wordsPracticeInteractorInput = WordsPracticeActivity.interactor
        if (wordsPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsPracticeInteractorInput2 = wordsPracticeInteractorInput
        wordsPracticeInteractorInput2.notifyCounterClosed()
        override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
        void onCloseClicked() {
        WordsPracticeInteractorInput wordsPracticeInteractorInput
        wordsPracticeInteractorInput = WordsPracticeActivity.interactor
        if (wordsPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsPracticeInteractorInput = null
        wordsPracticeInteractorInput.close()
        override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
        void onCompleted() {
        ActivityWordsPracticeBinding activityWordsPracticeBinding2
        WordsPracticeInteractorInput wordsPracticeInteractorInput
        activityWordsPracticeBinding2 = WordsPracticeActivity.binding
        val wordsPracticeInteractorInput2: WordsPracticeInteractorInput = null
        if (activityWordsPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding2 = null
        activityWordsPracticeBinding2.counter.setVisibility(8)
        wordsPracticeInteractorInput = WordsPracticeActivity.interactor
        if (wordsPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsPracticeInteractorInput2 = wordsPracticeInteractorInput
        wordsPracticeInteractorInput2.notifyCounterClosed()
        })
    }
    fun displayPermissionRequest(): Unit {
        checkPermission("android.permission.RECORD_AUDIO", Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit displayPermissionRequest$lambda$0
        displayPermissionRequest$lambda$0 = WordsPracticeActivity.displayPermissionRequest$lambda$0(WordsPracticeActivity.this, ((Boolean) obj).booleanValue())
        return displayPermissionRequest$lambda$0
        })
    }
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    fun close(): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.close()
    }
    fun displayWordsPracticeItems(items: List<WordsPracticeItem>): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        val wordsPracticeItemsAdapter: WordsPracticeItemsAdapter = null
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        val segmentedProgressBar: SegmentedProgressBar = activityWordsPracticeBinding.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        SegmentedProgressBar.initialize$default(segmentedProgressBar, items.size(), 0, 2, null)
        val wordsPracticeItemsAdapter2: WordsPracticeItemsAdapter = adapter
        if (wordsPracticeItemsAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("adapter")
        } else {
        wordsPracticeItemsAdapter = wordsPracticeItemsAdapter2
        wordsPracticeItemsAdapter.submitList(items, Runnable() {             override // java.lang.Runnable
        void run() {
        WordsPracticeActivity.displayWordsPracticeItems$lambda$0(WordsPracticeActivity.this)
        })
    }
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    fun displayEmptyPracticeItems(): Unit {
        val wordsPracticeItemsAdapter: WordsPracticeItemsAdapter = adapter
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = null
        if (wordsPracticeItemsAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("adapter")
        wordsPracticeItemsAdapter = null
        wordsPracticeItemsAdapter.submitList(null)
        val activityWordsPracticeBinding2: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding2 = null
        activityWordsPracticeBinding2.wordsTaskPager.setCurrentItem(0)
        val activityWordsPracticeBinding3: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsPracticeBinding = activityWordsPracticeBinding3
        activityWordsPracticeBinding.segmentedProgressBar.setProgress(0)
    }
    fun stopAudio(): Unit {
        val wordsPracticeItemsAdapter: WordsPracticeItemsAdapter = adapter
        if (wordsPracticeItemsAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("adapter")
        wordsPracticeItemsAdapter = null
        val itemCount: Int = wordsPracticeItemsAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val viewHolder: WordsPracticeItemsViewHolder = getViewHolder(i)
        if (viewHolder != null) {
        viewHolder.stopAudio()
    }
    fun getViewHolder(position: Int): WordsPracticeItemsViewHolder {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        val wordsTaskPager: ViewPager2 = activityWordsPracticeBinding.wordsTaskPager
        Intrinsics.checkNotNullExpressionValue(wordsTaskPager, "wordsTaskPager")
        val view: View = ViewGroupKt.get(wordsTaskPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        if (findViewHolderForAdapterPosition instanceof WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder) {
        return (WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder) findViewHolderForAdapterPosition
        return null
    }
    fun getViewSpeakItemViewHolder(position: Int): SpeakItemViewHolder {
        val viewHolder: WordsPracticeItemsViewHolder = getViewHolder(position)
        if (viewHolder instanceof SpeakItemViewHolder) {
        return (SpeakItemViewHolder) viewHolder
        return null
    }
    fun displayPracticeItem(index: Int): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        activityWordsPracticeBinding.segmentedProgressBar.setProgress(index + 1)
        mainHandler.post(Runnable() {             override // java.lang.Runnable
        void run() {
        WordsPracticeActivity.displayPracticeItem$lambda$0(WordsPracticeActivity.this, index)
        })
    }
    private var activityWordsPracticeBinding: ActivityWordsPracticeBinding
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        WordsPracticeActivity.displayPracticeItem$lambda$0$0(WordsPracticeActivity.this, i)
    }
    private var viewHolder: WordsPracticeItemsViewHolder
    fun displayPracticeItemCheck(index: Int): Unit {
        val viewHolder: WordsPracticeItemsViewHolder = getViewHolder(index)
        val wordsPracticeInteractorInput: WordsPracticeInteractorInput = null
        val check: WordsPracticeItemResult = viewHolder != null ? viewHolder.check() : null
        if (check != null) {
        val wordsPracticeInteractorInput2: WordsPracticeInteractorInput = interactor
        if (wordsPracticeInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsPracticeInteractorInput = wordsPracticeInteractorInput2
        wordsPracticeInteractorInput.processWordsPracticeResult(check)
    }
    fun displayWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.openWordsIssueReportModal(contentId, extendedType, extendedContent)
    }
    fun displayGrammarIssueReportModal(contentId: Int): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.openGrammarIssueReportModal(contentId)
    }
    fun displayNextButtonState(visible: Boolean): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        val nextButton: FrameLayout = activityWordsPracticeBinding.nextButton
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton")
        nextButton.setVisibility(visible ? 0 : 8)
    }
    fun displayBottomGradient(visible: Boolean, correct: Boolean): Unit {
        int i
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        val activityWordsPracticeBinding2: ActivityWordsPracticeBinding = null
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        activityWordsPracticeBinding.bottomGradient.animate().cancel()
        if (visible) {
        val activityWordsPracticeBinding3: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding3 = null
        val imageView: ImageView = activityWordsPracticeBinding3.bottomGradient
        if (correct) {
        i = R.drawable.words_correct_bottom_gradient
        } else {
        i = R.drawable.words_incorrect_bottom_gradient
        imageView.setImageResource(i)
        val f: Float = 1
        val activityWordsPracticeBinding4: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding4 = null
        val alpha: Long = (long) ((f - activityWordsPracticeBinding4.bottomGradient.getAlpha()) * 250.0f)
        val activityWordsPracticeBinding5: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsPracticeBinding2 = activityWordsPracticeBinding5
        activityWordsPracticeBinding2.bottomGradient.animate().alpha(1.0f).setDuration(alpha).withLayer().start()
        return
        val activityWordsPracticeBinding6: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding6 = null
        val alpha2: Long = (long) (activityWordsPracticeBinding6.bottomGradient.getAlpha() * 250.0f)
        val activityWordsPracticeBinding7: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsPracticeBinding2 = activityWordsPracticeBinding7
        activityWordsPracticeBinding2.bottomGradient.animate().alpha(0.0f).setDuration(alpha2).withLayer().start()
    }
    fun displayTextToSpeech(word: String): Unit {
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.speak(word, 0, null, UUID.randomUUID().toString())
    }
    fun displayWordAudioDone(): Unit {
        val wordsPracticeItemsAdapter: WordsPracticeItemsAdapter = adapter
        if (wordsPracticeItemsAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("adapter")
        wordsPracticeItemsAdapter = null
        val itemCount: Int = wordsPracticeItemsAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val viewHolder: WordsPracticeItemsViewHolder = getViewHolder(i)
        if (viewHolder != null) {
        viewHolder.onWordAudioDone()
    }
    fun displaySpacedRepetitionModal(visible: Boolean): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = null
        if (visible) {
        val activityWordsPracticeBinding2: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding2 = null
        val titleView: BitmapShaderTextView = activityWordsPracticeBinding2.spacedRepetitionModal.titleView
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView")
        titleView.animate().cancel()
        titleView.setAlpha(0.0f)
        val wordsPracticeActivity: WordsPracticeActivity = this
        titleView.setTranslationY(UIHelper.dip2px(wordsPracticeActivity, 16.0f))
        val activityWordsPracticeBinding3: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding3 = null
        val subtitleView: TextView = activityWordsPracticeBinding3.spacedRepetitionModal.subtitleView
        Intrinsics.checkNotNullExpressionValue(subtitleView, "subtitleView")
        subtitleView.animate().cancel()
        subtitleView.setAlpha(0.0f)
        subtitleView.setTranslationY(UIHelper.dip2px(wordsPracticeActivity, 16.0f))
        val activityWordsPracticeBinding4: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding4 = null
        val graphContainer: ConstraintLayout = activityWordsPracticeBinding4.spacedRepetitionModal.graphContainer
        Intrinsics.checkNotNullExpressionValue(graphContainer, "graphContainer")
        graphContainer.animate().cancel()
        graphContainer.setAlpha(0.0f)
        graphContainer.setScaleX(0.9f)
        graphContainer.setScaleY(0.9f)
        val activityWordsPracticeBinding5: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding5 = null
        val clarificationView: TextView = activityWordsPracticeBinding5.spacedRepetitionModal.clarificationView
        Intrinsics.checkNotNullExpressionValue(clarificationView, "clarificationView")
        clarificationView.animate().cancel()
        clarificationView.setAlpha(0.0f)
        clarificationView.setScaleX(0.9f)
        clarificationView.setScaleY(0.9f)
        val activityWordsPracticeBinding6: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding6 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding6 = null
        val startButton: Button = activityWordsPracticeBinding6.spacedRepetitionModal.startButton
        Intrinsics.checkNotNullExpressionValue(startButton, "startButton")
        startButton.animate().cancel()
        startButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsPracticeActivity.displaySpacedRepetitionModal$lambda$0(WordsPracticeActivity.this, view)
        })
        startButton.setAlpha(0.0f)
        val activityWordsPracticeBinding7: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding7 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsPracticeBinding = activityWordsPracticeBinding7
        val root: EdgeToEdgeConstraintLayout = activityWordsPracticeBinding.spacedRepetitionModal.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        ViewExtKt.visible$default(root, false, 0L, 3, null)
        titleView.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setStartDelay(300L).withLayer().start()
        subtitleView.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setStartDelay(500L).withLayer().start()
        graphContainer.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setStartDelay(700L).withLayer().start()
        clarificationView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setStartDelay(800L).withLayer().start()
        startButton.animate().alpha(1.0f).setDuration(400L).setStartDelay(1000L).withLayer().start()
        return
        val activityWordsPracticeBinding8: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding8 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsPracticeBinding = activityWordsPracticeBinding8
        val root2: EdgeToEdgeConstraintLayout = activityWordsPracticeBinding.spacedRepetitionModal.getRoot()
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)")
        ViewExtKt.gone$default(root2, false, 0L, 3, null)
    }
    private var wordsPracticeInteractorInput: WordsPracticeInteractorInput
    fun displayRewardScreen(words: List<Integer>, correctAmount: Int, exercisesAmount: Int, wordsLearnedBeforePractice: Int, wordsInProgressBeforePractice: Int): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.openRewardScreen(wordsRewardResultLauncher, words, correctAmount, exercisesAmount, wordsLearnedBeforePractice, wordsInProgressBeforePractice)
    }
    fun displayGrammarRewardScreen(quality: Int, nextPracticeAvailable: Boolean): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.openGrammarRewardScreen(grammarRewardResultLauncher, quality, nextPracticeAvailable)
    }
    fun displayActivityPackIdAndWordsResult(packId: Int, words: List<Integer>): Unit {
        val intent: Intent = Intent()
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("WORDS_TO_LEARN_EXTRA", toIntArray(words))
        setResult(-1, intent)
    }
    fun displayRecognitionResult(index: Int, textSource: String, hypothesis: String, indices: List<WordIndex>): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.onRecognitionResult(textSource, hypothesis, indices)
    }
    fun displayRecognitionProcessing(index: Int): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.showProcessingState()
    }
    fun displayRecordingFinished(index: Int, filepath: String): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.onRecordingFinished(filepath)
    }
    fun displayFinalRecognitionResult(index: Int): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.onFinalResult()
    }
    fun displayRecognitionError(index: Int): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.onRecognitionError()
    }
    fun displayUserIsSpeaking(index: Int, speaking: Boolean): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.onUserIsSpeaking(speaking)
    }
    fun displayUserSpeechAmplitude(index: Int, amplitude: Int): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.onUserSpeechAmplitude(amplitude)
    }
    fun displayExtraRecognitionText(index: Int, recognizedText: String): Unit {
        val viewSpeakItemViewHolder: SpeakItemViewHolder = getViewSpeakItemViewHolder(index)
        if (viewSpeakItemViewHolder != null) {
        viewSpeakItemViewHolder.onExtraRecognitionComplete(recognizedText)
    }
    fun displayCantSpeakHint(): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.openCantSpeakHint()
    }
    fun displayLanguagesScreen(): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.openLanguagesScreen(languagesLauncher)
    }
    fun displayActivityNextPracticeResult(nextPractice: GrammarNextPractice): Unit {
        val intent: Intent = Intent()
        intent.putExtra("NEXT_PRACTICE_EXTRA", nextPractice)
        setResult(-1, intent)
    }
    fun displayTheoryButtonState(visible: Boolean): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        val theoryButton: TextView = activityWordsPracticeBinding.theoryButton
        Intrinsics.checkNotNullExpressionValue(theoryButton, "theoryButton")
        theoryButton.setVisibility(visible ? 0 : 8)
    }
    fun displayTheory(theoryId: Int): Unit {
        val wordsPracticeRouterInput: WordsPracticeRouterInput = router
        if (wordsPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsPracticeRouterInput = null
        wordsPracticeRouterInput.openTheory(theoryId)
    }
    fun playCongratulationAudio(): Unit {
        val create: MediaPlayer = MediaPlayer.create(this, R.raw.pronunciation_success)
        congratulationAudioPlayer = create
        Intrinsics.checkNotNull(create)
        create.setVolume(0.1f, 0.1f)
        val mediaPlayer: MediaPlayer = congratulationAudioPlayer
        Intrinsics.checkNotNull(mediaPlayer)
        mediaPlayer.start()
    }
    fun stopCongratulationAudio(): Unit {
        try {
        val mediaPlayer: MediaPlayer = congratulationAudioPlayer
        if (mediaPlayer != null) {
        mediaPlayer.stop()
        val mediaPlayer2: MediaPlayer = congratulationAudioPlayer
        if (mediaPlayer2 != null) {
        mediaPlayer2.release()
        } catch (Exception unused) {
    }
    fun showLoader(): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        activityWordsPracticeBinding.loader.setVisibility(0)
    }
    fun hideLoader(): Unit {
        val activityWordsPracticeBinding: ActivityWordsPracticeBinding = binding
        if (activityWordsPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsPracticeBinding = null
        activityWordsPracticeBinding.loader.setVisibility(8)
    }
    fun displayVoiceOver(audio: String): Unit {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.parse(audio))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = wordAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.setMediaItem(fromUri)
        val exoPlayer2: ExoPlayer = wordAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.prepare()
        val exoPlayer3: ExoPlayer = wordAudioPlayer
        if (exoPlayer3 != null) {
        exoPlayer3.play()
    }
}
