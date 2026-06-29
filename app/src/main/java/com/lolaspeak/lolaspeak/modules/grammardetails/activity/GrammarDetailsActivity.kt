package com.lolaspeak.lolaspeak.modules.grammardetails.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarDetailsBinding
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.grammardetails.GrammarDetailsConfigurator
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsHeaderAdapter
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsItemAdapter
import com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractorInput
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem
import com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.io.Serializable
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
class GrammarDetailsActivity : LocalizedActivity implements GrammarDetailsActivityInput {
    private var k: ,
    private val ASSIGNMENT_TEXT: String
    private val GRAMMAR_TASK: String
    private val IMPROVED_INDICES_EXTRA: String
    private val INCORRECT_MEANING_EXTRA: String
    private val MISTAKE_INDICES_EXTRA: String
    private val ORIGINAL_TEXT_ENGLISH_EXTRA: String
    private val ORIGINAL_TEXT_EXTRA: String
    private val RECOGNIZED_TEXT_EXTRA: String
    private val TARGET_TEXT_EXTRA: String
    private var binding: ActivityGrammarDetailsBinding
    private var interactor: GrammarDetailsInteractorInput
    private var router: GrammarDetailsRouterInput
    private val wordsCollectionSelectorLauncher: ActivityResultLauncher<Intent>
    fun GrammarDetailsActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        GrammarDetailsActivity.wordsCollectionSelectorLauncher$lambda$0(GrammarDetailsActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        wordsCollectionSelectorLauncher = registerForActivityResult
    }
    private var data: Intent
    private var intExtra: Int
    private var data2: Intent
    private var serializableExtra: Serializable
    private var grammarDetailsInteractorInput: GrammarDetailsInteractorInput
    private var wordsCollectionKind: WordsCollectionKind
    private var grammarDetailsInteractorInput2: GrammarDetailsInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityGrammarDetailsBinding = ActivityGrammarDetailsBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val grammarDetailsInteractorInput: GrammarDetailsInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        GrammarDetailsConfigurator.INSTANCE.configure(this)
        configureView()
        val grammarDetailsInteractorInput2: GrammarDetailsInteractorInput = interactor
        if (grammarDetailsInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        grammarDetailsInteractorInput = grammarDetailsInteractorInput2
        grammarDetailsInteractorInput.initialize()
    }
    fun configure(interactor: GrammarDetailsInteractorInput, router: GrammarDetailsRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityGrammarDetailsBinding: ActivityGrammarDetailsBinding = binding
        val activityGrammarDetailsBinding2: ActivityGrammarDetailsBinding = null
        if (activityGrammarDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarDetailsBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityGrammarDetailsBinding.grammarDetailsRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = GrammarDetailsActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val activityGrammarDetailsBinding3: ActivityGrammarDetailsBinding = binding
        if (activityGrammarDetailsBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarDetailsBinding3 = null
        val grammarDetailsActivity: GrammarDetailsActivity = this
        activityGrammarDetailsBinding3.grammarDetailsRecyclerView.setLayoutManager(LinearLayoutManager(grammarDetailsActivity))
        val activityGrammarDetailsBinding4: ActivityGrammarDetailsBinding = binding
        if (activityGrammarDetailsBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarDetailsBinding4 = null
        activityGrammarDetailsBinding4.grammarDetailsRecyclerView.setItemAnimator(null)
        val activityGrammarDetailsBinding5: ActivityGrammarDetailsBinding = binding
        if (activityGrammarDetailsBinding5 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityGrammarDetailsBinding2 = activityGrammarDetailsBinding5
        activityGrammarDetailsBinding2.grammarDetailsRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(UIHelper.dip2px(grammarDetailsActivity, 16.0f), 0, true, 2, null))
    }
    private var insets2: Insets
    private var insets: return
    fun close(): Unit {
        val grammarDetailsRouterInput: GrammarDetailsRouterInput = router
        if (grammarDetailsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarDetailsRouterInput = null
        grammarDetailsRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityGrammarDetailsBinding: ActivityGrammarDetailsBinding = binding
        if (activityGrammarDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarDetailsBinding = null
        activityGrammarDetailsBinding.loader.setVisibility(visible ? 0 : 8)
    }
    fun displayGrammarDetails(originalText: String, recognizedText: String, correctedText: String, incorrectMeaning: Boolean, source: Source, mistakeIndices: List<WordIndex>, improvedIndices: List<WordIndex>, grammarDetailsItems: List<GrammarDetailsItem>): Unit {
        int i
        if (source == Source.BUDDY) {
        i = R.string.screen_study_buddy_mistake_details
        } else {
        i = R.string.chats_conversation_free_speaking_grammar_details_header
        val grammarDetailsHeaderAdapter: GrammarDetailsHeaderAdapter = GrammarDetailsHeaderAdapter(i, originalText, recognizedText, correctedText, incorrectMeaning, mistakeIndices, improvedIndices, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayGrammarDetails$lambda$0
        displayGrammarDetails$lambda$0 = GrammarDetailsActivity.displayGrammarDetails$lambda$0(GrammarDetailsActivity.this)
        return displayGrammarDetails$lambda$0
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayGrammarDetails$lambda$1
        displayGrammarDetails$lambda$1 = GrammarDetailsActivity.displayGrammarDetails$lambda$1(GrammarDetailsActivity.this)
        return displayGrammarDetails$lambda$1
        })
        val grammarDetailsItemAdapter: GrammarDetailsItemAdapter = GrammarDetailsItemAdapter(grammarDetailsItems)
        val activityGrammarDetailsBinding: ActivityGrammarDetailsBinding = binding
        if (activityGrammarDetailsBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityGrammarDetailsBinding = null
        activityGrammarDetailsBinding.grammarDetailsRecyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) RecyclerView.Adapter[]{grammarDetailsHeaderAdapter, grammarDetailsItemAdapter}))
    }
    private var grammarDetailsInteractorInput: GrammarDetailsInteractorInput
    private var grammarDetailsInteractorInput: GrammarDetailsInteractorInput
    fun displayWordsCollectionSelector(): Unit {
        val grammarDetailsRouterInput: GrammarDetailsRouterInput = router
        if (grammarDetailsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarDetailsRouterInput = null
        grammarDetailsRouterInput.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }
    fun displayFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val grammarDetailsRouterInput: GrammarDetailsRouterInput = router
        if (grammarDetailsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        grammarDetailsRouterInput = null
        grammarDetailsRouterInput.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }
}
