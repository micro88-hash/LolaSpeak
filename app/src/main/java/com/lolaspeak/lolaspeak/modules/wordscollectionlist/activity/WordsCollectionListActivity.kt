package com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityWordsCollectionListBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.WordsCollectionListConfigurator
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.adapters.WordsCollectionListAdapter
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.interactor.WordsCollectionListInteractorInput
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.model.WordsCollectionListItem
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.router.WordsCollectionListRouterInput
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class WordsCollectionListActivity : LocalizedActivity implements WordsCollectionListActivityInput {
    private var k: ,
    private val WORDS_COLLECTION_KIND_EXTRA: String
    private val WORDS_USER_PACK_ID_EXTRA: String
    private var binding: ActivityWordsCollectionListBinding
    private var interactor: WordsCollectionListInteractorInput
    private var router: WordsCollectionListRouterInput
    private var wordsCollectionListAdapter: WordsCollectionListAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWordsCollectionListBinding = ActivityWordsCollectionListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val wordsCollectionListInteractorInput: WordsCollectionListInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        WordsCollectionListConfigurator.INSTANCE.configure(this)
        configureView()
        val wordsCollectionListInteractorInput2: WordsCollectionListInteractorInput = interactor
        if (wordsCollectionListInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsCollectionListInteractorInput = wordsCollectionListInteractorInput2
        wordsCollectionListInteractorInput.onCreate()
    }
    fun configure(interactor: WordsCollectionListInteractorInput, router: WordsCollectionListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityWordsCollectionListBinding: ActivityWordsCollectionListBinding = binding
        val wordsCollectionListAdapter: WordsCollectionListAdapter = null
        if (activityWordsCollectionListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityWordsCollectionListBinding.collectionsRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = WordsCollectionListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val genericListHeaderAdapter: GenericListHeaderAdapter = GenericListHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$1
        configureView$lambda$1 = WordsCollectionListActivity.configureView$lambda$1(WordsCollectionListActivity.this)
        return configureView$lambda$1
        })
        val string: String = getString(R.string.words_collections_selector_header)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        genericListHeaderAdapter.setTitleText(string)
        genericListHeaderAdapter.setCloseButtonType(GenericListHeaderAdapter.CloseButtonType.CROSS)
        val activityWordsCollectionListBinding2: ActivityWordsCollectionListBinding = binding
        if (activityWordsCollectionListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionListBinding2 = null
        activityWordsCollectionListBinding2.collectionsRecyclerView.setItemAnimator(null)
        val gridLayoutManager: GridLayoutManager = GridLayoutManager((Context) this, 2, 1, false)
        gridLayoutManager.setSpanSizeLookup(GridLayoutManager.SpanSizeLookup() {             override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        int getSpanSize(int position) {
        val position: return == 0 ? 2 : 1
        })
        val activityWordsCollectionListBinding3: ActivityWordsCollectionListBinding = binding
        if (activityWordsCollectionListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionListBinding3 = null
        activityWordsCollectionListBinding3.collectionsRecyclerView.setLayoutManager(gridLayoutManager)
        wordsCollectionListAdapter = WordsCollectionListAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$2
        configureView$lambda$2 = WordsCollectionListActivity.configureView$lambda$2(WordsCollectionListActivity.this, (WordsCollectionListItem) obj)
        return configureView$lambda$2
        })
        val activityWordsCollectionListBinding4: ActivityWordsCollectionListBinding = binding
        if (activityWordsCollectionListBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionListBinding4 = null
        val recyclerView: RecyclerView = activityWordsCollectionListBinding4.collectionsRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        adapterArr[0] = genericListHeaderAdapter
        val wordsCollectionListAdapter2: WordsCollectionListAdapter = wordsCollectionListAdapter
        if (wordsCollectionListAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("wordsCollectionListAdapter")
        } else {
        wordsCollectionListAdapter = wordsCollectionListAdapter2
        adapterArr[1] = wordsCollectionListAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var wordsCollectionListInteractorInput: WordsCollectionListInteractorInput
    private var activityWordsCollectionListBinding: ActivityWordsCollectionListBinding
    private var wordsCollectionListInteractorInput: WordsCollectionListInteractorInput
    private var collectionsRecyclerView: RecyclerView
    private var wordsCollectionListInteractorInput2: WordsCollectionListInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val wordsCollectionListInteractorInput: WordsCollectionListInteractorInput = interactor
        if (wordsCollectionListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsCollectionListInteractorInput = null
        wordsCollectionListInteractorInput.onResume()
    }
    fun close(): Unit {
        val wordsCollectionListRouterInput: WordsCollectionListRouterInput = router
        if (wordsCollectionListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsCollectionListRouterInput = null
        wordsCollectionListRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityWordsCollectionListBinding: ActivityWordsCollectionListBinding = binding
        if (activityWordsCollectionListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsCollectionListBinding = null
        val loader: FrameLayout = activityWordsCollectionListBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayWordsCollectionsList(items: List<WordsCollectionListItem>): Unit {
        val wordsCollectionListAdapter: WordsCollectionListAdapter = wordsCollectionListAdapter
        if (wordsCollectionListAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("wordsCollectionListAdapter")
        wordsCollectionListAdapter = null
        wordsCollectionListAdapter.submitList(items)
    }
    fun displayWordsCollectionAdd(): Unit {
        val wordsCollectionListRouterInput: WordsCollectionListRouterInput = router
        if (wordsCollectionListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsCollectionListRouterInput = null
        wordsCollectionListRouterInput.openWordsCollectionAdd()
    }
    fun displayWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit {
        val wordsCollectionListRouterInput: WordsCollectionListRouterInput = router
        if (wordsCollectionListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsCollectionListRouterInput = null
        wordsCollectionListRouterInput.openWordsList(wordsCollectionKind, packId, packTitle, packCover, packEmoji, difficulty, wordsCount)
    }
    fun displayActivityResult(wordsCollectionKind: WordsCollectionKind, packId: Int): Unit {
        val intent: Intent = Intent()
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", packId)
        setResult(-1, intent)
    }
}
