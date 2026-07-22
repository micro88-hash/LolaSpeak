package com.lolaspeak.lolaspeak.modules.wordslist.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.WordInReviewHintBinding

class WordInReviewHint : EdgeToEdgeBottomSheetDialogFragment() {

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
        return WordInReviewHintBinding.inflate(inflater, container, false).root
    }

    companion object {
        const val TAG = "WordInReviewHint"

        fun newInstance(): WordInReviewHint {
            return WordInReviewHint()
        }
    }
}
