package com.lolaspeak.lolaspeak.modules.main.components

import android.animation.ObjectAnimator
import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.util.Property
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.widget.Button
import android.widget.ImageView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.BundleKt
import androidx.fragment.app.FragmentKt
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.GiftForYouModalBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.io.Serializable
import kotlin.TuplesKt
class GiftForYouModal : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val CONTINUE_RESULT_KEY: String
    private val INSTANCE: Companion
    private val TAG: String
    private var _binding: GiftForYouModalBinding
    private var starImageAnimator: ObjectAnimator
    fun getBinding(): GiftForYouModalBinding {
        val giftForYouModalBinding: GiftForYouModalBinding = _binding
        Intrinsics.checkNotNull(giftForYouModalBinding)
        return giftForYouModalBinding
    }
    fun onCreateDialog(savedInstanceState: Bundle): Dialog {
        val onCreateDialog: Dialog = super.onCreateDialog(savedInstanceState)
        onCreateDialog.getContext().setTheme(R.style.BottomSheetDialogTheme)
        return onCreateDialog
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = GiftForYouModalBinding.inflate(inflater, container, false)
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
        val serializable: Serializable = arguments != null ? arguments.getSerializable(ACTIVITY_SOURCE_PARAM) : null
        val source: Source = serializable instanceof Source ? (Source) serializable : null
        if (source == null) {
        source = Source.UNKNOWN
        val ofFloat: ObjectAnimator = ObjectAnimator.ofFloat(getBinding().starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f)
        ofFloat.setDuration(30000L)
        ofFloat.setRepeatCount(-1)
        ofFloat.setInterpolator(LinearInterpolator())
        ofFloat.start()
        starImageAnimator = ofFloat
        if (getContext() != null) {
        val button: Button = getBinding().continueButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f))
        getBinding().continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        GiftForYouModal.configureView$lambda$1(GiftForYouModal.this, source, view)
        })
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        val objectAnimator: ObjectAnimator = starImageAnimator
        if (objectAnimator != null) {
        objectAnimator.cancel()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(source: Source): GiftForYouModal {
        val giftForYouModal: GiftForYouModal = GiftForYouModal()
        val bundle: Bundle = Bundle()
        bundle.putSerializable(GiftForYouModal.ACTIVITY_SOURCE_PARAM, source)
        giftForYouModal.setArguments(bundle)
        return giftForYouModal
    }
}
