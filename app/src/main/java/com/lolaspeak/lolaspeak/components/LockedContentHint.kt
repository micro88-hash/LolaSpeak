package com.lolaspeak.lolaspeak.components

import android.content.Context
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
import com.lolaspeak.lolaspeak.databinding.LockedContentHintBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
class LockedContentHint : EdgeToEdgeBottomSheetDialogFragment {
    private var xi: ,
    private val INSTANCE: Companion
    private val ICON_RES_ID_PARAM: String
    private val LOCKED_CONTENT_HINT_REQUEST_KEY: String
    private val TAG: String
    private val TEXT_RES_ID_PARAM: String
    private var _binding: LockedContentHintBinding
    fun getBinding(): LockedContentHintBinding {
        val lockedContentHintBinding: LockedContentHintBinding = _binding
        Intrinsics.checkNotNull(lockedContentHintBinding)
        return lockedContentHintBinding
    }
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        _binding = LockedContentHintBinding.inflate(inflater, container, false)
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
        val i: Int = arguments != null ? arguments.getInt(ICON_RES_ID_PARAM) : R.drawable.ic_locked_content_glassy
        val arguments2: Bundle = getArguments()
        val i2: Int = arguments2 != null ? arguments2.getInt(TEXT_RES_ID_PARAM) : R.string.screen_journey_locked_content_hint_text
        val arguments3: Bundle = getArguments()
        val i3: Int = arguments3 != null ? arguments3.getInt(BUTTON_TEXT_RES_ID_PARAM) : R.string.common_continue
        val binding: LockedContentHintBinding = getBinding()
        if (i == 0) {
        binding.icon.setVisibility(8)
        } else {
        binding.icon.setVisibility(0)
        binding.icon.setImageResource(i)
        binding.message.setText(i2)
        if (i3 == 0) {
        binding.actionButton.setVisibility(8)
        return
        if (getContext() != null) {
        val button: Button = binding.actionButton
        val backgroundFactory: BackgroundFactory = BackgroundFactory.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        button.setBackground(backgroundFactory.primaryButton(requireContext, 16.0f, 1.0f))
        binding.actionButton.setVisibility(0)
        binding.actionButton.setText(i3)
        binding.actionButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        LockedContentHint.configureView$lambda$0$0(LockedContentHint.this, view)
        })
    }
    fun onDestroyView(): Unit {
        super.onDestroyView()
        _binding = null
    }
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun newInstance(iconResId: Int, textResId: Int, buttonTextResId: Int): LockedContentHint {
        val lockedContentHint: LockedContentHint = LockedContentHint()
        val bundle: Bundle = Bundle()
        bundle.putInt(LockedContentHint.ICON_RES_ID_PARAM, iconResId)
        bundle.putInt(LockedContentHint.TEXT_RES_ID_PARAM, textResId)
        bundle.putInt(LockedContentHint.BUTTON_TEXT_RES_ID_PARAM, buttonTextResId)
        lockedContentHint.setArguments(bundle)
        return lockedContentHint
    }
}
