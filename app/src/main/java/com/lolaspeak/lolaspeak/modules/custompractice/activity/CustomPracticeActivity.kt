package com.lolaspeak.lolaspeak.modules.custompractice.activity

import android.animation.ValueAnimator
import android.content.Intent
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.os.Parcelable
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.CustomTabLayout
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.components.ShimmerLayout
import com.lolaspeak.lolaspeak.databinding.ActivityCustomPracticeBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.custompractice.CustomPracticeConfigurator
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchHistoryItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import java.util.List
import kotlin.Unit
import kotlin.collections.ArraysKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class CustomPracticeActivity : LocalizedActivity implements CustomPracticeActivityInput {
    private var k: ,
    private val SELECTED_TAB_EXTRA: String
    private var binding: ActivityCustomPracticeBinding
    private val grammarExerciseResultLauncher: ActivityResultLauncher<Intent>
    private var interactor: CustomPracticeInteractorInput
    private val paywallResultLauncher: ActivityResultLauncher<Intent>
    private val practiceResultLauncher: ActivityResultLauncher<Intent>
    private var promptsBottomAdapter: SearchPromptItemAdapter
    private var promptsTopAdapter: SearchPromptItemAdapter
    private var router: CustomPracticeRouterInput
    private var searchHistoryItemAdapter: SearchHistoryItemAdapter
    private val wordsToLearnResultLauncher: ActivityResultLauncher<Intent>
    fun CustomPracticeActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        CustomPracticeActivity.practiceResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        practiceResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        CustomPracticeActivity.grammarExerciseResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        grammarExerciseResultLauncher = registerForActivityResult2
        val registerForActivityResult3: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        CustomPracticeActivity.wordsToLearnResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)")
        wordsToLearnResultLauncher = registerForActivityResult3
        val registerForActivityResult4: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        CustomPracticeActivity.paywallResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult4, "registerForActivityResult(...)")
        paywallResultLauncher = registerForActivityResult4
    }
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var data: Intent
    private var parcelableExtra: Parcelable
    private var grammarNextPractice: GrammarNextPractice
    private var customPracticeInteractorInput2: CustomPracticeInteractorInput
    private var customPracticeInteractorInput3: CustomPracticeInteractorInput
    private var customPracticeInteractorInput4: CustomPracticeInteractorInput
    private var data: Intent
    private var intArrayExtra: Array<Int>
    private var list: List<Integer>
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityCustomPracticeBinding = ActivityCustomPracticeBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val customPracticeInteractorInput: CustomPracticeInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        CustomPracticeConfigurator.INSTANCE.configure(this)
        configureView()
        val customPracticeInteractorInput2: CustomPracticeInteractorInput = interactor
        if (customPracticeInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        customPracticeInteractorInput = customPracticeInteractorInput2
        customPracticeInteractorInput.initialize()
    }
    fun configure(interactor: CustomPracticeInteractorInput, router: CustomPracticeRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val ActivityCustomPracticeBinding activityCustomPracticeBinding
        val customPracticeActivity: CustomPracticeActivity = this
        val dip2px: Int = UIHelper.dip2px(customPracticeActivity, 6.0f)
        val dip2px2: Int = UIHelper.dip2px(customPracticeActivity, 24.0f)
        val dip2px3: Int = UIHelper.dip2px(customPracticeActivity, 48.0f)
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = binding
        val searchPromptItemAdapter: SearchPromptItemAdapter = null
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val decorView: View = getWindow().getDecorView()
        val onApplyWindowInsetsListener: OnApplyWindowInsetsListener = OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = CustomPracticeActivity.configureView$lambda$0$0(ActivityCustomPracticeBinding.this, dip2px3, dip2px2, this, dip2px, view, windowInsetsCompat)
        return configureView$lambda$0$0
        }
        val activityCustomPracticeBinding3: ActivityCustomPracticeBinding = activityCustomPracticeBinding
        ViewCompat.setOnApplyWindowInsetsListener(decorView, onApplyWindowInsetsListener)
        activityCustomPracticeBinding3.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CustomPracticeActivity.configureView$lambda$0$1(CustomPracticeActivity.this, view)
        })
        activityCustomPracticeBinding3.historyButton.setBackground(BackgroundFactory.INSTANCE.greenButton(customPracticeActivity, 16.0f, 1.0f))
        activityCustomPracticeBinding3.historyButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CustomPracticeActivity.configureView$lambda$0$2(CustomPracticeActivity.this, view)
        })
        activityCustomPracticeBinding3.startGeneratedAiContentButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, customPracticeActivity, 0.0f, 0.0f, 6, null))
        activityCustomPracticeBinding3.generatedAiContentClickableArea.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CustomPracticeActivity.configureView$lambda$0$3(CustomPracticeActivity.this, view)
        })
        activityCustomPracticeBinding3.startGeneratedAiContentButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CustomPracticeActivity.configureView$lambda$0$4(CustomPracticeActivity.this, view)
        })
        activityCustomPracticeBinding3.searchTextInput.addTextChangedListener(TextWatcher() {             override // android.text.TextWatcher
        void beforeTextChanged(CharSequence s, int start, int count, int after) {
        override // android.text.TextWatcher
        void onTextChanged(CharSequence s, int start, int before, int count) {
        override // android.text.TextWatcher
        void afterTextChanged(Editable s) {
        CustomPracticeInteractorInput customPracticeInteractorInput
        String str
        customPracticeInteractorInput = CustomPracticeActivity.interactor
        if (customPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        customPracticeInteractorInput = null
        if (s == null || (str = s.toString()) == null) {
        str = ""
        customPracticeInteractorInput.searchTextChanged(str)
        })
        activityCustomPracticeBinding3.searchTextInput.setOnEditorActionListener(TextView.OnEditorActionListener() {             override // android.widget.TextView.OnEditorActionListener
        boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        boolean configureView$lambda$0$5
        configureView$lambda$0$5 = CustomPracticeActivity.configureView$lambda$0$5(CustomPracticeActivity.this, activityCustomPracticeBinding3, textView, i, keyEvent)
        return configureView$lambda$0$5
        })
        activityCustomPracticeBinding3.sendRequestButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CustomPracticeActivity.configureView$lambda$0$6(CustomPracticeActivity.this, activityCustomPracticeBinding3, view)
        })
        activityCustomPracticeBinding3.clearTextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        CustomPracticeActivity.configureView$lambda$0$7(CustomPracticeActivity.this, view)
        })
        activityCustomPracticeBinding3.searchTypeTabLayout.setOnTabSelectedListener(Function2() {             override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit configureView$lambda$0$8
        configureView$lambda$0$8 = CustomPracticeActivity.configureView$lambda$0$8(ActivityCustomPracticeBinding.this, this, ((Integer) obj).intValue(), (CustomTabLayout.TabItem) obj2)
        return configureView$lambda$0$8
        })
        activityCustomPracticeBinding3.searchHistoryRecyclerView.setLayoutManager(LinearLayoutManager(customPracticeActivity))
        searchHistoryItemAdapter = SearchHistoryItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$9
        configureView$lambda$0$9 = CustomPracticeActivity.configureView$lambda$0$9(ActivityCustomPracticeBinding.this, this, (SearchHistoryItem) obj)
        return configureView$lambda$0$9
        })
        val recyclerView: RecyclerView = activityCustomPracticeBinding3.searchHistoryRecyclerView
        val searchHistoryItemAdapter: SearchHistoryItemAdapter = searchHistoryItemAdapter
        if (searchHistoryItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("searchHistoryItemAdapter")
        searchHistoryItemAdapter = null
        recyclerView.setAdapter(searchHistoryItemAdapter)
        activityCustomPracticeBinding3.searchHistoryRecyclerView.addOnScrollListener(RecyclerView.OnScrollListener() {             override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
        CustomPracticeInteractorInput customPracticeInteractorInput
        CustomPracticeInteractorInput customPracticeInteractorInput2
        super.onScrolled(recyclerView2, dx, dy)
        val customPracticeInteractorInput3: CustomPracticeInteractorInput = null
        if (dy > 0) {
        customPracticeInteractorInput2 = CustomPracticeActivity.interactor
        if (customPracticeInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        customPracticeInteractorInput2 = null
        customPracticeInteractorInput2.onHistoryScrolledUp()
        val layoutManager: LayoutManager = recyclerView2.getLayoutManager()
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager")
        val linearLayoutManager: LinearLayoutManager = (LinearLayoutManager) layoutManager
        customPracticeInteractorInput = CustomPracticeActivity.interactor
        if (customPracticeInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        customPracticeInteractorInput3 = customPracticeInteractorInput
        customPracticeInteractorInput3.checkNewPageNeeded(linearLayoutManager.findLastVisibleItemPosition())
        })
        promptsTopAdapter = SearchPromptItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$10
        configureView$lambda$0$10 = CustomPracticeActivity.configureView$lambda$0$10(ActivityCustomPracticeBinding.this, this, (SearchPromptItem) obj)
        return configureView$lambda$0$10
        })
        activityCustomPracticeBinding3.promptsRecyclerViewTop.setLayoutManager(LinearLayoutManager(customPracticeActivity, 0, false))
        activityCustomPracticeBinding3.promptsRecyclerViewTop.addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(customPracticeActivity, 12.0f), false, 5, null))
        val recyclerView2: RecyclerView = activityCustomPracticeBinding3.promptsRecyclerViewTop
        val searchPromptItemAdapter2: SearchPromptItemAdapter = promptsTopAdapter
        if (searchPromptItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("promptsTopAdapter")
        searchPromptItemAdapter2 = null
        recyclerView2.setAdapter(searchPromptItemAdapter2)
        promptsBottomAdapter = SearchPromptItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$11
        configureView$lambda$0$11 = CustomPracticeActivity.configureView$lambda$0$11(ActivityCustomPracticeBinding.this, this, (SearchPromptItem) obj)
        return configureView$lambda$0$11
        })
        activityCustomPracticeBinding3.promptsRecyclerViewBottom.setLayoutManager(LinearLayoutManager(customPracticeActivity, 0, false))
        activityCustomPracticeBinding3.promptsRecyclerViewBottom.addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(customPracticeActivity, 12.0f), false, 5, null))
        val recyclerView3: RecyclerView = activityCustomPracticeBinding3.promptsRecyclerViewBottom
        val searchPromptItemAdapter3: SearchPromptItemAdapter = promptsBottomAdapter
        if (searchPromptItemAdapter3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("promptsBottomAdapter")
        } else {
        searchPromptItemAdapter = searchPromptItemAdapter3
        recyclerView3.setAdapter(searchPromptItemAdapter)
    }
    private var isVisible: Boolean
    private var i4: Int
    private var insets2: Insets
    private var topButtonsContainer: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var root: ConstraintLayout
    private var constraintLayout2: ConstraintLayout
    private var searchHistoryRecyclerView: RecyclerView
    private var recyclerView: RecyclerView
    private var promptsRecyclerViewBottom: RecyclerView
    private var recyclerView2: RecyclerView
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var insets: return
    private var root2: ConstraintLayout
    private var constraintLayout3: ConstraintLayout
    private var searchHistoryRecyclerView2: RecyclerView
    private var recyclerView3: RecyclerView
    private var promptsRecyclerViewBottom2: RecyclerView
    private var recyclerView4: RecyclerView
    private var insets: return
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var false: return
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var true: return
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var searchTypeTabLayout: CustomTabLayout
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var searchHistoryRecyclerView: RecyclerView
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var promptsRecyclerViewTop: RecyclerView
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    private var promptsRecyclerViewBottom: RecyclerView
    private var customPracticeInteractorInput: CustomPracticeInteractorInput
    fun close(): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.close()
    }
    fun displayHistoryItems(historyItems: List<SearchHistoryItem>): Unit {
        val searchHistoryItemAdapter: SearchHistoryItemAdapter = searchHistoryItemAdapter
        if (searchHistoryItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("searchHistoryItemAdapter")
        searchHistoryItemAdapter = null
        searchHistoryItemAdapter.submitList(historyItems)
    }
    fun displayPaywall(): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openPaywall(paywallResultLauncher)
    }
    fun displayWinbackOffer(): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openWinbackOffer(paywallResultLauncher)
    }
    fun displayChatPractice(chatId: Int, chatDifficulty: String): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openChatPractice(practiceResultLauncher, chatId, chatDifficulty)
    }
    fun displayGrammarExercise(aiContentId: Int): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openGrammarExercise(grammarExerciseResultLauncher, aiContentId)
    }
    fun displayGrammarSpeaking(aiContentId: Int): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openGrammarSpeaking(practiceResultLauncher, aiContentId)
    }
    fun displayPhrasePack(packId: Int): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openPhrasePack(practiceResultLauncher, packId)
    }
    fun displayWordsPractice(selectedWords: List<Integer>): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openWordsPractice(practiceResultLauncher, selectedWords)
    }
    fun displayWordsToLearn(aiContentId: Int): Unit {
        val customPracticeRouterInput: CustomPracticeRouterInput = router
        if (customPracticeRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        customPracticeRouterInput = null
        customPracticeRouterInput.openWordsToLearn(wordsToLearnResultLauncher, aiContentId)
    }
    fun displaySkeletonVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        val root: ShimmerLayout = activityCustomPracticeBinding.skeletonView.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        root.setVisibility(show ? 0 : 8)
    }
    fun displayGeneratedAiContentData(data: AiContentDisplayData, available: Boolean): Unit {
        val customPracticeActivity: CustomPracticeActivity = this
        val dip2px: Int = UIHelper.dip2px(customPracticeActivity, 132.0f)
        val dip2px2: Int = UIHelper.dip2px(customPracticeActivity, 200.0f)
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        if (data.getType() == AiContentType.AI_CHAT) {
        val generatedAiContentLogo: ImageView = activityCustomPracticeBinding.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo, "generatedAiContentLogo")
        val imageView: ImageView = generatedAiContentLogo
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = dip2px2
        layoutParams.width = dip2px2
        imageView.setLayoutParams(layoutParams)
        val generatedAiContentLogo2: ImageView = activityCustomPracticeBinding.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo2, "generatedAiContentLogo")
        DownloadImageTask.execute$default(DownloadImageTask(generatedAiContentLogo2), data.getImage(), null, 2, null)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        } else {
        val generatedAiContentLogo3: ImageView = activityCustomPracticeBinding.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo3, "generatedAiContentLogo")
        val imageView2: ImageView = generatedAiContentLogo3
        val layoutParams2: LayoutParams = imageView2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = dip2px
        layoutParams2.width = dip2px
        imageView2.setLayoutParams(layoutParams2)
        activityCustomPracticeBinding.generatedAiContentLogo.setImageResource(data.getType().getCoverImage())
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        activityCustomPracticeBinding.generatedAiContentTypeIcon.setImageResource(data.getType().getInactiveIcon())
        activityCustomPracticeBinding.generatedAiContentTypeText.setText(data.getType().getTitleRes())
        activityCustomPracticeBinding.generatedAiContentTitle.setText(data.getTitle())
        activityCustomPracticeBinding.generatedAiContentProgress.setDashCount(data.getTotal())
        if (data.getStarted()) {
        val generatedAiContentProgress: DashedCircularProgressView = activityCustomPracticeBinding.generatedAiContentProgress
        Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress, "generatedAiContentProgress")
        generatedAiContentProgress.setVisibility(0)
        val generatedAiContentGoalsStar: ImageView = activityCustomPracticeBinding.generatedAiContentGoalsStar
        Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar, "generatedAiContentGoalsStar")
        generatedAiContentGoalsStar.setVisibility(0)
        activityCustomPracticeBinding.generatedAiContentProgress.setProgress(data.getCompleted())
        activityCustomPracticeBinding.generatedAiContentGoalsStar.setImageResource(data.getCompleted() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label03_70)
        } else {
        val generatedAiContentProgress2: DashedCircularProgressView = activityCustomPracticeBinding.generatedAiContentProgress
        Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress2, "generatedAiContentProgress")
        generatedAiContentProgress2.setVisibility(8)
        val generatedAiContentGoalsStar2: ImageView = activityCustomPracticeBinding.generatedAiContentGoalsStar
        Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar2, "generatedAiContentGoalsStar")
        generatedAiContentGoalsStar2.setVisibility(8)
        if (available) {
        val startGeneratedAiContentButtonLockIcon: ImageView = activityCustomPracticeBinding.startGeneratedAiContentButtonLockIcon
        Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon, "startGeneratedAiContentButtonLockIcon")
        startGeneratedAiContentButtonLockIcon.setVisibility(8)
        activityCustomPracticeBinding.startGeneratedAiContentButtonText.setText(data.getStarted() ? R.string.common_continue : R.string.personalizing_button_start)
        return
        val startGeneratedAiContentButtonLockIcon2: ImageView = activityCustomPracticeBinding.startGeneratedAiContentButtonLockIcon
        Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon2, "startGeneratedAiContentButtonLockIcon")
        startGeneratedAiContentButtonLockIcon2.setVisibility(0)
        activityCustomPracticeBinding.startGeneratedAiContentButtonText.setText(R.string.screen_journey_unlock)
    }
    fun displayGeneratedAiContentVisibility(show: Boolean, animate: Boolean): Unit {
        val dip2px: Int = show ? UIHelper.dip2px(this, 246.0f) : 0
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = null
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        if (activityCustomPracticeBinding.generatedAiContentContainer.getHeight() == dip2px) {
        return
        if (animate) {
        val activityCustomPracticeBinding3: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding2 = activityCustomPracticeBinding3
        val ofInt: ValueAnimator = ValueAnimator.ofInt(activityCustomPracticeBinding2.generatedAiContentContainer.getHeight(), dip2px)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {                 override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        CustomPracticeActivity.displayGeneratedAiContentVisibility$lambda$0(CustomPracticeActivity.this, valueAnimator)
        })
        ofInt.setDuration(250L)
        ofInt.start()
        return
        val activityCustomPracticeBinding4: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding2 = activityCustomPracticeBinding4
        val generatedAiContentContainer: ConstraintLayout = activityCustomPracticeBinding2.generatedAiContentContainer
        Intrinsics.checkNotNullExpressionValue(generatedAiContentContainer, "generatedAiContentContainer")
        val constraintLayout: ConstraintLayout = generatedAiContentContainer
        val layoutParams: LayoutParams = constraintLayout.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = dip2px
        constraintLayout.setLayoutParams(layoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
    private var activityCustomPracticeBinding: ActivityCustomPracticeBinding
    private var generatedAiContentContainer: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var layoutParams: LayoutParams
    private var animatedValue: Any
    fun displaySendButtonVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = null
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = binding
        if (show) {
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val sendRequestButton: ImageView = activityCustomPracticeBinding.sendRequestButton
        Intrinsics.checkNotNullExpressionValue(sendRequestButton, "sendRequestButton")
        ViewExtKt.visible$default(sendRequestButton, false, 0L, 3, null)
        return
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val sendRequestButton2: ImageView = activityCustomPracticeBinding.sendRequestButton
        Intrinsics.checkNotNullExpressionValue(sendRequestButton2, "sendRequestButton")
        ViewExtKt.gone$default(sendRequestButton2, false, 0L, 3, null)
    }
    fun displaySearchTypeIcon(type: AiTabLayoutItemType): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        activityCustomPracticeBinding.searchTypeIcon.setImageResource(type.getAiContentType().getActiveIcon())
    }
    fun displaySearchTypeTab(type: AiTabLayoutItemType): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        activityCustomPracticeBinding.searchTypeTabLayout.selectTab(type.getTabPosition(), false, false)
    }
    fun displayTopPromptItems(items: List<SearchPromptItem>): Unit {
        val searchPromptItemAdapter: SearchPromptItemAdapter = promptsTopAdapter
        if (searchPromptItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("promptsTopAdapter")
        searchPromptItemAdapter = null
        searchPromptItemAdapter.submitList(items, Runnable() {             override // java.lang.Runnable
        void run() {
        CustomPracticeActivity.displayTopPromptItems$lambda$0(CustomPracticeActivity.this)
        })
    }
    private var activityCustomPracticeBinding: ActivityCustomPracticeBinding
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        CustomPracticeActivity.displayTopPromptItems$lambda$0$0(CustomPracticeActivity.this)
    }
    private var activityCustomPracticeBinding: ActivityCustomPracticeBinding
    fun displayBottomPromptItems(items: List<SearchPromptItem>): Unit {
        val searchPromptItemAdapter: SearchPromptItemAdapter = promptsBottomAdapter
        if (searchPromptItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("promptsBottomAdapter")
        searchPromptItemAdapter = null
        searchPromptItemAdapter.submitList(items, Runnable() {             override // java.lang.Runnable
        void run() {
        CustomPracticeActivity.displayBottomPromptItems$lambda$0(CustomPracticeActivity.this)
        })
    }
    private var activityCustomPracticeBinding: ActivityCustomPracticeBinding
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        CustomPracticeActivity.displayBottomPromptItems$lambda$0$0(CustomPracticeActivity.this)
    }
    private var activityCustomPracticeBinding: ActivityCustomPracticeBinding
    fun displaySearchText(text: String): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = null
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        activityCustomPracticeBinding.searchTextInput.setText(text)
        val activityCustomPracticeBinding3: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding2 = activityCustomPracticeBinding3
        activityCustomPracticeBinding2.searchTextInput.setSelection(text.length())
    }
    fun displayNotFoundVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        val notFoundTextView: TextView = activityCustomPracticeBinding.notFoundTextView
        Intrinsics.checkNotNullExpressionValue(notFoundTextView, "notFoundTextView")
        notFoundTextView.setVisibility(show ? 0 : 8)
    }
    fun displaySearchNotFoundText(searchTerm: String): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        activityCustomPracticeBinding.notFoundTextView.setText(getString(R.string.screen_speak_search_no_results, Object[]{searchTerm}))
        displayNotFoundVisibility(true)
    }
    fun displayShowKeyboard(): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        val searchTextInput: EditText = activityCustomPracticeBinding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput")
        ViewExtKt.showKeyboard(searchTextInput)
    }
    fun displayHideKeyboard(): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        val searchTextInput: EditText = activityCustomPracticeBinding.searchTextInput
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput")
        ViewExtKt.hideKeyboard(searchTextInput)
    }
    fun displayHistoryButtonVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = null
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = binding
        if (show) {
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val historyButton: ImageButton = activityCustomPracticeBinding.historyButton
        Intrinsics.checkNotNullExpressionValue(historyButton, "historyButton")
        ViewExtKt.visible$default(historyButton, false, 0L, 3, null)
        return
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val historyButton2: ImageButton = activityCustomPracticeBinding.historyButton
        Intrinsics.checkNotNullExpressionValue(historyButton2, "historyButton")
        ViewExtKt.gone$default(historyButton2, false, 0L, 3, null)
    }
    fun displayHistoryItemsVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        val searchHistoryRecyclerView: RecyclerView = activityCustomPracticeBinding.searchHistoryRecyclerView
        Intrinsics.checkNotNullExpressionValue(searchHistoryRecyclerView, "searchHistoryRecyclerView")
        searchHistoryRecyclerView.setVisibility(show ? 0 : 8)
    }
    fun displayTopPromptsVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        val promptsRecyclerViewTop: RecyclerView = activityCustomPracticeBinding.promptsRecyclerViewTop
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewTop, "promptsRecyclerViewTop")
        promptsRecyclerViewTop.setVisibility(show ? 0 : 8)
    }
    fun displayBottomPromptsVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = null
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = binding
        if (show) {
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val promptsRecyclerViewBottom: RecyclerView = activityCustomPracticeBinding.promptsRecyclerViewBottom
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewBottom, "promptsRecyclerViewBottom")
        ViewExtKt.visible$default(promptsRecyclerViewBottom, false, 0L, 3, null)
        return
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val promptsRecyclerViewBottom2: RecyclerView = activityCustomPracticeBinding.promptsRecyclerViewBottom
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewBottom2, "promptsRecyclerViewBottom")
        ViewExtKt.gone$default(promptsRecyclerViewBottom2, false, 0L, 3, null)
    }
    fun displaySearchTypeVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding = null
        val searchTypeContainer: ConstraintLayout = activityCustomPracticeBinding.searchTypeContainer
        Intrinsics.checkNotNullExpressionValue(searchTypeContainer, "searchTypeContainer")
        searchTypeContainer.setVisibility(show ? 0 : 8)
    }
    fun displaySearchErrorState(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = null
        if (show) {
        val drawable: Drawable = AppCompatResources.getDrawable(this, R.drawable.speak_search_border_gradient_red)
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding2 = null
        activityCustomPracticeBinding2.searchBorder.setBorderDrawable(drawable)
        val activityCustomPracticeBinding3: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding3
        activityCustomPracticeBinding.searchGlow.setImageResource(R.drawable.speak_search_glow_red)
        return
        val drawable2: Drawable = AppCompatResources.getDrawable(this, R.drawable.speak_search_border_gradient_green)
        val activityCustomPracticeBinding4: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityCustomPracticeBinding4 = null
        activityCustomPracticeBinding4.searchBorder.setBorderDrawable(drawable2)
        val activityCustomPracticeBinding5: ActivityCustomPracticeBinding = binding
        if (activityCustomPracticeBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding5
        activityCustomPracticeBinding.searchGlow.setImageResource(R.drawable.speak_search_glow_green)
    }
    fun displayClearButtonVisibility(show: Boolean): Unit {
        val activityCustomPracticeBinding: ActivityCustomPracticeBinding = null
        val activityCustomPracticeBinding2: ActivityCustomPracticeBinding = binding
        if (show) {
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val clearTextButton: ImageView = activityCustomPracticeBinding.clearTextButton
        Intrinsics.checkNotNullExpressionValue(clearTextButton, "clearTextButton")
        ViewExtKt.visible$default(clearTextButton, false, 0L, 3, null)
        return
        if (activityCustomPracticeBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityCustomPracticeBinding = activityCustomPracticeBinding2
        val clearTextButton2: ImageView = activityCustomPracticeBinding.clearTextButton
        Intrinsics.checkNotNullExpressionValue(clearTextButton2, "clearTextButton")
        ViewExtKt.gone$default(clearTextButton2, false, 0L, 3, null)
    }
}
