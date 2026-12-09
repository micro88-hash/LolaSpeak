package com.lolaspeak.lolaspeak.modules.universalfeedback.activity

import android.os.Bundle
import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityUniversalFeedbackBinding
import com.lolaspeak.lolaspeak.extensions.hideKeyboard
import com.lolaspeak.lolaspeak.extensions.isRtl
import com.lolaspeak.lolaspeak.extensions.performHapticFeedback
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.universalfeedback.UniversalFeedbackConfigurator
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter
import com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.universalfeedback.router.UniversalFeedbackRouterInput
import com.r0adkll.slidr.Slidr

class UniversalFeedbackActivity : LocalizedActivity(), UniversalFeedbackActivityInput {

    private lateinit var interactor: UniversalFeedbackInteractorInput
    private lateinit var router: UniversalFeedbackRouterInput
    private lateinit var binding: ActivityUniversalFeedbackBinding
    private lateinit var reasonAdapter: UserComplaintReasonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUniversalFeedbackBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (!resources.isRtl) {
            Slidr.attach(this)
        }
        UniversalFeedbackConfigurator.configure(this)
        configureView()
        interactor.initialize()
    }

    fun configure(
        interactor: UniversalFeedbackInteractorInput,
        router: UniversalFeedbackRouterInput
    ) {
        this.interactor = interactor
        this.router = router
    }

    private fun configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(window.decorView) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeBottom = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.reasonsContainer.setPadding(
                binding.reasonsContainer.paddingLeft,
                systemBars.top,
                binding.reasonsContainer.paddingRight,
                binding.reasonsContainer.paddingBottom
            )
            if (imeVisible) {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    binding.root.paddingTop,
                    binding.root.paddingRight,
                    imeBottom
                )
                binding.reasonsContainer.post {
                    binding.reasonsContainer.fullScroll(View.FOCUS_DOWN)
                }
            } else {
                binding.root.setPadding(
                    binding.root.paddingLeft,
                    binding.root.paddingTop,
                    binding.root.paddingRight,
                    systemBars.bottom
                )
            }
            insets
        }
        binding.backButton.setOnClickListener {
            interactor.close()
        }
        binding.reasonsRecyclerView.layoutManager = LinearLayoutManager(this)
        reasonAdapter = UserComplaintReasonAdapter { item ->
            binding.reasonsRecyclerView.performHapticFeedback()
            interactor.reasonSelected(item)
        }
        binding.reasonsRecyclerView.adapter = reasonAdapter
        binding.reasonTextInput.background = BackgroundFactory.textInput(this)
        binding.reasonTextInput.doOnTextChanged { text, _, _, _ ->
            interactor.reasonTextChanged((text ?: "").toString())
        }
        binding.continueButton.background = BackgroundFactory.primaryButton(this)
        binding.continueButton.setOnClickListener {
            binding.reasonTextInput.hideKeyboard()
            it.performHapticFeedback()
            interactor.sendFeedback()
        }
    }

    override fun close() {
        router.close()
    }

    override fun displayUserComplaintReasons(reasons: List<UserComplaintReasonItem>) {
        reasonAdapter.submitList(reasons)
    }

    override fun displayNoComplaintReasons() {
        binding.reasonsRecyclerView.visibility = View.GONE
        binding.reasonTextInput.layoutParams = binding.reasonTextInput.layoutParams.apply {
            height = UIHelper.dip2px(this@UniversalFeedbackActivity, 340f)
        }
    }

    override fun displayContinueButtonState(enabled: Boolean) {
        binding.continueButton.isEnabled = enabled
    }

    override fun displayActivityResult() {
        setResult(RESULT_OK)
    }

    companion object {
        const val RATE_EXTRA = "RATE_EXTRA"
        const val ITEM_ID_EXTRA = "ITEM_ID_EXTRA"
        const val CONTAINER_ID_EXTRA = "CONTAINER_ID_EXTRA"
        const val FEEDBACK_SOURCE_EXTRA = "FEEDBACK_SOURCE_EXTRA"
        const val REASONS_EXTRA = "REASONS_EXTRA"
    }
}
