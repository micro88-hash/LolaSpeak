package com.lolaspeak.lolaspeak.modules.wordslist.components

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.WordsUserPackMenuModalBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
class WordsUserPackMenuModal : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val DELETE_RESULT_KEY: String
    private val RENAME_RESULT_KEY: String
    private val TAG: String
    private var _binding: WordsUserPackMenuModalBinding
    fun getBinding(): WordsUserPackMenuModalBinding {
        val wordsUserPackMenuModalBinding: WordsUserPackMenuModalBinding = _binding
        Intrinsics.checkNotNull(wordsUserPackMenuModalBinding)
        return wordsUserPackMenuModalBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = WordsUserPackMenuModalBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }
    fun configureView(): Unit {
        getBinding().renameButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsUserPackMenuModal.setResultKey(WordsUserPackMenuModal.RENAME_RESULT_KEY)
        })
        getBinding().deleteButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsUserPackMenuModal.setResultKey(WordsUserPackMenuModal.DELETE_RESULT_KEY)
        })
    }
    fun setResultKey(resultKey: String): Unit {
        val renameButton: LinearLayout = getBinding().renameButton
        Intrinsics.checkNotNullExpressionValue(renameButton, "renameButton")
        ViewExtKt.performHapticFeedback(renameButton)
        FragmentKt.setFragmentResult(this, resultKey, BundleKt.bundleOf())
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
    fun newInstance(): WordsUserPackMenuModal {
        return WordsUserPackMenuModal()
    }
}
