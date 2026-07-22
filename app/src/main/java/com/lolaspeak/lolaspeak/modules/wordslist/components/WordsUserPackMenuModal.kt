package com.lolaspeak.lolaspeak.modules.wordslist.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.WordsUserPackMenuModalBinding
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback

class WordsUserPackMenuModal : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: WordsUserPackMenuModalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return super.onCreateDialog(savedInstanceState).apply {
            context.setTheme(R.style.BottomSheetDialogTheme)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = WordsUserPackMenuModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        binding.renameButton.setOnClickListener {
            setResultKey(RENAME_RESULT_KEY)
        }
        binding.deleteButton.setOnClickListener {
            setResultKey(DELETE_RESULT_KEY)
        }
    }

    private fun setResultKey(resultKey: String) {
        binding.renameButton.performHapticFeedback()
        setFragmentResult(resultKey, bundleOf())
        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "WordsUserPackMenuModal"
        const val RENAME_RESULT_KEY = "RENAME_RESULT_KEY"
        const val DELETE_RESULT_KEY = "DELETE_RESULT_KEY"

        fun newInstance(): WordsUserPackMenuModal {
            return WordsUserPackMenuModal()
        }
    }
}
