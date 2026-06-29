package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.constraintlayout.widget.ConstraintLayout
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.UpdateNeededModalBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
class UpdateNeededModal : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val TAG: String
    private var _binding: UpdateNeededModalBinding
    fun getBinding(): UpdateNeededModalBinding {
        val updateNeededModalBinding: UpdateNeededModalBinding = _binding
        Intrinsics.checkNotNull(updateNeededModalBinding)
        return updateNeededModalBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = UpdateNeededModalBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }
    fun configureView(): Unit {
        if (getContext() != null) {
        val button: Button = getBinding().updateButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f))
        getBinding().updateButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        UpdateNeededModal.configureView$lambda$0(UpdateNeededModal.this, view)
        })
        getBinding().skipTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        UpdateNeededModal.dismiss()
        })
    }
    private var context: Context
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(): UpdateNeededModal {
        return UpdateNeededModal()
    }
}
