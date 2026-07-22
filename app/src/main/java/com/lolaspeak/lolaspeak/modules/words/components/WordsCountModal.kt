package com.lolaspeak.lolaspeak.modules.words.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.WordsCountModalBinding
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCountItemAdapter
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem

class WordsCountModal : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: WordsCountModalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val dialog = super.onCreateDialog(savedInstanceState)
        dialog.context.setTheme(R.style.BottomSheetDialogTheme)
        return dialog
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = WordsCountModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        val wordCountItems = arguments?.getParcelableArrayList<WordsCountItem>(WORDS_COUNT_ITEMS_PARAM)
            ?: emptyList()
        binding.wordsCountItemRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.wordsCountItemRecyclerView.itemAnimator = null
        val adapter = WordsCountItemAdapter { item ->
            selectWordsCount(item)
        }
        binding.wordsCountItemRecyclerView.adapter = adapter
        adapter.submitList(wordCountItems)
    }

    private fun selectWordsCount(wordsCountItem: WordsCountItem) {
        setFragmentResult(
            WORDS_COUNT_RESULT_KEY,
            bundleOf(SELECTED_WORDS_COUNT_ITEM_PARAM to wordsCountItem)
        )
        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "WordsCountModal"
        const val WORDS_COUNT_ITEMS_PARAM = "WORDS_COUNT_ITEMS_PARAM"
        const val SELECTED_WORDS_COUNT_ITEM_PARAM = "SELECTED_WORDS_COUNT_ITEM_PARAM"
        const val WORDS_COUNT_RESULT_KEY = "WORDS_COUNT_RESULT_KEY"

        fun newInstance(wordCountItems: List<WordsCountItem>): WordsCountModal {
            val modal = WordsCountModal()
            val bundle = Bundle()
            bundle.putParcelableArrayList(WORDS_COUNT_ITEMS_PARAM, ArrayList(wordCountItems))
            modal.arguments = bundle
            return modal
        }
    }
}
