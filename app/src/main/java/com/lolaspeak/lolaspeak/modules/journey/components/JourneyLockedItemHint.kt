package com.lolaspeak.lolaspeak.modules.journey.components

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.EdgeToEdgeBottomSheetDialogFragment
import com.lolaspeak.lolaspeak.databinding.JourneyLockedItemHintBinding
import com.lolaspeak.lolaspeak.extensions.startOfDay
import com.lolaspeak.lolaspeak.extensions.tomorrow
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import java.util.Date

class JourneyLockedItemHint : EdgeToEdgeBottomSheetDialogFragment() {

    private var _binding: JourneyLockedItemHintBinding? = null
    private val binding get() = _binding!!
    private val timer = CountDownTimerHelper()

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
        _binding = JourneyLockedItemHintBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        configureView()
    }

    private fun configureView() {
        context?.let {
            binding.unlockButton.background =
                BackgroundFactory.primaryButton(it, 16f, 1f)
        }
        binding.unlockButton.setOnClickListener {
            setFragmentResult(JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY, bundleOf())
            dismiss()
        }
        timer.setOnTickListener { hours, minutes, seconds, _ ->
            binding.timerTextView.text = "$hours : $minutes : $seconds"
        }
        val tomorrowStart = Date().tomorrow.startOfDay.time
        timer.start(tomorrowStart - System.currentTimeMillis(), 1_800_000L)
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        timer.stop()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object INSTANCE {
        const val TAG = "JourneyLockedItemHint"
        const val JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY = "JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY"

        fun newInstance(): JourneyLockedItemHint = JourneyLockedItemHint()
    }
}
