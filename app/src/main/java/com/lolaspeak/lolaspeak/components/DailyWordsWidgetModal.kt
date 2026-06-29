package com.lolaspeak.lolaspeak.components

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.DailyWordsWidgetModalBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import kotlin.TuplesKt
class DailyWordsWidgetModal : AdaptivePeekHeightBottomSheetDialogFragment {
    private var xi: ,
    private val DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY: String
    private val DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM: String
    private val IGNORE_WIDGET_ADDED_PARAM: String
    private val TAG: String
    private var _binding: DailyWordsWidgetModalBinding
    private var result: Boolean
    fun getBinding(): DailyWordsWidgetModalBinding {
        val dailyWordsWidgetModalBinding: DailyWordsWidgetModalBinding = _binding
        Intrinsics.checkNotNull(dailyWordsWidgetModalBinding)
        return dailyWordsWidgetModalBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = DailyWordsWidgetModalBinding.inflate(inflater, container, false)
        val root: ConstraintLayout = getBinding().getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }
    fun configureView(): Unit {
        val arguments: Bundle = getArguments()
        val z: Boolean = arguments != null ? arguments.getBoolean(IGNORE_WIDGET_ADDED_PARAM) : false
        if (getContext() != null) {
        val button: Button = getBinding().addButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f))
        getBinding().addButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        DailyWordsWidgetModal.configureView$lambda$0(DailyWordsWidgetModal.this, z, view)
        })
    }
    private var companion: Companion
    private var requireContext: Context
    fun onDismiss(dialog: DialogInterface): Unit {
        super.onDismiss(dialog)
        FragmentKt.setFragmentResult(this, DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, BundleKt.bundleOf(TuplesKt.to(DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, Boolean.valueOf(result))))
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(ignoreWidgetAdded: Boolean): DailyWordsWidgetModal {
        val dailyWordsWidgetModal: DailyWordsWidgetModal = DailyWordsWidgetModal()
        val bundle: Bundle = Bundle()
        bundle.putBoolean(DailyWordsWidgetModal.IGNORE_WIDGET_ADDED_PARAM, ignoreWidgetAdded)
        dailyWordsWidgetModal.setArguments(bundle)
        return dailyWordsWidgetModal
    }
}
