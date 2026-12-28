package com.lolaspeak.lolaspeak.modules.main.components

import android.animation.ObjectAnimator
import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.GiftForYouModalBinding
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source

class GiftForYouModal : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: GiftForYouModalBinding? = null
    private val binding get() = _binding!!

    private var starImageAnimator: ObjectAnimator? = null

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
        _binding = GiftForYouModalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        val source = (arguments?.getSerializable(ACTIVITY_SOURCE_PARAM) as? Source) ?: Source.UNKNOWN
        val animator = ObjectAnimator.ofFloat(binding.starImage, View.ROTATION, 0f, 360f)
        animator.duration = 30000L
        animator.repeatCount = ObjectAnimator.INFINITE
        animator.interpolator = LinearInterpolator()
        animator.start()
        starImageAnimator = animator
        if (context != null) {
            binding.continueButton.background =
                BackgroundFactory.primaryButton(requireContext(), 16f, 1f)
        }
        binding.continueButton.setOnClickListener {
            setFragmentResult(
                CONTINUE_RESULT_KEY,
                bundleOf(ACTIVITY_SOURCE_PARAM to source)
            )
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        starImageAnimator?.cancel()
        _binding = null
    }

    companion object {
        const val TAG = "GiftForYouModal"
        const val CONTINUE_RESULT_KEY = "CONTINUE_RESULT_KEY"
        const val ACTIVITY_SOURCE_PARAM = "ACTIVITY_SOURCE_PARAM"

        fun newInstance(source: Source): GiftForYouModal {
            val modal = GiftForYouModal()
            val bundle = Bundle()
            bundle.putSerializable(ACTIVITY_SOURCE_PARAM, source)
            modal.arguments = bundle
            return modal
        }
    }
}
