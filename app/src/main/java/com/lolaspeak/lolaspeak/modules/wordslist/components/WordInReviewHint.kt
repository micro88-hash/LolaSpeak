package com.lolaspeak.lolaspeak.modules.wordslist.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.WordInReviewHintBinding
class WordInReviewHint : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val TAG: String
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        val inflate: WordInReviewHintBinding = WordInReviewHintBinding.inflate(inflater, container, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        val root: ConstraintLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(): WordInReviewHint {
        return WordInReviewHint()
    }
}
