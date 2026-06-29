package com.lolaspeak.lolaspeak.modules.journey.components

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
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
import com.lolaspeak.lolaspeak.databinding.JourneyLockedItemHintBinding
import com.lolaspeak.lolaspeak.extensions.DateExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import java.util.Date
import kotlin.Unit
import kotlin.jvm.functions.Function4
class JourneyLockedItemHint : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY: String
    private val TAG: String
    private var _binding: JourneyLockedItemHintBinding
    private val timer: CountDownTimerHelper
    fun getBinding(): JourneyLockedItemHintBinding {
        val journeyLockedItemHintBinding: JourneyLockedItemHintBinding = _binding
        Intrinsics.checkNotNull(journeyLockedItemHintBinding)
        return journeyLockedItemHintBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = JourneyLockedItemHintBinding.inflate(inflater, container, false)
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
        val linearLayout: LinearLayout = getBinding().unlockButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        linearLayout.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f))
        getBinding().unlockButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        JourneyLockedItemHint.configureView$lambda$0(JourneyLockedItemHint.this, view)
        })
        timer.setOnTickListener(Function4() {             override // kotlin.jvm.functions.Function4
        Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Unit configureView$lambda$1
        configureView$lambda$1 = JourneyLockedItemHint.configureView$lambda$1(JourneyLockedItemHint.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue())
        return configureView$lambda$1
        })
        timer.start(DateExtKt.getStartOfDay(DateExtKt.getTomorrow(Date())).getTime() - System.currentTimeMillis(), 1800000L)
    }
    fun onDismiss(dialog: DialogInterface): Unit {
        super.onDismiss(dialog)
        timer.stop()
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(): JourneyLockedItemHint {
        return JourneyLockedItemHint()
    }
}
