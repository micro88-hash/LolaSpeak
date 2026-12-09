package com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWordsCollectionListBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.WordsCollectionListConfigurator
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.adapters.WordsCollectionListAdapter
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractorInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouterInput

class WordsCollectionListActivity : LocalizedActivity(), WordsCollectionListActivityInput {

    private lateinit var interactor: WordsCollectionListInteractorInput
    private lateinit var router: WordsCollectionListRouterInput
    private lateinit var binding: ActivityWordsCollectionListBinding
    private lateinit var wordsCollectionListAdapter: WordsCollectionListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWordsCollectionListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WordsCollectionListConfigurator.configure(this)
        configureView()
        interactor.onCreate()
    }

    fun configure(
        interactor: WordsCollectionListInteractorInput,
        router: WordsCollectionListRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.collectionsRecyclerView) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, systemBars.top, v.paddingRight, systemBars.bottom)
            insets
        }
        val headerAdapter = GenericListHeaderAdapter {
            interactor.close()
        }
        headerAdapter.setTitleText(getString(R.string.words_collections_selector_header))
        headerAdapter.setCloseButtonType(GenericListHeaderAdapter.CloseButtonType.CROSS)
        binding.collectionsRecyclerView.itemAnimator = null
        val gridLayoutManager = GridLayoutManager(this, 2, GridLayoutManager.VERTICAL, false)
        gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int {
                return if (position == 0) 2 else 1
            }
        }
        binding.collectionsRecyclerView.layoutManager = gridLayoutManager
        wordsCollectionListAdapter = WordsCollectionListAdapter { item ->
            binding.collectionsRecyclerView.performHapticFeedback()
            interactor.requestWordsCollectionItem(item)
        }
        binding.collectionsRecyclerView.adapter = ConcatAdapter(headerAdapter, wordsCollectionListAdapter)
    }

    override fun onResume() {
        super.onResume()
        interactor.onResume()
    }

    override fun close() {
        router.close()
    }

    override fun displayLoaderState(visible: Boolean) {
        binding.loader.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayWordsCollectionsList(items: List<WordsCollectionListItem>) {
        wordsCollectionListAdapter.submitList(items)
    }

    override fun displayWordsCollectionAdd() {
        router.openWordsCollectionAdd()
    }

    override fun displayWordsList(
        wordsCollectionKind: WordsCollectionKind,
        packId: Int,
        packTitle: String,
        packCover: String,
        packEmoji: String,
        difficulty: String,
        wordsCount: Int
    ) {
        router.openWordsList(
            wordsCollectionKind,
            packId,
            packTitle,
            packCover,
            packEmoji,
            difficulty,
            wordsCount
        )
    }

    override fun displayActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int) {
        val intent = Intent()
        intent.putExtra(WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
        intent.putExtra(WORDS_USER_PACK_ID_EXTRA, packId)
        setResult(RESULT_OK, intent)
    }

    companion object {
        const val ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA"
        const val WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA"
        const val WORDS_USER_PACK_ID_EXTRA = "WORDS_USER_PACK_ID_EXTRA"
    }
}
