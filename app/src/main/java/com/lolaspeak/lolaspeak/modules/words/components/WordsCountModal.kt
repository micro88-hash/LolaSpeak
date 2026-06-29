package com.lolaspeak.lolaspeak.modules.words.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import androidx.recyclerview.widget.LinearLayoutManager
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.WordsCountModalBinding
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCountItemAdapter
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import java.util.ArrayList
import java.util.List
import kotlin.TuplesKt
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
class WordsCountModal : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val SELECTED_WORDS_COUNT_ITEM_PARAM: String
    private val TAG: String
    private val WORDS_COUNT_ITEMS_PARAM: String
    private val WORDS_COUNT_RESULT_KEY: String
    private var _binding: WordsCountModalBinding
    fun getBinding(): WordsCountModalBinding {
        val wordsCountModalBinding: WordsCountModalBinding = _binding
        Intrinsics.checkNotNull(wordsCountModalBinding)
        return wordsCountModalBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = WordsCountModalBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }
    fun configureView(): Unit {
        ArrayList parcelableArrayList
        val arguments: Bundle = getArguments()
        val emptyList: ArrayList = (arguments == null || (parcelableArrayList = arguments.getParcelableArrayList(WORDS_COUNT_ITEMS_PARAM)) == null) ? emptyList() : parcelableArrayList
        getBinding().wordsCountItemRecyclerView.setLayoutManager(LinearLayoutManager(getContext()))
        getBinding().wordsCountItemRecyclerView.setItemAnimator(null)
        val wordsCountItemAdapter: WordsCountItemAdapter = WordsCountItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0
        configureView$lambda$0 = WordsCountModal.configureView$lambda$0(WordsCountModal.this, (WordsCountItem) obj)
        return configureView$lambda$0
        })
        getBinding().wordsCountItemRecyclerView.setAdapter(wordsCountItemAdapter)
        wordsCountItemAdapter.submitList(emptyList)
    }
    fun selectWordsCount(wordsCountItem: WordsCountItem): Unit {
        FragmentKt.setFragmentResult(this, WORDS_COUNT_RESULT_KEY, BundleKt.bundleOf(TuplesKt.to(SELECTED_WORDS_COUNT_ITEM_PARAM, wordsCountItem)))
        dismiss()
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(wordCountItems: List<WordsCountItem>): WordsCountModal {
        val wordsCountModal: WordsCountModal = WordsCountModal()
        val bundle: Bundle = Bundle()
        bundle.putParcelableArrayList(WordsCountModal.WORDS_COUNT_ITEMS_PARAM, ArrayList<>(wordCountItems))
        wordsCountModal.setArguments(bundle)
        return wordsCountModal
    }
}
