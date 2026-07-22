package com.lolaspeak.lolaspeak.modules.grammardetails.activity

import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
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
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

class GrammarDetailsActivity : LocalizedActivity(), GrammarDetailsActivityInput {

    private lateinit var interactor: GrammarDetailsInteractorInput
    private lateinit var router: GrammarDetailsRouterInput
    private lateinit var binding: ActivityGrammarDetailsBinding

    private val wordsCollectionSelectorLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK && result.data != null) {
                val packId = result.data!!.getIntExtra(WordsCollectionListActivity.WORDS_USER_PACK_ID_EXTRA, 0)
                val collectionKind = result.data!!.getSerializableExtra(WordsCollectionListActivity.WORDS_COLLECTION_KIND_EXTRA) as? WordsCollectionKind
                if (collectionKind != null) {
                    interactor.requestFavoritesAdd(collectionKind, packId)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrammarDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        GrammarDetailsConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(interactor: GrammarDetailsInteractorInput, router: GrammarDetailsRouterInput) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.grammarDetailsRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        binding.grammarDetailsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.grammarDetailsRecyclerView.itemAnimator = null
        binding.grammarDetailsRecyclerView.addItemDecoration(
            RecyclerViewSpacerItemDecoration(UIHelper.dip2px(this, 16f), 0, true)
        )
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayGrammarDetails(
        originalText: String,
        recognizedText: String,
        correctedText: String,
        incorrectMeaning: Boolean,
        source: Source,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>,
        grammarDetailsItems: List<GrammarDetailsItem>
    ) {
        val titleRes = if (source == Source.BUDDY) {
            R.string.screen_study_buddy_mistake_details
        } else {
            R.string.chats_conversation_free_speaking_grammar_details_header
        }
        val headerAdapter = GrammarDetailsHeaderAdapter(
            titleRes,
            originalText,
            recognizedText,
            correctedText,
            incorrectMeaning,
            mistakeIndices,
            improvedIndices,
            { interactor.requestToClose() },
            { interactor.requestWordsCollectionSelector() }
        )
        val itemAdapter = GrammarDetailsItemAdapter(grammarDetailsItems)
        binding.grammarDetailsRecyclerView.adapter = ConcatAdapter(headerAdapter, itemAdapter)
    }

    override fun displayWordsCollectionSelector() {
        router.openWordsCollectionSelector(wordsCollectionSelectorLauncher)
    }

    override fun displayFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        router.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId)
    }

    companion object {
        const val ORIGINAL_TEXT_EXTRA = "ORIGINAL_TEXT_EXTRA"
        const val ORIGINAL_TEXT_ENGLISH_EXTRA = "ORIGINAL_TEXT_ENGLISH_EXTRA"
        const val TARGET_TEXT_EXTRA = "TARGET_TEXT_EXTRA"
        const val RECOGNIZED_TEXT_EXTRA = "RECOGNIZED_TEXT_EXTRA"
        const val MISTAKE_INDICES_EXTRA = "MISTAKE_INDICES_EXTRA"
        const val IMPROVED_INDICES_EXTRA = "IMPROVED_INDICES_EXTRA"
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val INCORRECT_MEANING_EXTRA = "INCORRECT_MEANING_EXTRA"
        const val GRAMMAR_TASK = "GRAMMAR_TASK"
        const val ASSIGNMENT_TEXT = "ASSIGNMENT_TEXT"
    }
}
